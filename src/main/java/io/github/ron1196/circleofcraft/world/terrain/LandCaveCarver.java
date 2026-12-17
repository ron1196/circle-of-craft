package io.github.ron1196.circleofcraft.world.terrain;

import com.google.common.collect.ImmutableSet;
import com.mojang.serialization.Codec;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.SectionPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.levelgen.carver.CaveCarverConfiguration;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.material.FluidState;
import org.apache.commons.lang3.mutable.MutableBoolean;

/**
 * Tunnels stop before a water or lava body, so a pool keeps its bank instead of ending in a sheer wall.
<<<<<<< HEAD
 * Cave lava below y=10 is the floor of a deep tunnel and is not treated as a sea.
 */
public class LandCaveCarver extends WorldCarver<CaveCarverConfiguration> {

    private static final int LAVA_LINE = 10;
    private static final int MIN_CAVE_Y = 1;
=======
 * Cave lava below y=-54 is the floor of a deep tunnel and is not treated as a sea.
 */
public class LandCaveCarver extends WorldCarver<CaveCarverConfiguration> {

    private static final int LAVA_LINE = -54;
    private static final int MIN_CAVE_Y = -58;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    private static final int MAX_CAVE_Y = 120;

    public LandCaveCarver(Codec<CaveCarverConfiguration> codec) {
        super(codec);
        this.liquids = ImmutableSet.of();
    }

    @Override
    public boolean isStartChunk(CaveCarverConfiguration config, RandomSource random) {
        return random.nextFloat() <= config.probability;
    }

    @Override
    public boolean carve(
            CarvingContext context,
            CaveCarverConfiguration config,
            ChunkAccess chunk,
            Function<BlockPos, Holder<Biome>> biomePos,
            RandomSource random,
            Aquifer aquifer,
            ChunkPos sourcePos,
            CarvingMask mask) {
        int length = SectionPos.sectionToBlockCoord(this.getRange() * 2 - 1);
        int caves = random.nextInt(random.nextInt(random.nextInt(this.caveBound()) + 1) + 1);
        for (int cave = 0; cave < caves; cave++) {
            double x = sourcePos.getBlockX(random.nextInt(16));
            double y = config.y.sample(random, context);
            double z = sourcePos.getBlockZ(random.nextInt(16));
            double horizontal = config.horizontalRadiusMultiplier.sample(random);
            double vertical = config.verticalRadiusMultiplier.sample(random);
            WorldCarver.CarveSkipChecker skip =
                    (carvingContext, dx, dy, dz, blockY) -> this.shouldSkip(dx, dy, dz, -0.7);
            int tunnels = 1;
            if (random.nextInt(4) == 0) {
                float room = 1.0F + random.nextFloat() * 6.0F;
                this.createRoom(
                        context,
                        config,
                        chunk,
                        biomePos,
                        aquifer,
                        x,
                        y,
                        z,
                        room,
                        config.yScale.sample(random),
                        mask,
                        skip);
                tunnels += random.nextInt(4);
            }
            for (int tunnel = 0; tunnel < tunnels; tunnel++) {
                float yaw = random.nextFloat() * ((float) Math.PI * 2.0F);
                float pitch = (random.nextFloat() - 0.5F) / 4.0F;
                int steps = length - random.nextInt(length / 4);
                this.createTunnel(
                        context,
                        config,
                        chunk,
                        biomePos,
                        random.nextLong(),
                        aquifer,
                        x,
                        y,
                        z,
                        horizontal,
                        vertical,
                        this.thickness(random),
                        yaw,
                        pitch,
                        0,
                        steps,
                        this.verticalScale(),
                        mask,
                        skip);
            }
        }
        return true;
    }

    @Override
    protected boolean carveEllipsoid(
            CarvingContext context,
            CaveCarverConfiguration config,
            ChunkAccess chunk,
            Function<BlockPos, Holder<Biome>> biomePos,
            Aquifer aquifer,
            double x,
            double y,
            double z,
            double horizontalRadius,
            double verticalRadius,
            CarvingMask mask,
            WorldCarver.CarveSkipChecker skipChecker) {
        if (this.boxContainsSea(context, chunk, x, y, z, horizontalRadius, verticalRadius)) {
            return false;
        }
        return super.carveEllipsoid(
                context,
                config,
                chunk,
                biomePos,
                aquifer,
                x,
                y,
                z,
                horizontalRadius,
                verticalRadius,
                mask,
                skipChecker);
    }

