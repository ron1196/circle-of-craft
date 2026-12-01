package io.github.ron1196.circleofcraft.world.terrain;

import java.util.Random;

/** Octave-compatible value noise used by the classic terrain sampler. */
final class LegacyPerlin {

    private final int[] permutations = new int[512];
    private final double xCoord;
    private final double yCoord;
    private final double zCoord;

    LegacyPerlin(Random random) {
        this.xCoord = random.nextDouble() * 256.0D;
        this.yCoord = random.nextDouble() * 256.0D;
        this.zCoord = random.nextDouble() * 256.0D;
        for (int i = 0; i < 256; i++) {
            this.permutations[i] = i;
        }
        for (int i = 0; i < 256; i++) {
            int swap = random.nextInt(256 - i) + i;
            int value = this.permutations[i];
            this.permutations[i] = this.permutations[swap];
            this.permutations[swap] = value;
            this.permutations[i + 256] = this.permutations[i];
        }
    }

    void add(
            double[] noise,
            double xOffset,
            double yOffset,
            double zOffset,
            int xSize,
            int ySize,
            int zSize,
            double xScale,
            double yScale,
            double zScale,
            double amplitude) {
        int index = 0;
        double inverse = 1.0D / amplitude;
        if (ySize == 1) {
            for (int x = 0; x < xSize; x++) {
                double dx = xOffset + (double) x * xScale + this.xCoord;
                int xInt = floor(dx);
                int xMasked = xInt & 255;
                dx -= xInt;
                double fadeX = fade(dx);
                for (int z = 0; z < zSize; z++) {
                    double dz = zOffset + (double) z * zScale + this.zCoord;
                    int zInt = floor(dz);
                    int zMasked = zInt & 255;
                    dz -= zInt;
                    double fadeZ = fade(dz);
                    int a = this.permutations[this.permutations[xMasked]] + zMasked;
                    int b = this.permutations[this.permutations[xMasked + 1]] + zMasked;
                    double n0 = lerp(
                            fadeX,
                            grad2(this.permutations[a], dx, dz),
                            grad(this.permutations[b], dx - 1.0D, 0.0D, dz));
                    double n1 = lerp(
                            fadeX,
                            grad(this.permutations[a + 1], dx, 0.0D, dz - 1.0D),
                            grad(this.permutations[b + 1], dx - 1.0D, 0.0D, dz - 1.0D));
                    noise[index++] += lerp(fadeZ, n0, n1) * inverse;
                }
            }
            return;
        }

        int lastY = -1;
        double g00 = 0.0D;
        double g10 = 0.0D;
        double g01 = 0.0D;
        double g11 = 0.0D;
        for (int x = 0; x < xSize; x++) {
            double dx = xOffset + (double) x * xScale + this.xCoord;
            int xInt = floor(dx);
            int xMasked = xInt & 255;
            dx -= xInt;
            double fadeX = fade(dx);
            for (int z = 0; z < zSize; z++) {
                double dz = zOffset + (double) z * zScale + this.zCoord;
                int zInt = floor(dz);
                int zMasked = zInt & 255;
                dz -= zInt;
                double fadeZ = fade(dz);
                for (int y = 0; y < ySize; y++) {
                    double dy = yOffset + (double) y * yScale + this.yCoord;
                    int yInt = floor(dy);
                    int yMasked = yInt & 255;
                    dy -= yInt;
                    double fadeY = fade(dy);
                    if (y == 0 || yMasked != lastY) {
                        lastY = yMasked;
                        int x0 = this.permutations[xMasked] + yMasked;
                        int x1 = this.permutations[xMasked + 1] + yMasked;
                        int c00 = this.permutations[x0] + zMasked;
                        int c10 = this.permutations[x1] + zMasked;
                        int c01 = this.permutations[x0 + 1] + zMasked;
                        int c11 = this.permutations[x1 + 1] + zMasked;
                        g00 = lerp(
                                fadeX,
                                grad(this.permutations[c00], dx, dy, dz),
                                grad(this.permutations[c10], dx - 1.0D, dy, dz));
                        g10 = lerp(
                                fadeX,
                                grad(this.permutations[c01], dx, dy - 1.0D, dz),
                                grad(this.permutations[c11], dx - 1.0D, dy - 1.0D, dz));
                        g01 = lerp(
                                fadeX,
                                grad(this.permutations[c00 + 1], dx, dy, dz - 1.0D),
                                grad(this.permutations[c10 + 1], dx - 1.0D, dy, dz - 1.0D));
                        g11 = lerp(
                                fadeX,
                                grad(this.permutations[c01 + 1], dx, dy - 1.0D, dz - 1.0D),
                                grad(this.permutations[c11 + 1], dx - 1.0D, dy - 1.0D, dz - 1.0D));
                    }
                    double y0 = lerp(fadeY, g00, g10);
                    double y1 = lerp(fadeY, g01, g11);
                    noise[index++] += lerp(fadeZ, y0, y1) * inverse;
                }
            }
        }
    }

    private static int floor(double value) {
        int truncated = (int) value;
        return value < truncated ? truncated - 1 : truncated;
    }

    private static double fade(double t) {
        return t * t * t * (t * (t * 6.0D - 15.0D) + 10.0D);
    }

    private static double lerp(double t, double a, double b) {
        return a + t * (b - a);
    }

    private static double grad(int hash, double x, double y, double z) {
        int h = hash & 15;
        double u = h < 8 ? x : y;
        double v = h < 4 ? y : (h == 12 || h == 14 ? x : z);
        return ((h & 1) == 0 ? u : -u) + ((h & 2) == 0 ? v : -v);
    }

    private static double grad2(int hash, double x, double z) {
        int h = hash & 15;
        double u = (1 - ((h & 8) >> 3)) * x;
        double v = h < 4 ? 0.0D : (h == 12 || h == 14 ? x : z);
        return ((h & 1) == 0 ? u : -u) + ((h & 2) == 0 ? v : -v);
    }
}
