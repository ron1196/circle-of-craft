package io.github.ron1196.circleofcraft.world.terrain;

import java.util.Random;

/**
<<<<<<< HEAD
 * Classic height-field terrain. Land biomes sit above sea level. Only river biomes, and the
=======
 * Height-field surface terrain. Land biomes sit above sea level. Only river biomes, and the
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
 * occasional low noise pocket, drop below it. There is no continental ocean mask.
 */
public final class TerrainNoise {

    public static final int SEA_LEVEL = 63;
<<<<<<< HEAD
    public static final int CLASSIC_HEIGHT = 128;
=======
    public static final int SURFACE_HEIGHT = 128;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    public static final byte AIR = 0;
    public static final byte STONE = 1;
    public static final byte FLUID = 2;

    private static final int CELL = 4;
    private static final int FIELD_X = 5;
    private static final int FIELD_Y = 17;
    private static final int FIELD_Z = 5;
    private static final float[] WEIGHTS = new float[25];

    static {
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                WEIGHTS[x + 2 + (z + 2) * 5] = 10.0F / (float) Math.sqrt(x * x + z * z + 0.2F);
            }
        }
    }

<<<<<<< HEAD
    private final LegacyOctaves lowNoise;
    private final LegacyOctaves highNoise;
    private final LegacyOctaves selector;
    private final LegacyOctaves surfaceNoise;
    private final LegacyOctaves depthNoise;
    private final LegacyOctaves scaleNoise;

    public TerrainNoise(long seed) {
        Random random = new Random(seed);
        this.lowNoise = new LegacyOctaves(random, 16);
        this.highNoise = new LegacyOctaves(random, 16);
        this.selector = new LegacyOctaves(random, 8);
        this.surfaceNoise = new LegacyOctaves(random, 4);
        this.depthNoise = new LegacyOctaves(random, 10);
        this.scaleNoise = new LegacyOctaves(random, 16);
=======
    private final OctaveNoise lowNoise;
    private final OctaveNoise highNoise;
    private final OctaveNoise selector;
    private final OctaveNoise surfaceNoise;
    private final OctaveNoise depthNoise;
    private final OctaveNoise scaleNoise;

    public TerrainNoise(long seed) {
        Random random = new Random(seed);
        this.lowNoise = new OctaveNoise(random, 16);
        this.highNoise = new OctaveNoise(random, 16);
        this.selector = new OctaveNoise(random, 8);
        this.surfaceNoise = new OctaveNoise(random, 4);
        this.depthNoise = new OctaveNoise(random, 10);
        this.scaleNoise = new OctaveNoise(random, 16);
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }

    public double[] surfaceNoise(int chunkX, int chunkZ) {
        return this.surfaceNoise.sample3d(null, chunkX * 16, 0, chunkZ * 16, 16, 1, 16, 0.0625D, 0.0625D, 0.0625D);
    }

    /**
     * Fills a chunk-local volume indexed {@code (x * 16 + z) * 128 + y} with air, stone, or fluid.
     * {@code biomes} is sampled in layer coordinates, where one unit is four blocks.
     */
    public byte[] fillChunk(int chunkX, int chunkZ, BiomeSampler biomes, boolean biasedBlend) {
        double[] field = densityField(chunkX, chunkZ, biomes, biasedBlend);
<<<<<<< HEAD
        byte[] blocks = new byte[16 * 16 * CLASSIC_HEIGHT];
=======
        byte[] blocks = new byte[16 * 16 * SURFACE_HEIGHT];
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        for (int cellX = 0; cellX < CELL; cellX++) {
            for (int cellZ = 0; cellZ < CELL; cellZ++) {
                for (int cellY = 0; cellY < 16; cellY++) {
                    double d1 = fieldAt(field, cellX, cellZ, cellY);
                    double d2 = fieldAt(field, cellX, cellZ + 1, cellY);
                    double d3 = fieldAt(field, cellX + 1, cellZ, cellY);
                    double d4 = fieldAt(field, cellX + 1, cellZ + 1, cellY);
                    double d5 = (fieldAt(field, cellX, cellZ, cellY + 1) - d1) * 0.125D;
                    double d6 = (fieldAt(field, cellX, cellZ + 1, cellY + 1) - d2) * 0.125D;
                    double d7 = (fieldAt(field, cellX + 1, cellZ, cellY + 1) - d3) * 0.125D;
                    double d8 = (fieldAt(field, cellX + 1, cellZ + 1, cellY + 1) - d4) * 0.125D;
                    for (int subY = 0; subY < 8; subY++) {
                        double alongX0 = d1;
                        double alongX1 = d2;
                        double stepX0 = (d3 - d1) * 0.25D;
                        double stepX1 = (d4 - d2) * 0.25D;
                        for (int subX = 0; subX < 4; subX++) {
                            int x = cellX * 4 + subX;
                            double stepZ = (alongX1 - alongX0) * 0.25D;
                            double density = alongX0 - stepZ;
                            for (int subZ = 0; subZ < 4; subZ++) {
                                density += stepZ;
                                int z = cellZ * 4 + subZ;
                                int y = cellY * 8 + subY;
                                byte material = AIR;
                                if (density > 0.0D) {
                                    material = STONE;
                                } else if (y < SEA_LEVEL) {
                                    material = FLUID;
                                }
<<<<<<< HEAD
                                blocks[(x * 16 + z) * CLASSIC_HEIGHT + y] = material;
=======
                                blocks[(x * 16 + z) * SURFACE_HEIGHT + y] = material;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
                            }
                            alongX0 += stepX0;
                            alongX1 += stepX1;
                        }
                        d1 += d5;
                        d2 += d6;
                        d3 += d7;
                        d4 += d8;
                    }
                }
            }
        }
        return blocks;
    }

    public int surfaceY(int blockX, int blockZ, BiomeSampler biomes, boolean biasedBlend) {
        int chunkX = Math.floorDiv(blockX, 16);
        int chunkZ = Math.floorDiv(blockZ, 16);
        byte[] blocks = fillChunk(chunkX, chunkZ, biomes, biasedBlend);
        int localX = Math.floorMod(blockX, 16);
        int localZ = Math.floorMod(blockZ, 16);
<<<<<<< HEAD
        int base = (localX * 16 + localZ) * CLASSIC_HEIGHT;
        for (int y = CLASSIC_HEIGHT - 1; y >= 0; y--) {
=======
        int base = (localX * 16 + localZ) * SURFACE_HEIGHT;
        for (int y = SURFACE_HEIGHT - 1; y >= 0; y--) {
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            if (blocks[base + y] != AIR) {
                return y;
            }
        }
        return 0;
    }

    private double[] densityField(int chunkX, int chunkZ, BiomeSampler biomes, boolean biasedBlend) {
        int originX = chunkX * 4;
        int originZ = chunkZ * 4;
        int[] biomeIds = biomes.sample(originX - 2, originZ - 2, FIELD_X + 5, FIELD_Z + 5);
        double horizontal = 684.412D;
        double vertical = 684.412D;
<<<<<<< HEAD
        // Sampled so the octave stack matches the classic initializer. The values are not used.
=======
        // Sampled to advance the noise stream consistently; values are unused.
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        this.depthNoise.sample2d(null, originX, originZ, FIELD_X, FIELD_Z, 1.121D, 1.121D);
        double[] scale = this.scaleNoise.sample2d(null, originX, originZ, FIELD_X, FIELD_Z, 200.0D, 200.0D);
        double[] selector = this.selector.sample3d(
                null,
                originX,
                0,
                originZ,
                FIELD_X,
                FIELD_Y,
                FIELD_Z,
                horizontal / 80.0D,
                vertical / 160.0D,
                horizontal / 80.0D);
        double[] low = this.lowNoise.sample3d(
                null, originX, 0, originZ, FIELD_X, FIELD_Y, FIELD_Z, horizontal, vertical, horizontal);
        double[] high = this.highNoise.sample3d(
                null, originX, 0, originZ, FIELD_X, FIELD_Y, FIELD_Z, horizontal, vertical, horizontal);
        double[] field = new double[FIELD_X * FIELD_Y * FIELD_Z];
        int noiseIndex = 0;
        int scaleIndex = 0;
        int stride = FIELD_X + 5;
        for (int x = 0; x < FIELD_X; x++) {
            for (int z = 0; z < FIELD_Z; z++) {
                float scaleSum = biasedBlend ? 1.0F : 0.0F;
                float depthSum = biasedBlend ? 0.1F : 0.0F;
                float weightSum = biasedBlend ? 0.4F : 0.0F;
                int center = biomeIds[x + 2 + (z + 2) * stride];
                float centerDepth = TerrainBiomes.depth(center);
                for (int ox = -2; ox <= 2; ox++) {
                    for (int oz = -2; oz <= 2; oz++) {
                        int neighbor = biomeIds[x + ox + 2 + (z + oz + 2) * stride];
                        float neighborDepth = TerrainBiomes.depth(neighbor);
                        float weight = WEIGHTS[ox + 2 + (oz + 2) * 5] / (neighborDepth + 2.0F);
                        if (neighborDepth > centerDepth) {
                            weight /= 2.0F;
                        }
                        scaleSum += TerrainBiomes.scale(neighbor) * weight;
                        depthSum += neighborDepth * weight;
                        weightSum += weight;
                    }
                }
                scaleSum /= weightSum;
                depthSum /= weightSum;
                scaleSum = scaleSum * 0.9F + 0.1F;
                depthSum = (depthSum * 4.0F - 1.0F) / 8.0F;
                double scaleWarp = scale[scaleIndex] / 8000.0D;
                if (scaleWarp < 0.0D) {
                    scaleWarp = -scaleWarp * 0.3D;
                }
                scaleWarp = scaleWarp * 3.0D - 2.0D;
                if (scaleWarp < 0.0D) {
                    scaleWarp /= 2.0D;
                    if (scaleWarp < -1.0D) {
                        scaleWarp = -1.0D;
                    }
                    scaleWarp /= 1.4D;
                    scaleWarp /= 2.0D;
                } else {
                    if (scaleWarp > 1.0D) {
                        scaleWarp = 1.0D;
                    }
                    scaleWarp /= 8.0D;
                }
                scaleIndex++;
                for (int y = 0; y < FIELD_Y; y++) {
                    double depthOffset = depthSum + scaleWarp * 0.2D;
                    depthOffset = depthOffset * FIELD_Y / 16.0D;
                    double centerY = FIELD_Y / 2.0D + depthOffset * 4.0D;
                    double distance = (y - centerY) * 12.0D * 128.0D / 128.0D / scaleSum;
                    if (distance < 0.0D) {
                        distance *= 4.0D;
                    }
                    double lowValue = low[noiseIndex] / 512.0D;
                    double highValue = high[noiseIndex] / 512.0D;
                    double select = (selector[noiseIndex] / 10.0D + 1.0D) / 2.0D;
                    double density;
                    if (select < 0.0D) {
                        density = lowValue;
                    } else if (select > 1.0D) {
                        density = highValue;
                    } else {
                        density = lowValue + (highValue - lowValue) * select;
                    }
                    density -= distance;
                    if (y > FIELD_Y - 4) {
                        double fade = (y - (FIELD_Y - 4)) / 3.0D;
                        density = density * (1.0D - fade) + -10.0D * fade;
                    }
                    field[noiseIndex] = density;
                    noiseIndex++;
                }
            }
        }
        return field;
    }

    private static double fieldAt(double[] field, int x, int z, int y) {
        return field[(x * FIELD_Z + z) * FIELD_Y + y];
    }

    @FunctionalInterface
    public interface BiomeSampler {
        int[] sample(int x, int z, int width, int height);
    }
}
