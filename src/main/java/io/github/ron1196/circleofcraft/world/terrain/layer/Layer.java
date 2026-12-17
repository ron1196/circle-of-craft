package io.github.ron1196.circleofcraft.world.terrain.layer;

<<<<<<< HEAD
/** Integer biome layer with the classic world-seed / chunk-seed generator. */
=======
/** Integer biome layer with world-seed and chunk-seed sampling. */
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
public abstract class Layer {

    private static final long MULTIPLIER = 6364136223846793005L;
    private static final long ADDEND = 1442695040888963407L;

    protected Layer parent;
    private final long baseSeed;
    private long worldGenSeed;
    private long chunkSeed;

    protected Layer(long seed) {
        long mixed = seed;
        mixed = mix(mixed, seed);
        mixed = mix(mixed, seed);
        mixed = mix(mixed, seed);
        this.baseSeed = mixed;
    }

    public void initWorldGenSeed(long seed) {
        this.worldGenSeed = seed;
        if (this.parent != null) {
            this.parent.initWorldGenSeed(seed);
        }
        this.worldGenSeed = mix(this.worldGenSeed, this.baseSeed);
        this.worldGenSeed = mix(this.worldGenSeed, this.baseSeed);
        this.worldGenSeed = mix(this.worldGenSeed, this.baseSeed);
    }

    public final int[] sample(int x, int z, int width, int height) {
        synchronized (this) {
            return getInts(x, z, width, height);
        }
    }

    public abstract int[] getInts(int x, int z, int width, int height);

    protected void initChunkSeed(long x, long z) {
        this.chunkSeed = this.worldGenSeed;
        this.chunkSeed = mix(this.chunkSeed, x);
        this.chunkSeed = mix(this.chunkSeed, z);
        this.chunkSeed = mix(this.chunkSeed, x);
        this.chunkSeed = mix(this.chunkSeed, z);
    }

    protected int nextInt(int bound) {
        int value = (int) ((this.chunkSeed >> 24) % bound);
        if (value < 0) {
            value += bound;
        }
        this.chunkSeed = mix(this.chunkSeed, this.worldGenSeed);
        return value;
    }

    protected int choose(int a, int b) {
        return nextInt(2) == 0 ? a : b;
    }

    protected int choose(int a, int b, int c, int d) {
        return switch (nextInt(4)) {
            case 0 -> a;
            case 1 -> b;
            case 2 -> c;
            default -> d;
        };
    }

    protected int modeOrRandom(int a, int b, int c, int d) {
        if (b == c && c == d) return b;
        if (a == b && a == c) return a;
        if (a == b && a == d) return a;
        if (a == c && a == d) return a;
        if (a == b && c != d) return a;
        if (a == c && b != d) return a;
        if (a == d && b != c) return a;
        if (b == c && a != d) return b;
        if (b == d && a != c) return b;
        if (c == d && a != b) return c;
        return choose(a, b, c, d);
    }

    private static long mix(long value, long salt) {
        value *= value * MULTIPLIER + ADDEND;
        return value + salt;
    }
}
