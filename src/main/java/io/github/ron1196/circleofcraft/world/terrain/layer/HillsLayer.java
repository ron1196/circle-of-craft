package io.github.ron1196.circleofcraft.world.terrain.layer;

import io.github.ron1196.circleofcraft.world.terrain.TerrainBiomes;

public final class HillsLayer extends Layer {

    public HillsLayer(long seed, Layer parent) {
        super(seed);
        this.parent = parent;
    }

    @Override
    public int[] getInts(int x, int z, int width, int height) {
        int sampleWidth = width + 2;
        int[] parentValues = this.parent.getInts(x - 1, z - 1, sampleWidth, height + 2);
        int[] result = new int[width * height];
        for (int dz = 0; dz < height; dz++) {
            for (int dx = 0; dx < width; dx++) {
                initChunkSeed(dx + x, dz + z);
                int center = parentValues[dx + 1 + (dz + 1) * sampleWidth];
                int chosen = center;
                if (nextInt(3) == 0) {
                    if (center == TerrainBiomes.RAINFOREST) {
                        chosen = TerrainBiomes.RAINFOREST_HILLS;
                    } else if (center == TerrainBiomes.OUTLANDS) {
                        chosen = TerrainBiomes.OUTLANDS_MOUNTAINS;
                    }
                    if (chosen != center) {
                        int north = parentValues[dx + 1 + dz * sampleWidth];
                        int east = parentValues[dx + 2 + (dz + 1) * sampleWidth];
                        int west = parentValues[dx + (dz + 1) * sampleWidth];
                        int south = parentValues[dx + 1 + (dz + 2) * sampleWidth];
                        if (!(north == center && east == center && west == center && south == center)) {
                            chosen = center;
                        }
                    }
                }
                result[dx + dz * width] = chosen;
            }
        }
        return result;
    }
}
