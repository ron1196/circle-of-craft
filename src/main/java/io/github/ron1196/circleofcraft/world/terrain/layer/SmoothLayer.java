package io.github.ron1196.circleofcraft.world.terrain.layer;

public final class SmoothLayer extends Layer {

    public SmoothLayer(long seed, Layer parent) {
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
                int center = parentValues[dx + 1 + (dz + 1) * sampleWidth];
                int up = parentValues[dx + 1 + dz * sampleWidth];
                int down = parentValues[dx + 1 + (dz + 2) * sampleWidth];
                int left = parentValues[dx + (dz + 1) * sampleWidth];
                int right = parentValues[dx + 2 + (dz + 1) * sampleWidth];
                boolean xMatch = left == right;
                boolean zMatch = up == down;
                if (xMatch == zMatch) {
                    if (xMatch) {
                        initChunkSeed(dx + x, dz + z);
                        result[dx + dz * width] = nextInt(2) == 0 ? left : up;
                    } else {
                        result[dx + dz * width] = center;
                    }
                } else {
                    result[dx + dz * width] = xMatch ? left : up;
                }
            }
        }
        return result;
    }
}
