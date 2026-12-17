package io.github.ron1196.circleofcraft.world.terrain;

import java.util.Arrays;
import java.util.Random;

/** Stacked value noise. The two-dimensional overload fixes Y at 10, matching the classic sampler. */
final class LegacyOctaves {

    private final LegacyPerlin[] octaves;

    LegacyOctaves(Random random, int count) {
        this.octaves = new LegacyPerlin[count];
        for (int i = 0; i < count; i++) {
            this.octaves[i] = new LegacyPerlin(random);
        }
    }

    double[] sample2d(double[] out, int x, int z, int sizeX, int sizeZ, double scaleX, double scaleZ) {
        return sample3d(out, x, 10, z, sizeX, 1, sizeZ, scaleX, 1.0D, scaleZ);
    }

    double[] sample3d(
            double[] out,
            int x,
            int y,
            int z,
            int sizeX,
            int sizeY,
            int sizeZ,
            double scaleX,
            double scaleY,
            double scaleZ) {
        int length = sizeX * sizeY * sizeZ;
        if (out == null || out.length < length) {
            out = new double[length];
        } else {
            Arrays.fill(out, 0, length, 0.0D);
        }
        double amplitude = 1.0D;
        for (LegacyPerlin octave : this.octaves) {
            double ox = x * amplitude * scaleX;
            double oy = y * amplitude * scaleY;
            double oz = z * amplitude * scaleZ;
            long wrapX = (long) Math.floor(ox);
            long wrapZ = (long) Math.floor(oz);
            ox -= wrapX;
            oz -= wrapZ;
            wrapX %= 16777216L;
            wrapZ %= 16777216L;
            ox += wrapX;
            oz += wrapZ;
            octave.add(
                    out,
                    ox,
                    oy,
                    oz,
                    sizeX,
                    sizeY,
                    sizeZ,
                    scaleX * amplitude,
                    scaleY * amplitude,
                    scaleZ * amplitude,
                    amplitude);
            amplitude /= 2.0D;
        }
        return out;
    }
}
