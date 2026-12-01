package io.github.ron1196.circleofcraft.world.terrain;

/** Level seed captured when a server world loads, shared by every dimension in that world. */
public final class WorldSeed {

    private static volatile long seed;

    private WorldSeed() {}

    public static long get() {
        return seed;
    }

    public static void set(long value) {
        seed = value;
    }
}
