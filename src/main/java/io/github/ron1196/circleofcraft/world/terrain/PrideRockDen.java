package io.github.ron1196.circleofcraft.world.terrain;

import java.util.Arrays;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;

/** Cross sections through the den, measured from the foot of the east-facing cliff. */
final class PrideRockDen {
    private PrideRockDen() {}

    static void carve(BlockState[] column, int x, int z, int floor, BlockState air) {
        if (x < -32 || x > 11 || Math.abs(z) > 17) {
            return;
        }

        // A leaning cap joins the vertical cliff to the two shoulders of the opening.
        int front = brow(z);
        if (x >= -7 && x <= front && z >= -15 && z <= 13) {
            int top = floor + 22 + z / 2 - (int) (1.4 * (x + 2));
            for (int y = floor - 4; y <= top; y++) {
                if (column[y].isAir()) {
                    column[y] = face(x, y - floor, z);
                }
            }
        }

        int ceiling = clearance(x, z);
        if (ceiling > 0) {
            int step = shelf(x, z);
            Arrays.fill(column, floor + step + 1, floor + ceiling + 1, air);
            for (int h = 0; h <= step; h++) {
                column[floor + h] = h == step ? surface(x, z, step) : face(x, h, z);
            }
            dressShelf(column, floor, x, z, step, ceiling);
        }

        // Split stones frame the mouth, leaving the south trail at x = 3 clear.
        if (x > front) {
            double north = Math.max(
                    6 - Math.abs(x - 6 + 0.4 * (z + 11)) * 0.85 - Math.abs(z + 11) * 1.4,
                    4 - Math.abs(x - 9) * 0.9 - Math.abs(z + 9) * 1.65);
            double south = Math.min(10 - 2.8 * x, 7 - Math.abs(z - 11) * 1.7);
            int rock = (int) Math.max(north, x < 3 ? south : 0);
            if (rock > 0) {
                for (int h = -4; h <= rock; h++) {
                    column[floor + h] = face(x, h, z);
                }
            }
        }
    }

    private static int brow(int z) {
        return (int) (4 - 0.29 * z - 0.022 * z * z + 0.7 * Math.sin(z * 0.6));
    }

    static int clearance(int x, int z) {
        if (x > brow(z)) {
            return 0;
        }
        // Two intersecting planes meet off-center. The long diagonal descends to the north.
        double mouth = Math.min(10 + z * 0.88, 23 - z * 2.15);
        if (x < -6) {
            mouth -= (-6 - x) * 2.5;
        }
        double across = z + 1.2 + 1.3 * Math.sin(x * 0.31);
        double length = (x + 16) / 15.0;
        double bowl = 1 - length * length - across * across / 176;
        double split = PrideRock.noise(x * 0.17 + z * 0.06, z * 0.23);
        double vault = bowl <= 0 ? 0 : Math.min(12 - 0.16 * z, 15 * Math.sqrt(bowl)) + 2.3 * split;
        // Overlapping roof plates interrupt the regular curve above the north shelf.
        if (z < -3 && bowl > 0) {
            double joint = z + 0.22 * (x + 16) + 1.3 * split;
            int plate = joint < -10 ? 9 : joint < -6 ? 11 : 13;
            vault = Math.min(plate, 22 * bowl + 3);
        }
        return (int) Math.max(0, Math.max(mouth, vault));
    }

    // Two steps lead to the rear shelf. Its north end turns forward along the wall.
    static int shelf(int x, int z) {
        double edge = -20 + 2 * Math.cos(z * 0.31) - 0.32 * z;
        int rear = x <= edge - 1 ? 2 : x <= edge + 1 && z >= -1 && z < 4 ? 1 : 0;
        int side = Math.abs(z + 1) >= 8 + 1.3 * Math.cos(x * 0.51) && x < -5 ? 1 : 0;
        int height = Math.max(rear, side);
        if (x >= 0) {
            height = PrideRock.ledgeTop(x) - PrideRock.ledgeTop(0);
        } else {
            // A steep scarp faces the floor, with a gentler climb from the back.
            double rim = -5.8 - 0.21 * (x + 16) + 0.55 * Math.cos(x * 0.62);
            double inset = Math.min(rim - z, -11 - x + Math.sin(z * 0.85));
            if (inset >= -1) {
                int rise = x < -20 ? (int) (4 + Math.min(0, inset)) : inset >= 0 ? 4 : 0;
                height = Math.max(height, rise);
            }
            double shoulder =
                    Math.max(5 - Math.hypot((x + 15) * 0.58, (z + 13) * 1.12), 4 - Math.hypot((x + 22) * 0.8, z - 10));
            double scree = Math.max(
                    6 - Math.hypot((x + 27) * 1.85, (z + 8) * 0.95), 5 - Math.hypot((x + 13) * 0.88, (z - 11) * 1.5));
            height = Math.max(height, (int) Math.max(shoulder, scree));
        }
        return Math.min(height, Math.max(0, clearance(x, z) - 1));
    }

