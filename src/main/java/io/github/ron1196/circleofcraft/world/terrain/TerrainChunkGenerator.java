package io.github.ron1196.circleofcraft.world.terrain;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.ron1196.circleofcraft.registry.ModBlocks;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.RandomSupport;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;

/**
 * Places rolling land terrain with deep underground caverns. Sea level only fills rivers and low pockets, so the dimensions do
 * not grow ocean basins or the drained sand valleys those basins turn into.
 */
public class TerrainChunkGenerator extends NoiseBasedChunkGenerator {

    public static final Codec<TerrainChunkGenerator> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                    BiomeSource.CODEC.fieldOf("biome_source").forGetter(TerrainChunkGenerator::getBiomeSource),
                    NoiseGeneratorSettings.CODEC
                            .fieldOf("settings")
                            .forGetter(NoiseBasedChunkGenerator::generatorSettings),
                    Codec.STRING.fieldOf("layout").forGetter(generator -> generator.layout.id))
            .apply(instance, instance.stable(TerrainChunkGenerator::new)));

    private static final BlockState AIR = Blocks.AIR.defaultBlockState();
    private static final BlockState BEDROCK = Blocks.BEDROCK.defaultBlockState();
    private static final BlockState GRASS = Blocks.GRASS_BLOCK.defaultBlockState();
    private static final BlockState DIRT = Blocks.DIRT.defaultBlockState();
    private static final BlockState SAND = Blocks.SAND.defaultBlockState();
    private static final BlockState GRAVEL = Blocks.GRAVEL.defaultBlockState();
    private static final BlockState ASH = Blocks.LIGHT_GRAY_CONCRETE_POWDER.defaultBlockState();
    private static final BlockState TUFF = Blocks.TUFF.defaultBlockState();
    private static final BlockState SANDSTONE = Blocks.SANDSTONE.defaultBlockState();
    private static final BlockState WATER = Blocks.WATER.defaultBlockState();
    private static final BlockState LAVA = Blocks.LAVA.defaultBlockState();
    private static final Aquifer.FluidStatus DRY = new Aquifer.FluidStatus(Integer.MIN_VALUE, AIR);

    private static final double TUFF_PATCH_NOISE = 2.0D;
    private static final double GRAVEL_PATCH_NOISE = -1.0D;

    private final TerrainLayout layout;
    private final ThreadLocal<ChunkCache> cache = ThreadLocal.withInitial(ChunkCache::new);
    private TerrainNoise terrain;
    private long terrainSeed = Long.MIN_VALUE;

    public TerrainChunkGenerator(BiomeSource biomeSource, Holder<NoiseGeneratorSettings> settings, String layoutId) {
        super(biomeSource, settings);
        this.layout = TerrainLayout.byId(layoutId);
    }

    @Override
    protected Codec<? extends TerrainChunkGenerator> codec() {
        return CODEC;
    }

    @Override
    public int getSeaLevel() {
        return TerrainNoise.SEA_LEVEL;
    }

    @Override
    public CompletableFuture<ChunkAccess> fillFromNoise(
            Executor executor,
            Blender blender,
            RandomState randomState,
            StructureManager structureManager,
            ChunkAccess chunk) {
        return CompletableFuture.supplyAsync(
                () -> {
                    writeChunk(chunk, randomState);
                    return chunk;
                },
                executor);
    }

    @Override
    public void buildSurface(
            WorldGenRegion level, StructureManager structureManager, RandomState randomState, ChunkAccess chunk) {
        // Surface blocks are placed with the terrain. The noise-settings surface rule is not used,
        // because it paints ocean floors.
    }

    @Override
    public void applyCarvers(
            WorldGenRegion region,
            long seed,
            RandomState randomState,
            BiomeManager biomeManager,
            StructureManager structureManager,
            ChunkAccess chunk,
            GenerationStep.Carving step) {
        if (this.layout == TerrainLayout.UPENDI) {
            return;
        }
        BiomeManager carved = biomeManager.withDifferentSource(
                (x, y, z) -> this.biomeSource.getNoiseBiome(x, y, z, randomState.sampler()));
        WorldgenRandom random = new WorldgenRandom(new LegacyRandomSource(RandomSupport.generateUniqueSeed()));
        ChunkPos pos = chunk.getPos();
        NoiseGeneratorSettings settings = generatorSettings().value();
        NoiseChunk noiseChunk = chunk.getOrCreateNoiseChunk(target -> NoiseChunk.forChunk(
                target,
                randomState,
                Beardifier.forStructuresInChunk(structureManager, target.getPos()),
                settings,
                (x, y, z) -> DRY,
                Blender.of(region)));
        Aquifer aquifer = Aquifer.createDisabled((x, y, z) -> DRY);
        CarvingContext context = new CarvingContext(
                this,
                region.registryAccess(),
                chunk.getHeightAccessorForGeneration(),
                noiseChunk,
                randomState,
                settings.surfaceRule());
        CarvingMask mask = ((ProtoChunk) chunk).getOrCreateCarvingMask(step);
        for (int dx = -8; dx <= 8; dx++) {
            for (int dz = -8; dz <= 8; dz++) {
                ChunkPos sourcePos = new ChunkPos(pos.x + dx, pos.z + dz);
                ChunkAccess sourceChunk = region.getChunk(sourcePos.x, sourcePos.z);
                var carvers = sourceChunk
                        .carverBiome(() -> this.getBiomeGenerationSettings(this.biomeSource.getNoiseBiome(
                                QuartPos.fromBlock(sourcePos.getMinBlockX()),
                                0,
                                QuartPos.fromBlock(sourcePos.getMinBlockZ()),
                                randomState.sampler())))
                        .getCarvers(step);
                int index = 0;
                for (Holder<ConfiguredWorldCarver<?>> holder : carvers) {
                    ConfiguredWorldCarver<?> carver = holder.value();
                    random.setLargeFeatureSeed(seed + index, sourcePos.x, sourcePos.z);
                    if (carver.isStartChunk(random)) {
                        carver.carve(context, chunk, carved::getBiome, random, aquifer, sourcePos, mask);
                    }
                    index++;
                }
            }
        }
    }

    @Override
    public int getBaseHeight(
            int x, int z, Heightmap.Types type, LevelHeightAccessor heightAccessor, RandomState randomState) {
        BlockState[] column = column(x, z);
        Predicate<BlockState> opaque = type.isOpaque();
        for (int y = column.length - 1; y >= 0; y--) {
            BlockState state = column[y];
            if (state != null && opaque.test(state)) {
                return y + 1;
            }
        }
        return heightAccessor.getMinBuildHeight();
    }

    @Override
    public NoiseColumn getBaseColumn(int x, int z, LevelHeightAccessor heightAccessor, RandomState randomState) {
        int minY = heightAccessor.getMinBuildHeight();
        int height = heightAccessor.getHeight();
        BlockState[] states = new BlockState[height];
        BlockState[] surface = column(x, z);
        BlockState stone = baseStone();
        int chunkZ = Mth.floorDiv(z, 16);
        int localZ = Math.floorMod(z, 16);
        Random bedrock = new Random(Mth.floorDiv(x, 16) * 341873128712L ^ chunkZ * 132897987541L ^ localZ);
        int bedrockTop = minY + bedrock.nextInt(5);
        for (int y = 0; y < height; y++) {
            int worldY = minY + y;
            BlockState state = AIR;
            if (worldY >= 0 && worldY < surface.length) {
                state = surface[worldY];
            } else if (worldY < 0) {
                state = stone;
            }
            if (worldY <= bedrockTop) {
                state = BEDROCK;
            }
            states[y] = state;
        }
        return new NoiseColumn(minY, states);
    }

    @Override
    public void addDebugScreenInfo(List<String> lines, RandomState randomState, BlockPos pos) {
        lines.add("Terrain: " + this.layout.id);
    }

    private static final int DEEP_CAVE_MIN_Y = -58;
    private static final int DEEP_CAVE_FADE_START_Y = 14;
    private static final int DEEP_CAVE_MAX_Y = 30;
    private static final int DEEP_LAVA_Y = -54;

    private double[][][] sampleDeepCaveGrid(ChunkPos pos, DensityFunction density) {
        int yCells = (DEEP_CAVE_MAX_Y - DEEP_CAVE_MIN_Y) / 4;
        double[][][] grid = new double[5][yCells + 1][5];
        int bx0 = pos.getMinBlockX();
        int bz0 = pos.getMinBlockZ();
        for (int gx = 0; gx <= 4; gx++) {
            int wx = bx0 + gx * 4;
            for (int gz = 0; gz <= 4; gz++) {
                int wz = bz0 + gz * 4;
                for (int gy = 0; gy <= yCells; gy++) {
                    int wy = DEEP_CAVE_MIN_Y + gy * 4;
                    double value = density.compute(new DensityFunction.SinglePointContext(wx, wy, wz));
                    if (wy > DEEP_CAVE_FADE_START_Y) {
                        double t = (wy - DEEP_CAVE_FADE_START_Y) / (double) (DEEP_CAVE_MAX_Y - DEEP_CAVE_FADE_START_Y);
                        value += 0.65D * t;
                    }
                    grid[gx][gy][gz] = value;
                }
            }
        }
        return grid;
    }

    private static double lerpDeepCave(double[][][] grid, int lx, int y, int lz) {
        int gx = lx >> 2;
        int gz = lz >> 2;
        int ry = y - DEEP_CAVE_MIN_Y;
        int gy = ry >> 2;
        double fx = (lx & 3) * 0.25D;
        double fy = (ry & 3) * 0.25D;
        double fz = (lz & 3) * 0.25D;
        double x00 = Mth.lerp(fx, grid[gx][gy][gz], grid[gx + 1][gy][gz]);
        double x10 = Mth.lerp(fx, grid[gx][gy + 1][gz], grid[gx + 1][gy + 1][gz]);
        double x01 = Mth.lerp(fx, grid[gx][gy][gz + 1], grid[gx + 1][gy][gz + 1]);
        double x11 = Mth.lerp(fx, grid[gx][gy + 1][gz + 1], grid[gx + 1][gy + 1][gz + 1]);
        double y0 = Mth.lerp(fy, x00, x10);
        double y1 = Mth.lerp(fy, x01, x11);
        return Mth.lerp(fz, y0, y1);
    }

    private void writeChunk(ChunkAccess chunk, RandomState randomState) {
        ChunkPos pos = chunk.getPos();
        BlockState[][] columns = paintedChunk(pos.x, pos.z);
        BlockState stone = baseStone();
        int minY = chunk.getMinBuildHeight();
        Random bedrock = new Random(pos.x * 341873128712L ^ pos.z * 132897987541L);
        double[][][] deepGrid = this.layout == TerrainLayout.UPENDI
                ? null
                : sampleDeepCaveGrid(pos, randomState.router().finalDensity());
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int bedrockTop = minY + bedrock.nextInt(5);
                int worldX = pos.getMinBlockX() + x;
                int worldZ = pos.getMinBlockZ() + z;
                BlockState[] column = columns[x * 16 + z];
                int colTop = TerrainNoise.SEA_LEVEL;
                for (int sy = column.length - 1; sy >= 0; sy--) {
                    BlockState s = column[sy];
                    if (s != null && s != AIR) {
                        colTop = sy;
                        break;
                    }
                }
                int maxDeepY = Math.min(DEEP_CAVE_MAX_Y - 1, colTop - 12);
                for (int y = chunk.getMaxBuildHeight() - 1; y >= minY; y--) {
                    BlockState state = AIR;
                    if (y >= 0 && y < column.length) {
                        state = column[y];
                    } else if (y < 0) {
                        state = stone;
                    }
                    if (deepGrid != null
                            && y > bedrockTop
                            && y >= DEEP_CAVE_MIN_Y
                            && y <= maxDeepY
                            && state == stone
                            && lerpDeepCave(deepGrid, x, y, z) <= 0.0D) {
                        state = y <= DEEP_LAVA_Y ? LAVA : AIR;
                    }
                    if (y <= bedrockTop) {
                        state = BEDROCK;
                    }
                    if (state == AIR) {
                        continue;
                    }
                    chunk.setBlockState(cursor.set(worldX, y, worldZ), state, false);
                }
            }
        }
    }

    private BlockState[] column(int blockX, int blockZ) {
        int chunkX = Mth.floorDiv(blockX, 16);
        int chunkZ = Mth.floorDiv(blockZ, 16);
        int localX = Math.floorMod(blockX, 16);
        int localZ = Math.floorMod(blockZ, 16);
        return paintedChunk(chunkX, chunkZ)[localX * 16 + localZ];
    }

    private BlockState[][] paintedChunk(int chunkX, int chunkZ) {
        long seed = WorldSeed.get();
        ChunkCache held = this.cache.get();
        if (held.seed == seed && held.chunkX == chunkX && held.chunkZ == chunkZ && held.columns != null) {
            return held.columns;
        }
        BlockState[][] painted = paint(chunkX, chunkZ);
        held.seed = seed;
        held.chunkX = chunkX;
        held.chunkZ = chunkZ;
        held.columns = painted;
        return painted;
    }

    private BlockState[][] paint(int chunkX, int chunkZ) {
        TerrainBiomeSource biomes = terrainBiomes();
        boolean biased = this.layout == TerrainLayout.UPENDI;
        byte[] raw = terrain().fillChunk(chunkX, chunkZ, biomes::sampleIds, biased);
        double[] stoneNoise = terrain().surfaceNoise(chunkX, chunkZ);
        int[] biomeIds = biomes.sampleIds(chunkX * 4, chunkZ * 4, 4, 4);
        Random random = new Random(chunkX * 341873128712L + chunkZ * 132897987541L);
        BlockState stone = baseStone();
        BlockState fluid = this.layout == TerrainLayout.OUTLANDS ? LAVA : WATER;
        BlockState[][] columns = new BlockState[256][];
        for (int z = 0; z < 16; z++) {
            for (int x = 0; x < 16; x++) {
                int column = x * 16 + z;
                int biomeId = biomeIds[(x >> 2) + (z >> 2) * 4];
                // Only the landmark rises above the 128-block noise field.
                int height = biomeId == TerrainBiomes.PRIDE_ROCK ? PrideRock.HEIGHT : TerrainNoise.SURFACE_HEIGHT;
                BlockState[] blocks = new BlockState[height];
                columns[column] = blocks;
                Arrays.fill(blocks, AIR);
                double patchNoise = stoneNoise[x * 16 + z];
                int depth = (int) (patchNoise / 3.0D + 3.0D + random.nextDouble() * 0.25D);
                int remaining = -1;
                BlockState top = topBlock(biomeId, patchNoise);
                BlockState filler = fillerBlock(biomeId, patchNoise);
                for (int y = TerrainNoise.SURFACE_HEIGHT - 1; y >= 0; y--) {
                    if (y <= random.nextInt(5)) {
                        blocks[y] = stone;
                        continue;
                    }
                    byte material = raw[(x * 16 + z) * TerrainNoise.SURFACE_HEIGHT + y];
                    if (material == TerrainNoise.AIR) {
                        remaining = -1;
                        continue;
                    }
                    if (material == TerrainNoise.FLUID) {
                        blocks[y] = fluid;
                        continue;
                    }
                    blocks[y] = stone;
                    if (remaining == -1) {
                        if (depth <= 0) {
                            top = AIR;
                            filler = stone;
                        } else if (y >= TerrainNoise.SEA_LEVEL - 4 && y <= TerrainNoise.SEA_LEVEL + 1) {
                            top = topBlock(biomeId, patchNoise);
                            filler = fillerBlock(biomeId, patchNoise);
                        }
                        if (y < TerrainNoise.SEA_LEVEL && top == AIR) {
                            top = this.layout == TerrainLayout.OUTLANDS ? stone : fluid;
                        }
                        remaining = depth;
                        blocks[y] = y >= TerrainNoise.SEA_LEVEL - 1 ? top : filler;
                    } else if (remaining > 0) {
                        remaining--;
                        blocks[y] = filler;
                        if (remaining == 0 && filler == SAND && this.layout == TerrainLayout.OUTLANDS) {
                            remaining = random.nextInt(4);
                            filler = SANDSTONE;
                        }
                    }
                }
                if (biomeId == TerrainBiomes.PRIDE_ROCK) {
                    PrideRock.paint(blocks, chunkX * 16 + x, chunkZ * 16 + z, stone, GRASS, DIRT, AIR);
                }
                if (this.layout == TerrainLayout.UPENDI) {
                    for (int y = 44; y < 66; y++) {
                        if (blocks[y] == GRASS || blocks[y] == DIRT) {
                            blocks[y] = SAND;
                        }
                    }
                }
            }
        }
        if (this.layout == TerrainLayout.PRIDE_LANDS) {
            paintRainforestShores(columns, biomeIds);
        }
        return columns;
    }

    private void paintRainforestShores(BlockState[][] columns, int[] biomeIds) {
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                if (!TerrainBiomes.isRainforest(biomeIds[(x >> 2) + (z >> 2) * 4])) {
                    continue;
                }
                BlockState[] column = columns[x * 16 + z];
                for (int y = 48; y < 64; y++) {
                    if (column[y] == DIRT && column[y + 1] == WATER) {
                        column[y] = SAND;
                    }
                }
            }
        }
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                if (!TerrainBiomes.isRainforest(biomeIds[(x >> 2) + (z >> 2) * 4])) {
                    continue;
                }
                BlockState[] column = columns[x * 16 + z];
                if (!(column[61] == SAND && column[62] == WATER)) {
                    continue;
                }
                for (int nx = x - 3; nx <= x + 3; nx++) {
                    for (int nz = z - 3; nz <= z + 3; nz++) {
                        if (nx < 0 || nx > 15 || nz < 0 || nz > 15) {
                            continue;
                        }
                        boolean corner = (nx == x - 3 || nx == x + 3) && (nz == z - 3 || nz == z + 3);
                        if (corner) {
                            continue;
                        }
                        BlockState[] neighbor = columns[nx * 16 + nz];
                        for (int y = 60; y < 65; y++) {
                            if (neighbor[y] == DIRT || neighbor[y] == GRASS) {
                                neighbor[y] = SAND;
                            }
                        }
                    }
                }
            }
        }
    }

    private BlockState topBlock(int biomeId, double patchNoise) {
        if (biomeId == TerrainBiomes.ELEPHANT_GRAVEYARD) {
            if (patchNoise > TUFF_PATCH_NOISE) {
                return TUFF;
            }
            return patchNoise > GRAVEL_PATCH_NOISE ? GRAVEL : ASH;
        }
        if (this.layout == TerrainLayout.OUTLANDS) {
            return SAND;
        }
        if (biomeId == TerrainBiomes.DESERT || biomeId == TerrainBiomes.ARID_SAVANNAH) {
            return SAND;
        }
        return GRASS;
    }

    private BlockState fillerBlock(int biomeId, double patchNoise) {
        if (biomeId == TerrainBiomes.ELEPHANT_GRAVEYARD) {
            return patchNoise > TUFF_PATCH_NOISE ? TUFF : GRAVEL;
        }
        if (this.layout == TerrainLayout.OUTLANDS || biomeId == TerrainBiomes.DESERT) {
            return SAND;
        }
        return DIRT;
    }

    private BlockState baseStone() {
        return this.layout == TerrainLayout.OUTLANDS
                ? ModBlocks.CORRUPT_PRIDESTONE.get().defaultBlockState()
                : ModBlocks.PRIDESTONE.get().defaultBlockState();
    }

    private TerrainNoise terrain() {
        long seed = WorldSeed.get();
        TerrainNoise current = this.terrain;
        if (current != null && this.terrainSeed == seed) {
            return current;
        }
        synchronized (this) {
            if (this.terrain == null || this.terrainSeed != seed) {
                this.terrain = new TerrainNoise(seed);
                this.terrainSeed = seed;
            }
            return this.terrain;
        }
    }

    private TerrainBiomeSource terrainBiomes() {
        if (this.biomeSource instanceof TerrainBiomeSource source) {
            return source;
        }
        throw new IllegalStateException("TerrainChunkGenerator requires TerrainBiomeSource");
    }

    private static final class ChunkCache {
        private long seed = Long.MIN_VALUE;
        private int chunkX = Integer.MAX_VALUE;
        private int chunkZ = Integer.MAX_VALUE;
        private BlockState[][] columns;
    }
}