    @Override
    protected boolean carveBlock(
            CarvingContext context,
            CaveCarverConfiguration config,
            ChunkAccess chunk,
            Function<BlockPos, Holder<Biome>> biomePos,
            CarvingMask mask,
            BlockPos.MutableBlockPos pos,
            BlockPos.MutableBlockPos scratch,
            Aquifer aquifer,
            MutableBoolean surface) {
        BlockState state = chunk.getBlockState(pos);
        if (state.is(Blocks.GRASS_BLOCK)) {
            surface.setTrue();
        }
        int y = pos.getY();
        if (y < MIN_CAVE_Y || y > MAX_CAVE_Y) {
            return false;
        }
        if (!state.getFluidState().isEmpty() || this.touchesSea(chunk, pos)) {
            return false;
        }
        if (!this.canReplaceBlock(config, state)) {
            return false;
        }
        BlockState carved = y < LAVA_LINE ? Blocks.LAVA.defaultBlockState() : CAVE_AIR;
        chunk.setBlockState(pos, carved, false);
        if (!carved.getFluidState().isEmpty()) {
            chunk.markPosForPostprocessing(pos);
        }
        if (surface.isTrue()) {
            scratch.setWithOffset(pos, Direction.DOWN);
            if (chunk.getBlockState(scratch).is(Blocks.DIRT)) {
                context.topMaterial(biomePos, chunk, scratch, false)
                        .ifPresent(top -> chunk.setBlockState(scratch, top, false));
            }
        }
        return true;
    }

    @Override
    protected boolean canReplaceBlock(CaveCarverConfiguration config, BlockState state) {
        return state.getFluidState().isEmpty() && !state.is(BlockTags.ICE) && super.canReplaceBlock(config, state);
    }

