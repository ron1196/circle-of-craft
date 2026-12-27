package io.github.ron1196.circleofcraft.world.terrain;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;

/** A single kopje east of the origin. All profiles use block coordinates relative to the den. */
final class PrideRock {
    static final int CENTER_X = 384;
    private static final int RADIUS = 124;
    // Stretch only the west half of the biome to contain the foothills.
    private static final double WEST_SCALE = 0.56;
    private static final int BASE = 68;
    static final int HEIGHT = BASE + 90;
    static final int TIP = 52;
    private static final int FLOOR = 86;

    private PrideRock() {}

    // Fixed sample grid so neighboring chunks agree, including across negative coordinates.
    private static final double[] WEATHERING =
            new Random(384).doubles(4096, -1, 1).toArray();

    static double noise(double x, double z) {
        int u = (int) Math.floor(x);
        int v = (int) Math.floor(z);
        double dx = x - u;
        double dz = z - v;
        int a = (u & 63) * 64;
        int b = ((u + 1) & 63) * 64;
        int c = v & 63;
        int d = (v + 1) & 63;
        return (1 - dz) * ((1 - dx) * WEATHERING[a + c] + dx * WEATHERING[b + c])
                + dz * ((1 - dx) * WEATHERING[a + d] + dx * WEATHERING[b + d]);
    }

    static int plainHeight(int x, int z, int original, double blend) {
        // Very shallow swells leave long stretches of uninterrupted grass.
        double swell = 0.75 * noise(x / 47.0 + 5, z / 38.0) + 0.24 * noise(x / 19.0, z / 15.0);
        return (int) Math.round(original + blend * (BASE + swell - original));
    }

