package io.github.ron1196.circleofcraft.world.structure;

import java.util.Map;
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
                "zira_mound", new AboveSeaLevelStrategy(),
                "treasure_mound", new AboveSeaLevelStrategy(),
                "ticket_booth", new TicketBoothStrategy(),
                "timon_pumbaa_lodge", new AboveSeaLevelStrategy());
    }

    static ModPlacementStrategy forStructure(String path) {
        return Registry.STRATEGIES.getOrDefault(path, Registry.DEFAULT);
    }

    /**
     * The booth keeps one floor height. Footings have to be that ground, and the lot cannot rise into the building or
     * fall away into a cliff.
     */
    static class TicketBoothStrategy extends ModPlacementStrategy {
        private static final int[][] FOOTING = {{-3, 0}, {-3, 3}, {7, 3}, {11, 4}, {3, 5}, {3, 2}};

        @Override
        boolean isValid(GenerationContext context, int x, int y, int z) {
            int floor = y - 1;
            if (floor <= context.chunkGenerator().getSeaLevel()) {
                return false;
            }
            for (int[] spot : FOOTING) {
                if (surface(context, x + spot[0], z + spot[1]) != y) {
                    return false;
                }
            }
            for (int dx = -4; dx <= 16; dx += 2) {
                for (int dz = -3; dz <= 10; dz += 2) {
                    int top = surface(context, x + dx, z + dz);
                    if (top > y || top < y - 2) {
                        return false;
                    }
                }
            }
            return true;
        }

        private static int surface(GenerationContext context, int x, int z) {
            return context.chunkGenerator()
                    .getFirstOccupiedHeight(
                            x, z, Heightmap.Types.OCEAN_FLOOR_WG, context.heightAccessor(), context.randomState());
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
