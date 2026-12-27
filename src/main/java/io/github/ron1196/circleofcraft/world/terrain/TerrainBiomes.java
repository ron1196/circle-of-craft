package io.github.ron1196.circleofcraft.world.terrain;

/**
 * Biome ids and height parameters used by the terrain sampler. Ids are all positive so the
 * river initializer treats the whole map as land.
 */
public final class TerrainBiomes {

    public static final int SAVANNAH = 1;
    public static final int RAINFOREST = 2;
    public static final int MOUNTAINS = 3;
    public static final int ARID_SAVANNAH = 4;
    public static final int DESERT = 5;
    public static final int GRASSLAND_SAVANNAH = 6;
    public static final int WOODED_SAVANNAH = 7;
    public static final int BANANA_FOREST = 8;
    public static final int RAINFOREST_HILLS = 9;
    public static final int RIVER = 10;
    public static final int OUTLANDS = 11;
    public static final int OUTLANDS_MOUNTAINS = 12;
    public static final int OUTLANDS_RIVER = 13;
    public static final int UPENDI = 14;
    public static final int PRIDE_ROCK = 15;
    public static final int ELEPHANT_GRAVEYARD = 16;

    public static final int COUNT = 17;

    private static final float[] DEPTH = new float[COUNT];
    private static final float[] SCALE = new float[COUNT];

    static {
        set(SAVANNAH, 0.1F, 0.3F);
        set(RAINFOREST, 0.05F, 0.55F);
        set(MOUNTAINS, 0.7F, 1.1F);
        set(WOODED_SAVANNAH, 0.2F, 0.4F);
        set(RAINFOREST_HILLS, 0.6F, 1.6F);
        set(PRIDE_ROCK, 0.1F, 0.1F);
        set(RIVER, -0.5F, 0.0F);
        set(ARID_SAVANNAH, 0.08F, 0.13F);
        set(DESERT, 0.2F, 0.4F);
        set(GRASSLAND_SAVANNAH, 0.1F, 0.1F);
        set(BANANA_FOREST, 0.4F, 0.4F);
        set(OUTLANDS, 0.16F, 0.2F);
        set(OUTLANDS_MOUNTAINS, 0.8F, 2.0F);
        set(OUTLANDS_RIVER, -0.5F, 0.0F);
        set(UPENDI, -0.05F, 2.0F);
        set(ELEPHANT_GRAVEYARD, 0.2F, 0.35F);
    }

    private TerrainBiomes() {}

    private static void set(int id, float depth, float scale) {
        DEPTH[id] = depth;
        SCALE[id] = scale;
    }

    public static float depth(int id) {
        return DEPTH[id];
    }

    public static float scale(int id) {
        return SCALE[id];
    }

    public static boolean isRainforest(int id) {
        return id == RAINFOREST || id == RAINFOREST_HILLS;
    }

    public static int idForPath(String path) {
        return switch (path) {
            case "pride_rock" -> PRIDE_ROCK;
            case "savannah" -> SAVANNAH;
            case "rainforest" -> RAINFOREST;
            case "pride_mountains" -> MOUNTAINS;
            case "arid_savannah" -> ARID_SAVANNAH;
            case "pride_desert" -> DESERT;
            case "grassland_savannah" -> GRASSLAND_SAVANNAH;
            case "wooded_savannah" -> WOODED_SAVANNAH;
            case "banana_forest" -> BANANA_FOREST;
            case "rainforest_hills" -> RAINFOREST_HILLS;
            case "pride_river" -> RIVER;
            case "outlands" -> OUTLANDS;
            case "outlands_mountains" -> OUTLANDS_MOUNTAINS;
            case "outlands_river" -> OUTLANDS_RIVER;
            case "upendi" -> UPENDI;
            case "elephant_graveyard" -> ELEPHANT_GRAVEYARD;
            default -> -1;
        };
    }

    /**
     * PRIDE_ROCK and ELEPHANT_GRAVEYARD are left out: worlds saved before they existed store a biome list
     * without them, and a missing required id stops such a world from loading.
     */
    public static int[] requiredIds(TerrainLayout layout) {
        return switch (layout) {
            case PRIDE_LANDS -> new int[] {
                SAVANNAH,
                RAINFOREST,
                MOUNTAINS,
                ARID_SAVANNAH,
                DESERT,
                GRASSLAND_SAVANNAH,
                WOODED_SAVANNAH,
                BANANA_FOREST,
                RAINFOREST_HILLS,
                RIVER
            };
            case OUTLANDS -> new int[] {OUTLANDS, OUTLANDS_MOUNTAINS, OUTLANDS_RIVER};
            case UPENDI -> new int[] {UPENDI};
        };
    }
}
