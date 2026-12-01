package io.github.ron1196.circleofcraft.world.terrain.layer;

public final class BiomePickLayer extends Layer {

    private final int[] biomes;

    int[] biomes() {
        return this.biomes;
    }

    public BiomePickLayer(long seed, Layer parent, int[] biomes) {
        super(seed);
        this.parent = parent;
        this.biomes = biomes;
    }

    public BiomePickLayer(long seed, int[] biomes) {
        this(seed, null, biomes);
    }

    @Override
    public int[] getInts(int x, int z, int width, int height) {
        int[] result = new int[width * height];
        for (int dz = 0; dz < height; dz++) {
            for (int dx = 0; dx < width; dx++) {
                initChunkSeed(dx + x, dz + z);
                result[dx + dz * width] = this.biomes[nextInt(this.biomes.length)];
            }
        }
        return result;
    }
}
