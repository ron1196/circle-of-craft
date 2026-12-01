package io.github.ron1196.circleofcraft.world.terrain.layer;

public final class FuzzyZoomLayer extends ZoomLayer {

    public FuzzyZoomLayer(long seed, Layer parent) {
        super(seed, parent);
    }

    @Override
    protected int chooseCorner(int a, int b, int c, int d) {
        return choose(a, b, c, d);
    }
}
