package io.github.ron1196.circleofcraft.world.structure;

import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure.GenerationContext;

/**
 * Strategy pattern for validating structure placement terrain. Each subclass encapsulates a
 * different validation approach.
 */
public abstract class ModPlacementStrategy {

    abstract boolean isValid(GenerationContext context, int x, int y, int z);

    /** Lazy holder — avoids class loading deadlock from superclass referencing subclasses. */
    private static class Registry {
        static final ModPlacementStrategy DEFAULT = new NoFluidStrategy();

        static final Map<String, ModPlacementStrategy> STRATEGIES = Map.of(
                "rafiki_tree", new FourCornersStrategy(30),
                "zira_mound", new AboveSeaLevelStrategy(),
                "treasure_mound", new AboveSeaLevelStrategy(),
                "ticket_booth", new FourCornersStrategy(7),
                "timon_pumbaa_lodge", new AboveSeaLevelStrategy(),
                "giant_ribcage", new LevelGroundStrategy(12, 4, 32),
                "giant_elephant_skull", new LevelGroundStrategy(12, 3, 32));
    }

    static ModPlacementStrategy forStructure(String path) {
        return Registry.STRATEGIES.getOrDefault(path, Registry.DEFAULT);
    }

    static int getHeight(GenerationContext context, int x, int z) {
        return context.chunkGenerator()
                .getFirstOccupiedHeight(
                        x, z, Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState());
    }

    /** Large footprint — all 4 corners must be above sea level. */
    static class FourCornersStrategy extends ModPlacementStrategy {
        private final int radius;

        FourCornersStrategy(int radius) {
            this.radius = radius;
        }

        @Override
        boolean isValid(GenerationContext context, int x, int y, int z) {
            int seaLevel = context.chunkGenerator().getSeaLevel();
            int h1 = getHeight(context, x - radius, z - radius);
            int h2 = getHeight(context, x + radius, z - radius);
            int h3 = getHeight(context, x - radius, z + radius);
            int h4 = getHeight(context, x + radius, z + radius);
            return Math.min(Math.min(h1, h2), Math.min(h3, h4)) >= seaLevel;
        }
    }

    /** Dry, fairly level ground, far enough inside its biome not to straddle the border. */
    static class LevelGroundStrategy extends ModPlacementStrategy {
        private final int radius;
        private final int maxStep;
        private final int biomeMargin;

        LevelGroundStrategy(int radius, int maxStep, int biomeMargin) {
            this.radius = radius;
            this.maxStep = maxStep;
            this.biomeMargin = biomeMargin;
        }

        @Override
        boolean isValid(GenerationContext context, int x, int y, int z) {
            if (!isInsideBiome(context, x, y, z)) {
                return false;
            }
            int seaLevel = context.chunkGenerator().getSeaLevel();
            for (int dx = -this.radius; dx <= this.radius; dx += this.radius) {
                for (int dz = -this.radius; dz <= this.radius; dz += this.radius) {
                    int height = getHeight(context, x + dx, z + dz);
                    if (height < seaLevel || Math.abs(height - y) > this.maxStep) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean isInsideBiome(GenerationContext context, int x, int y, int z) {
            Holder<Biome> center = biomeAt(context, x, y, z);
            for (int dx = -this.biomeMargin; dx <= this.biomeMargin; dx += this.biomeMargin) {
                for (int dz = -this.biomeMargin; dz <= this.biomeMargin; dz += this.biomeMargin) {
                    if (!biomeAt(context, x + dx, y, z + dz).equals(center)) {
                        return false;
                    }
                }
            }
            return true;
        }

        private static Holder<Biome> biomeAt(GenerationContext context, int x, int y, int z) {
            return context.biomeSource()
                    .getNoiseBiome(
                            QuartPos.fromBlock(x),
                            QuartPos.fromBlock(y),
                            QuartPos.fromBlock(z),
                            context.randomState().sampler());
        }
    }

    /** Y minimum check — reject at or below sea level (avoids lava lakes / ocean). */
    static class AboveSeaLevelStrategy extends ModPlacementStrategy {
        @Override
        boolean isValid(GenerationContext context, int x, int y, int z) {
            return y > context.chunkGenerator().getSeaLevel();
        }
    }

    /** Fallback — check surface block isn't fluid. */
    static class NoFluidStrategy extends ModPlacementStrategy {
        @Override
        boolean isValid(GenerationContext context, int x, int y, int z) {
            // Reject at or below sea level (catches rivers/lakes in land biomes)
            if (y <= context.chunkGenerator().getSeaLevel()) return false;
            NoiseColumn column =
                    context.chunkGenerator().getBaseColumn(x, z, context.heightAccessor(), context.randomState());
            return column.getBlock(y - 1).getFluidState().isEmpty();
        }
    }
}