    // A few lights sit in shallow cavities at the foot of a taller shelf.
    // The remaining ones sit flush against the wall on their own level.
    private record Light(int x, int z, int elevation) {}

    private static final Light[] LIGHTS = {
        new Light(-5, 8, 0),
        new Light(-10, -8, 0),
        new Light(-16, 6, 0),
        new Light(-15, -7, 0),
        new Light(-19, -2, 0),
        new Light(-17, -10, 4),
        new Light(-22, -4, 2),
        new Light(-26, 5, 2)
    };

    private static void dressShelf(BlockState[] column, int floor, int x, int z, int step, int ceiling) {
        if (x >= 0 || ceiling < step + 2) {
            return;
        }
        for (Light light : LIGHTS) {
            int distance = Math.abs(x - light.x) + Math.abs(z - light.z);
            if (distance == 0) {
                column[floor + light.elevation] = Blocks.SHROOMLIGHT.defaultBlockState();
                column[floor + light.elevation + 1] = Blocks.BROWN_CARPET.defaultBlockState();
                return;
            }
            if (distance <= 2 && light.elevation == step && Math.abs(z) > 1) {
                column[floor + step] = Blocks.PACKED_MUD.defaultBlockState();
            }
        }

        // Each pile leans into a vertical face, with chips beside the larger stone.
        if (step != 0) {
            return;
        }
        if (z == -6 && x == -13 || z == 5 && x == -19) {
            column[floor + 1] = Blocks.TERRACOTTA.defaultBlockState();
        } else if (z == -6 && x == -12 || z == 5 && x == -18) {
            column[floor + 1] = Blocks.GRANITE_STAIRS
                    .defaultBlockState()
                    .setValue(StairBlock.FACING, z > 0 ? Direction.SOUTH : Direction.NORTH);
        } else if (z == -6 && x == -14
                || z == -5 && x == -13
                || z == -4 && (x == -18 || x == -17)
                || z == 6 && x == -17) {
            column[floor + 1] = Blocks.GRANITE_SLAB.defaultBlockState();
        }
    }

    private static BlockState surface(int x, int z, int step) {
        if (x >= 0) {
            return PrideRock.paving(x, z);
        }
        double vein = Math.sin(x * 0.39 + z * 0.21) + Math.sin(z * 0.83 - x * 0.14);
        if (step >= 2 && x < -16 && vein > -0.8) {
            return Blocks.PACKED_MUD.defaultBlockState();
        }
        return (vein > (step >= 3 ? 0.25 : 1.5) ? Blocks.PACKED_MUD : Blocks.TERRACOTTA).defaultBlockState();
    }

    private static BlockState face(int x, int h, int z) {
        double grain = PrideRock.noise(x * 0.2 - h * 0.11, z * 0.19 + h * 0.08);
        if (x < -8 && h >= 0 && h <= 4) {
            double seam = PrideRock.noise(x * 0.28 - z * 0.09, h * 0.55 + x * 0.13);
            return (seam < -0.57 ? Blocks.GRANITE : seam > 0.39 ? Blocks.PACKED_MUD : Blocks.TERRACOTTA)
                    .defaultBlockState();
        }
        if (x >= 0 && h > 8 + 4 * grain) {
            return (grain < -0.3 ? Blocks.LIGHT_GRAY_TERRACOTTA : Blocks.PACKED_MUD).defaultBlockState();
        }
        return (grain < -0.3 ? Blocks.LIGHT_GRAY_TERRACOTTA : grain > 0.25 ? Blocks.PACKED_MUD : Blocks.TERRACOTTA)
                .defaultBlockState();
    }
}
