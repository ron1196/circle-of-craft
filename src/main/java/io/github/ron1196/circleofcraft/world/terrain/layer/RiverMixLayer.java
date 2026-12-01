package io.github.ron1196.circleofcraft.world.terrain.layer;

public final class RiverMixLayer extends Layer {

    private final Layer biomes;
    private final Layer rivers;

    public RiverMixLayer(long seed, Layer biomes, Layer rivers) {
        super(seed);
        this.biomes = biomes;
        this.rivers = rivers;
    }

    @Override
    public void initWorldGenSeed(long seed) {
        this.biomes.initWorldGenSeed(seed);
        this.rivers.initWorldGenSeed(seed);
        super.initWorldGenSeed(seed);
    }

    @Override
    public int[] getInts(int x, int z, int width, int height) {
        int[] biomeValues = this.biomes.getInts(x, z, width, height);
        int[] riverValues = this.rivers.getInts(x, z, width, height);
        int[] result = new int[width * height];
        for (int i = 0; i < result.length; i++) {
            result[i] = riverValues[i] >= 0 ? riverValues[i] : biomeValues[i];
        }
        return result;
    }
}
