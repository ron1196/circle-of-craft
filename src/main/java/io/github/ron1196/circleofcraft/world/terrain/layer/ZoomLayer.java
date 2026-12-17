package io.github.ron1196.circleofcraft.world.terrain.layer;

public class ZoomLayer extends Layer {

    public ZoomLayer(long seed, Layer parent) {
        super(seed);
        this.parent = parent;
    }

    public static Layer magnify(long seed, Layer layer, int count) {
        for (int i = 0; i < count; i++) {
            layer = new ZoomLayer(seed + i, layer);
        }
        return layer;
    }

    @Override
    public int[] getInts(int x, int z, int width, int height) {
        int parentX = x >> 1;
        int parentZ = z >> 1;
        int parentWidth = (width >> 1) + 2;
        int parentHeight = (height >> 1) + 2;
        int[] parentValues = this.parent.getInts(parentX, parentZ, parentWidth, parentHeight);
        int zoomWidth = (parentWidth - 1) << 1;
        int zoomHeight = (parentHeight - 1) << 1;
        int[] zoomed = new int[zoomWidth * zoomHeight];
        for (int pz = 0; pz < parentHeight - 1; pz++) {
            int row = (pz << 1) * zoomWidth;
            int north = parentValues[pz * parentWidth];
            int south = parentValues[(pz + 1) * parentWidth];
            for (int px = 0; px < parentWidth - 1; px++) {
                initChunkSeed((long) (px + parentX) << 1, (long) (pz + parentZ) << 1);
                int northEast = parentValues[px + 1 + pz * parentWidth];
                int southEast = parentValues[px + 1 + (pz + 1) * parentWidth];
                zoomed[row] = north;
                zoomed[row++ + zoomWidth] = chooseZoom(north, south);
                zoomed[row] = chooseZoom(north, northEast);
                zoomed[row++ + zoomWidth] = chooseCorner(north, northEast, south, southEast);
                north = northEast;
                south = southEast;
            }
        }
        int[] result = new int[width * height];
        for (int rowIndex = 0; rowIndex < height; rowIndex++) {
            System.arraycopy(zoomed, (rowIndex + (z & 1)) * zoomWidth + (x & 1), result, rowIndex * width, width);
        }
        return result;
    }

    protected int chooseZoom(int a, int b) {
        return choose(a, b);
    }

    protected int chooseCorner(int a, int b, int c, int d) {
        return modeOrRandom(a, b, c, d);
    }
}
