package io.github.ron1196.circleofcraft.world.terrain.layer;

/** Marks cells whose river-noise neighbors disagree. Those cells become the dimension's river. */
public final class RiverLayer extends Layer {

    private final int riverId;

    public RiverLayer(long seed, Layer parent, int riverId) {
        super(seed);
        this.parent = parent;
        this.riverId = riverId;
    }

    @Override
    public int[] getInts(int x, int z, int width, int height) {
        int sampleWidth = width + 2;
        int[] parentValues = this.parent.getInts(x - 1, z - 1, sampleWidth, height + 2);
        int[] result = new int[width * height];
        for (int dz = 0; dz < height; dz++) {
            for (int dx = 0; dx < width; dx++) {
                int center = parentValues[dx + 1 + (dz + 1) * sampleWidth];
                int west = parentValues[dx + (dz + 1) * sampleWidth];
                int east = parentValues[dx + 2 + (dz + 1) * sampleWidth];
                int north = parentValues[dx + 1 + dz * sampleWidth];
                int south = parentValues[dx + 1 + (dz + 2) * sampleWidth];
                boolean land = center != 0 && west != 0 && east != 0 && north != 0 && south != 0;
                boolean uniform = center == west && center == east && center == north && center == south;
                result[dx + dz * width] = land && uniform ? -1 : this.riverId;
            }
        }
        return result;
    }
}
