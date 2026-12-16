package io.github.ron1196.circleofcraft.world.structure;

import java.util.Map;
import java.util.function.IntBinaryOperator;
import net.minecraft.world.level.NoiseColumn;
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
                "rafiki_tree",
                new FourCornersStrategy(30),
                "zira_mound",
                new AboveSeaLevelStrategy(),
                "treasure_mound",
                new AboveSeaLevelStrategy(),
                ModStructurePiece.TICKET_BOOTH_ID,
                new TicketBoothStrategy(),
                "timon_pumbaa_lodge",
                new AboveSeaLevelStrategy());
    }

    static ModPlacementStrategy forStructure(String path) {
        return Registry.STRATEGIES.getOrDefault(path, Registry.DEFAULT);
    }

    static int getHeight(GenerationContext context, int x, int z) {
        return context.chunkGenerator()
                .getFirstOccupiedHeight(
                        x, z, Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState());
    }

    /** The booth needs stable footings and a fairly level lot for its single floor. */
    static class TicketBoothStrategy extends ModPlacementStrategy {
        private static final int[][] FOOTINGS = {{-3, 0}, {-3, 3}, {7, 3}, {11, 4}, {3, 5}, {3, 2}};

        @Override
        boolean isValid(GenerationContext context, int x, int y, int z) {
            return hasSuitableTerrain(y, context.chunkGenerator().getSeaLevel(), (dx, dz) -> context.chunkGenerator()
                    .getFirstOccupiedHeight(
                            x + dx,
                            z + dz,
                            Heightmap.Types.OCEAN_FLOOR_WG,
                            context.heightAccessor(),
                            context.randomState()));
        }

        static boolean hasSuitableTerrain(int surfaceY, int seaLevel, IntBinaryOperator heightAtOffset) {
            if (surfaceY - 1 <= seaLevel) {
                return false;
            }
            for (int[] footing : FOOTINGS) {
                if (heightAtOffset.applyAsInt(footing[0], footing[1]) != surfaceY) {
                    return false;
                }
            }
            for (int dx = -4; dx <= 16; dx += 2) {
                for (int dz = -3; dz <= 10; dz += 2) {
                    int height = heightAtOffset.applyAsInt(dx, dz);
                    if (height > surfaceY || height < surfaceY - 2) {
                        return false;
                    }
                }
            }
            return true;
        }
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
