package io.github.ron1196.circleofcraft.world.terrain.layer;

public final class RiverInitLayer extends Layer {

    public RiverInitLayer(long seed, Layer parent) {
        super(seed);
        this.parent = parent;
    }

    @Override
    public int[] getInts(int x, int z, int width, int height) {
        int[] parentValues = this.parent.getInts(x, z, width, height);
        int[] result = new int[width * height];
        for (int dz = 0; dz < height; dz++) {
            for (int dx = 0; dx < width; dx++) {
                initChunkSeed(dx + x, dz + z);
                int index = dx + dz * width;
                result[index] = parentValues[index] > 0 ? nextInt(2) + 2 : 0;
            }
        }
        return result;
    }
}
