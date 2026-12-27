package io.github.ron1196.circleofcraft.world.terrain.layer;

import io.github.ron1196.circleofcraft.world.terrain.TerrainBiomes;

/**
 * Replaces some dry cells with Elephant Graveyard. A separate layer, because a new entry in the
 * scattered biome list would reshuffle every biome in existing worlds.
 */
public final class GraveyardLayer extends Layer {

    private static final int RARITY = 5;

    public GraveyardLayer(long seed, Layer parent) {
        super(seed);
        this.parent = parent;
    }

    @Override
    public int[] getInts(int x, int z, int width, int height) {
        int[] ids = this.parent.getInts(x, z, width, height);
        int[] result = new int[width * height];
        for (int dz = 0; dz < height; dz++) {
            for (int dx = 0; dx < width; dx++) {
                initChunkSeed(dx + x, dz + z);
                int id = ids[dx + dz * width];
                boolean dry = id == TerrainBiomes.ARID_SAVANNAH || id == TerrainBiomes.DESERT;
                result[dx + dz * width] = dry && nextInt(RARITY) == 0 ? TerrainBiomes.ELEPHANT_GRAVEYARD : id;
            }
        }
        return result;
    }
}