    private boolean boxContainsSea(
            CarvingContext context,
            ChunkAccess chunk,
            double x,
            double y,
            double z,
            double horizontalRadius,
            double verticalRadius) {
        ChunkPos chunkPos = chunk.getPos();
        double reach = 16.0 + horizontalRadius * 2.0;
        if (Math.abs(x - chunkPos.getMiddleBlockX()) > reach || Math.abs(z - chunkPos.getMiddleBlockZ()) > reach) {
            return false;
        }
        int originX = chunkPos.getMinBlockX();
        int originZ = chunkPos.getMinBlockZ();
        int startX = Math.max(Mth.floor(x - horizontalRadius) - originX - 1, 0);
        int endX = Math.min(Mth.floor(x + horizontalRadius) - originX, 15);
        int startY = Math.max(Mth.floor(y - verticalRadius) - 1, context.getMinGenY() + 1);
        int endY = Math.min(Mth.floor(y + verticalRadius) + 1, context.getMinGenY() + context.getGenDepth() - 1);
        int startZ = Math.max(Mth.floor(z - horizontalRadius) - originZ - 1, 0);
        int endZ = Math.min(Mth.floor(z + horizontalRadius) - originZ, 15);
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int localX = startX; localX <= endX; localX++) {
            for (int localZ = startZ; localZ <= endZ; localZ++) {
                for (int blockY = endY; blockY >= startY; blockY--) {
                    FluidState fluid = chunk.getFluidState(
                            cursor.set(chunkPos.getBlockX(localX), blockY, chunkPos.getBlockZ(localZ)));
                    if (this.sea(fluid, blockY)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean touchesSea(ChunkAccess chunk, BlockPos pos) {
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (Direction direction : Direction.values()) {
            cursor.setWithOffset(pos, direction);
            if (this.sea(chunk.getFluidState(cursor), cursor.getY())) {
                return true;
            }
        }
        int above = pos.getY() + 1;
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            cursor.set(pos.getX() + direction.getStepX(), above, pos.getZ() + direction.getStepZ());
            if (this.sea(chunk.getFluidState(cursor), above)) {
                return true;
            }
        }
        return false;
    }

    private boolean sea(FluidState fluid, int y) {
        if (fluid.is(FluidTags.WATER)) {
            return true;
        }
        return fluid.is(FluidTags.LAVA) && y >= LAVA_LINE;
    }

    private int caveBound() {
        return 40;
    }

    private float thickness(RandomSource random) {
        float thickness = random.nextFloat() * 2.0F + random.nextFloat();
        if (random.nextInt(10) == 0) {
            thickness *= random.nextFloat() * random.nextFloat() * 3.0F + 1.0F;
        }
        return thickness;
    }

    private double verticalScale() {
        return 1.0;
    }

    private void createRoom(
            CarvingContext context,
            CaveCarverConfiguration config,
            ChunkAccess chunk,
            Function<BlockPos, Holder<Biome>> biomePos,
            Aquifer aquifer,
            double x,
            double y,
            double z,
            float radius,
            double verticalRatio,
            CarvingMask mask,
            WorldCarver.CarveSkipChecker skipChecker) {
        double horizontal = 1.5 + Mth.sin((float) Math.PI / 2.0F) * radius;
        this.carveEllipsoid(
                context,
                config,
                chunk,
                biomePos,
                aquifer,
                x + 1.0,
                y,
                z,
                horizontal,
                horizontal * verticalRatio,
                mask,
                skipChecker);
    }

    private void createTunnel(
            CarvingContext context,
            CaveCarverConfiguration config,
            ChunkAccess chunk,
            Function<BlockPos, Holder<Biome>> biomePos,
            long seed,
            Aquifer aquifer,
            double x,
            double y,
            double z,
            double horizontalMultiplier,
            double verticalMultiplier,
            float thickness,
            float yaw,
            float pitch,
            int index,
            int length,
            double verticalRatio,
            CarvingMask mask,
            WorldCarver.CarveSkipChecker skipChecker) {
        RandomSource random = RandomSource.create(seed);
        int branchAt = random.nextInt(length / 2) + length / 4;
        boolean steep = random.nextInt(6) == 0;
        float yawDrift = 0.0F;
        float pitchDrift = 0.0F;
        for (int step = index; step < length; step++) {
            double horizontal = 1.5 + Mth.sin((float) Math.PI * step / length) * thickness;
            double vertical = horizontal * verticalRatio;
            float cosPitch = Mth.cos(pitch);
            x += Mth.cos(yaw) * cosPitch;
            y += Mth.sin(pitch);
            z += Mth.sin(yaw) * cosPitch;
            pitch *= steep ? 0.92F : 0.7F;
            pitch += pitchDrift * 0.1F;
            yaw += yawDrift * 0.1F;
            pitchDrift *= 0.9F;
            yawDrift *= 0.75F;
            pitchDrift += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0F;
            yawDrift += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0F;
            if (step == branchAt && thickness > 1.0F) {
                this.createTunnel(
                        context,
                        config,
                        chunk,
                        biomePos,
                        random.nextLong(),
                        aquifer,
                        x,
                        y,
                        z,
                        horizontalMultiplier,
                        verticalMultiplier,
                        random.nextFloat() * 0.5F + 0.5F,
                        yaw - ((float) Math.PI / 2.0F),
                        pitch / 3.0F,
                        step,
                        length,
                        1.0,
                        mask,
                        skipChecker);
                this.createTunnel(
                        context,
                        config,
                        chunk,
                        biomePos,
                        random.nextLong(),
                        aquifer,
                        x,
                        y,
                        z,
                        horizontalMultiplier,
                        verticalMultiplier,
                        random.nextFloat() * 0.5F + 0.5F,
                        yaw + ((float) Math.PI / 2.0F),
                        pitch / 3.0F,
                        step,
                        length,
                        1.0,
                        mask,
                        skipChecker);
                return;
            }
            if (random.nextInt(4) == 0) {
                continue;
            }
            if (!canReach(chunk.getPos(), x, z, step, length, thickness)) {
                return;
            }
            this.carveEllipsoid(
                    context,
                    config,
                    chunk,
                    biomePos,
                    aquifer,
                    x,
                    y,
                    z,
                    horizontal * horizontalMultiplier,
                    vertical * verticalMultiplier,
                    mask,
                    skipChecker);
        }
    }

    private static boolean shouldSkip(double x, double y, double z, double floor) {
        return y <= floor || x * x + y * y + z * z >= 1.0;
    }
}