    static void overlay(int[] ids, int quartX, int quartZ, int width, int height) {
        int startX = quartX * 4 - CENTER_X;
        int startZ = quartZ * 4;
        if (startX > RADIUS
                || startZ > RADIUS
                || startX + width * 4 < -RADIUS / WEST_SCALE
                || startZ + height * 4 < -RADIUS) {
            return;
        }
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                int x = startX + col * 4;
                int z = startZ + row * 4;
                if (distance(x, z) < RADIUS) {
                    ids[row * width + col] = TerrainBiomes.PRIDE_ROCK;
                }
            }
        }
    }

    private static double distance(int x, int z) {
        return Math.hypot(x < 0 ? x * WEST_SCALE : x, z);
    }

    static void paint(
            BlockState[] blocks,
            int worldX,
            int z,
            BlockState stone,
            BlockState grass,
            BlockState dirt,
            BlockState air) {
        int x = worldX - CENTER_X;
        double radius = distance(x, z);
        if (radius >= 112) {
            return;
        }

        // Ease the existing ground into a dry apron, keeping the outer rim untouched.
        int top = blocks.length - 1;
        while (top > 0 && (blocks[top].isAir() || !blocks[top].getFluidState().isEmpty())) {
            top--;
        }
        double blend = Math.min(1, (112 - radius) / 36);
        int ground = plainHeight(x, z, top, blend);
        Arrays.fill(blocks, ground + 1, blocks.length, air);
        Arrays.fill(blocks, Math.min(top, ground - 3), ground - 2, stone);
        Arrays.fill(blocks, ground - 2, ground, dirt);
        blocks[ground] = grass;

        double fracture = 1.35 * noise(x * 0.26, z * 0.33) + 0.5 * noise(x * 0.62, z * 0.85);
        int rise = backSlope(x, z, fracture);
        int roof = BASE + rise;
        boolean grassy = x < -22 + 4 * Math.sin(z * 0.27) && rise + 2 * fracture < 39;
        int boulder = boulderTop(x, z);
        if (boulder > roof) {
            roof = boulder;
            grassy = false;
        }
        // The south path climbs from the west and turns north onto the den terrace.
        if (x >= -44 && x <= 5 && z >= 21 && z <= 24) {
            boulder = 0;
            roof = Math.min(FLOOR, BASE + (x + 44) / 2);
            grassy = false;
        }
        if (x >= -1 && x <= 5 && z >= 0 && z <= 23) {
            boulder = 0;
            roof = FLOOR;
            grassy = false;
        }
        if (roof > ground) {
            blocks[ground] = stone;
        }
        for (int y = ground + 1; y <= roof; y++) {
            blocks[y] = y > BASE + rise && y <= boulder ? boulderRock(x, y, z) : cliff(x, y, z);
        }
        if (boulder > BASE + rise && boulder > ground) {
            // Broken half-height lips catch light along the plates' downhill edges.
            int east = boulderTop(x + 1, z);
            int west = boulderTop(x - 1, z);
            if (Math.max(east, west) > roof && fracture > 0.25) {
                blocks[roof + 1] = fracture < 0.8
                        ? Blocks.GRANITE_SLAB.defaultBlockState()
                        : Blocks.GRANITE_STAIRS
                                .defaultBlockState()
                                .setValue(StairBlock.FACING, east > west ? Direction.EAST : Direction.WEST);
            }
        } else if (grassy && roof > ground) {
            blocks[roof] = grass;
            // Moss breaks up the exposed dirt risers. Rooted soil marks tree sites for the placed feature.
            double cover = noise(x * 0.13, z * 0.19);
            blocks[roof - 1] = cover > -0.65 ? Blocks.MOSS_BLOCK.defaultBlockState() : dirt;
            blocks[roof - 2] = Blocks.ROOTED_DIRT.defaultBlockState();
            if (cover + 0.18 * fracture < -0.48) {
                blocks[roof] = boulderRock(x, roof, z);
                blocks[roof - 1] = Blocks.TERRACOTTA.defaultBlockState();
                if (cover < -0.74) {
                    blocks[roof + 1] = Blocks.GRANITE_SLAB.defaultBlockState();
                }
            } else {
                groundCover(blocks, x, roof, z);
            }
        } else if (roof <= ground && radius < 100 && (x < -45 || x > 54 || Math.abs(z) > 24)) {
            groundCover(blocks, x, ground, z);
        }

        // A slightly forward-leaning slab with a rounded crown and steep, fluted sides.
        if (x >= -38 && x <= 10 && Math.abs(z) <= 26) {
            for (int y = ground + 1; y < HEIGHT; y++) {
                if (summit(x, y - BASE, z)) {
                    blocks[y] = cliff(x, y, z);
                }
            }
        }

        // Leave daylight between the angled support and the den.
        if (x >= 21 && x <= 56 && Math.abs(z) <= 13) {
            for (int y = ground + 1; y <= FLOOR + 5; y++) {
                if (pier(x, y - BASE, z)) {
                    blocks[y] = cliff(x, y, z);
                }
            }
        }
        if (x >= 0 && x <= TIP) {
            paintLedge(blocks, x, z, fracture);
        }
        PrideRockDen.carve(blocks, x, z, FLOOR, air);
    }

    private static void paintLedge(BlockState[] blocks, int x, int z, double fracture) {
        double edge = 12 - x * 0.15 + 0.65 * fracture - Math.max(0, x - 50) - Math.abs(z);
        if (edge < 0) {
            return;
        }
        int lip = ledgeTop(x, z);
        // The outer lip is thin. The sloping underside deepens toward the spine.
        int depth = Math.max(2, (int) Math.round(Math.min(ledgeDepth(x), 2.8 + 1.25 * edge) + fracture));
        // Keep the darker undercut beneath the lookout.
        double seam = noise(x * 0.15, z * 0.25);
        for (int layer = 0; layer < depth; layer++) {
            if (layer == 0) {
                blocks[lip] = paving(x, z);
            } else if (layer < depth * 0.62 + seam) {
                blocks[lip - layer] = (seam < -0.36 ? Blocks.TERRACOTTA : Blocks.PACKED_MUD).defaultBlockState();
            } else {
                blocks[lip - layer] = Blocks.LIGHT_GRAY_TERRACOTTA.defaultBlockState();
            }
        }
        if (x >= 6 && x < 24 && Math.abs(z) >= 5 && blocks[lip + 1].isAir()) {
            // Scattered chips and scrub along the flanks leave the lookout clear.
            double rubble = noise(x * 0.45, z * 0.52);
            if (rubble > 0.51) {
                blocks[lip + 1] = Blocks.GRANITE_SLAB.defaultBlockState();
            } else if (rubble < -0.54) {
                blocks[lip] = Blocks.COARSE_DIRT.defaultBlockState();
                blocks[lip + 1] = Blocks.DEAD_BUSH.defaultBlockState();
            }
        }
    }

    private static void groundCover(BlockState[] blocks, int x, int y, int z) {
        double patch = noise(x * 0.18 + 23, z * 0.25);
        double speck = noise(x, z);
        if (patch > 0.62) {
            blocks[y] = (speck > 0 ? Blocks.COARSE_DIRT : Blocks.DIRT).defaultBlockState();
            if (patch > 0.78 && speck > 0.27) {
                blocks[y + 1] = Blocks.GRANITE_SLAB.defaultBlockState();
            }
        } else if (patch < -0.18 && speck > 0.26) {
            blocks[y + 1] = Blocks.SHORT_GRASS.defaultBlockState();
        }
    }

    static BlockState paving(int x, int z) {
        double wear = noise(x * 0.12, z * 0.17);
        double exposure = x - 0.55 * Math.abs(z) + 7 * wear;
        if (exposure > 25) {
            // Use the spire's stone and let skylight brighten the exposed tip.
            return cliff(x, ledgeTop(x, z), z);
        }
        // The landing shares the den's clay, with patches of lighter weathered stone.
        return (wear > 0.42 - x * 0.035 ? Blocks.PACKED_MUD : Blocks.TERRACOTTA).defaultBlockState();
    }

    // Broad, overlapping ridges progressively flatten towards the savannah.
    static int backSlope(int x, int z, double fracture) {
        double flank = Math.abs(z + 2) + 0.32 * Math.abs(z);
        // A long grassy spine fans out below the cliff, curving away from the south trail.
        double across = z + 7 + 4 * Math.sin(x * 0.063);
        double valley = Math.max(0, 1 - Math.abs(x + 44) / 40.0);
        double falloff = 0.009 + (across > 0 ? 0.031 * valley : 0);
        double shoulder = Math.max(0, x + 42 + 0.23 * Math.abs(across));
        double back = (x + 170) * 0.25 - 0.036 * shoulder * shoulder - falloff * across * across;
        back += 1.3 * Math.sin(x * 0.10 + z * 0.07) + 0.9 * Math.cos(z * 0.24 - x * 0.06);
        // Shallow shelves break up the grade and give trees room to branch on the flanks.
        back += 2.8 * noise(x * 0.085, z * 0.09) + 1.45 * noise(x * 0.19, z * 0.23);
        double ridge = Math.min((x + 60) * 1.24, (2 - x) * 3.6) - 0.054 * flank * flank;
        double foot = 24 - Math.hypot((x + 5) * 1.05, z * 0.79);
        // Slabs along the foot of the south path break up the trail's retaining face.
        double south = Math.max(
                21 - Math.hypot((x + 12) * 0.8, (z - 24) * 1.3), 17 - Math.hypot((x - 1) * 1.1, (z - 19) * 0.82));
        double outcrop = 11 - Math.hypot((x + 3) * 0.65, (z - 30) * 1.25);
        foot = Math.max(foot, Math.max(south, outcrop));
        double scree =
                Math.max(16 - Math.hypot((x + 9) * 0.72, (z + 24) * 1.4), 10 - Math.hypot((x - 39) * 0.64, z * 0.8));
        double rock = Math.max(ridge, Math.max(foot, scree)) + fracture;
        return (int) Math.max(back + 0.65 * fracture, rock);
    }

    // Half-buried slabs, grouped around the cliff and the two sides of the pier.
    // Intersect an inclined bed with four sheared sides and two broken corners.
    private record Boulder(int x, int z, int length, int width, int height, double tilt) {
        int top(int dx, int dz) {
            double u = (dx + tilt * dz) / length;
            double v = (double) dz / width;
            double outward = z < 0 ? -v : v;
            double end = 1 - Math.abs(u) + 0.12 * v;
            double side = 1 - Math.abs(v) + 0.1 * u;
            double corner = 1.32 - Math.abs(u - 0.72 * v);
            double fracture = 0.05 * noise((x + dx) * 0.31, (z + dz) * 0.43);
            double rim = Math.min(Math.min(end, side), corner) + fracture;
            double bed = 0.88 + 0.76 * tilt * u - 0.11 * outward + fracture * 0.32;
            double top = height * bed;
            if (height >= 19) {
                // Large sheets split into broad benches rather than single-block steps.
                top = height + 4 * Math.floor((top - height + 2) / 4);
            }
            int rise = (int) Math.round(Math.min(height * 6.5 * rim, top));
            return rise > 0 ? BASE + rise : 0;
        }
    }

    private static final Boulder[] BOULDERS = {
        new Boulder(-73, -39, 11, 4, 13, 0.38),
        new Boulder(-95, 17, 9, 4, 11, -0.31),
        new Boulder(-125, -30, 7, 4, 9, 0.29),
        new Boulder(-51, -51, 12, 5, 8, 0.37),
        // Overlapping outcrops pin the grass to the north shoulder.
        new Boulder(-38, -36, 10, 6, 24, -0.29),
        new Boulder(-47, -43, 9, 5, 19, 0.21),
        new Boulder(-33, -39, 6, 4, 6, 0.32),
        new Boulder(-14, -25, 14, 8, 22, -0.36),
        new Boulder(-10, -34, 11, 5, 13, 0.25),
        new Boulder(-19, -38, 7, 4, 8, -0.37),
        new Boulder(5, -22, 13, 9, 12, -0.22),
        new Boulder(-24, -40, 9, 6, 10, 0.28),
        new Boulder(-4, -39, 7, 5, 6, 0.24),
        new Boulder(13, -30, 5, 4, 4, -0.25),
        new Boulder(-10, -46, 4, 3, 3, -0.32),
        new Boulder(-1, -45, 3, 2, 2, 0.21),
        new Boulder(8, -35, 3, 2, 2, -0.19),
        new Boulder(34, -10, 6, 6, 6, 0.36),
        new Boulder(47, -11, 10, 5, 10, -0.44),
        new Boulder(57, -5, 7, 5, 5, -0.28),
        new Boulder(62, -12, 4, 3, 3, 0.24),
        new Boulder(44, 12, 10, 6, 9, -0.39),
        new Boulder(53, 15, 7, 4, 4, -0.28),
        new Boulder(35, 13, 5, 4, 5, 0.34),
        new Boulder(6, 20, 9, 7, 12, -0.38),
        new Boulder(-4, 30, 14, 8, 15, -0.26),
        new Boulder(-20, 32, 10, 6, 9, 0.32),
        new Boulder(9, 33, 6, 4, 5, -0.32),
        new Boulder(-10, 39, 5, 4, 4, 0.25)
    };

    static int boulderTop(int x, int z) {
        int top = 0;
        for (Boulder b : BOULDERS) {
            if (Math.abs(z - b.z) <= b.width) {
                top = Math.max(top, b.top(x - b.x, z - b.z));
            }
        }
        return top;
    }

    private static BlockState boulderRock(int x, int y, int z) {
        double seam = 2.3 * Math.sin(x * 0.28 + z * 0.19) + 1.7 * Math.cos(z * 0.42 - x * 0.13);
        if (y < BASE + 1 + seam * 0.44) {
            return Blocks.BROWN_TERRACOTTA.defaultBlockState();
        }
        double grain = noise(x * 0.2 - y * 0.09, z * 0.22 + y * 0.08);
        return (grain > 0.36 ? Blocks.TERRACOTTA : grain < -0.32 ? Blocks.LIGHT_GRAY_TERRACOTTA : Blocks.PACKED_MUD)
                .defaultBlockState();
    }

    static boolean summit(int x, int h, int z) {
        double side = Math.abs(z + 1.5);
        double front = -1 + h * 0.096 - side * 0.29 + 0.8 * Math.sin(z * 1.35 + h * 0.025);
        double rear = -38 + Math.max(0, h - 30) * 0.56 + 0.42 * side;
        // Keep the overhanging nose continuous across each layer, even at the edge of a flute.
        double width = 20 - h * 0.14 + 0.75 * Math.cos(Math.min(0, x) * 0.58 - h * 0.055);
        width += ribs(x, h);
        double cap = 88 - 0.075 * x * x - 0.056 * side * side;
        return x <= front && x >= rear && side <= width && h <= cap;
    }

    // Three flanges sweep from the crown into the western shoulder. Fade them
    // before the nose so a narrow edge can never detach from the overhang.
    private static double ribs(int x, int h) {
        if (x >= 0 || h < 12 || h > 79) {
            return 0;
        }
        double run = x - 0.48 * h + 1.6 * Math.sin(h * 0.087);
        double band = Math.min(Math.abs(run + 26), Math.min(Math.abs(run + 36), Math.abs(run + 47)));
        double taper = Math.min(1, Math.min(-x / 6.0, Math.min(h - 12, 79 - h) / 10.0));
        return Math.max(0, 4.7 - 1.22 * band) * taper;
    }

    static boolean pier(int x, int h, int z) {
        double axis = 44 - 0.78 * h + 0.17 * z;
        double width = 11.5 - h * 0.29 + noise(x * 0.23, z * 0.26);
        // Fractures on the exposed back of the support form three wide landings.
        // Keep the narrow arch-facing edge on the original continuous incline.
        double level = h + 0.22 * z;
        double back = level < 8
                ? 55 - 0.18 * h
                : level < 15 ? 47.6 - 0.20 * (h - 8) : level < 21 ? 40 - 0.35 * (h - 15) : 33 - 0.65 * (h - 21);
        double side = Math.abs(z);
        return x >= axis - width + 0.45 * side
                && x <= back + 0.17 * z - 0.55 * side
                && side + 0.22 * (x - axis) <= width
                && side <= 12 - 0.19 * h;
    }

    static int ledgeTop(int x) {
        return ledgeTop(x, 0);
    }

    static int ledgeTop(int x, int z) {
        // A single broad landing joins the den to the angled ascent.
        if (x < 4) return FLOOR;
        if (x < 10) return FLOOR + 1;
        if (x <= 13) return FLOOR + (x < 12 || x == 12 && z < 0 ? 2 : 3);
        // Oblique breaks in the sloping surface, with level landings at both ends.
        double skew = Math.min(1, (TIP - x) / 6.0);
        double run = x + Math.max(0, skew) * (0.52 * z + 1.8 * noise(x * 0.085, z * 0.15));
        return FLOOR + Math.min((int) (run / 4), 12);
    }

    static int ledgeDepth(int x) {
        return 14 - (int) Math.round(0.22 * x) - Math.max(0, x - 51);
    }

    private static BlockState cliff(int x, int y, int z) {
        int h = y - BASE;
        double grain = noise(x * 0.16 - h * 0.07, z * 0.18 + h * 0.026);
        // Bring out the projecting ribs, keeping the shaded rock inside the
        // den in the same clay tones as the floor.
        if (h < 35 && x >= -32 && x <= 5 && Math.abs(z) <= 15) {
            return (grain < -0.45 ? Blocks.PACKED_MUD : Blocks.TERRACOTTA).defaultBlockState();
        }
        if (ribs(x, h) > 2.3 || grain > 0.62) {
            return Blocks.DRIPSTONE_BLOCK.defaultBlockState();
        }
        return (grain < -0.32 || x > 20 && h < 9 ? Blocks.LIGHT_GRAY_TERRACOTTA : Blocks.PACKED_MUD)
                .defaultBlockState();
    }
}
