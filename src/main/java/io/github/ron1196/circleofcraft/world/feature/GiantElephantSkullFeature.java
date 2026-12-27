package io.github.ron1196.circleofcraft.world.feature;

import com.mojang.serialization.Codec;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import org.jetbrains.annotations.NotNull;

/** A hollow elephant skull the size of a house, entered between its tusks and used as a hyena den. */
public class GiantElephantSkullFeature extends Feature<NoneFeatureConfiguration> {

    private static final int BACK = -11;
    private static final int FRONT = 11;
    private static final int HALF_WIDTH = 9;
    private static final int HEIGHT = 19;
    private static final double SHELL_THICKNESS = 1.6D;
    private static final int TUSK_STEPS = 80;
    private static final int APPROACH_RADIUS = 24;

    private static final BlockState SOCKET = Blocks.BLACK_CONCRETE.defaultBlockState();

    public GiantElephantSkullFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    /** Skull-local coordinates: forward out of the face, side across it, up from the ground block. */
    private record Frame(WorldGenLevel level, BlockPos ground, Direction forward) {
        BlockPos at(int along, int side, int up) {
            return ground.relative(forward, along)
                    .relative(forward.getClockWise(), side)
                    .above(up);
        }

        void place(int along, int side, int up, BlockState state) {
            GraveyardShapes.place(level, at(along, side, up), state);
        }
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<NoneFeatureConfiguration> context) {
        BlockPos ground = context.origin();
        // Runs once per overlapping chunk, so the layout has to come from the position and not from
        // the per-chunk random.
        Direction forward = Direction.Plane.HORIZONTAL.getRandomDirection(RandomSource.create(ground.asLong()));
        Frame frame = new Frame(context.level(), ground, forward);

        buildGround(frame);
        buildShell(frame);
        carveSockets(frame);
        carveDoorway(frame);
        buildTusks(frame);
        furnish(frame, context.random());
        return true;
    }

    private static void buildGround(Frame frame) {
        int radius = FRONT + 1;
        for (int along = -radius; along <= radius; along++) {
            for (int side = -radius; side <= radius; side++) {
                if (Math.hypot(along, side) <= radius) {
                    BlockState surface = isSkull(along, side, 1, 0) ? GraveyardShapes.FLOOR : GraveyardShapes.GRAVEL;
                    GraveyardShapes.fillColumn(
                            frame.level(),
                            frame.at(along, side, 0),
                            frame.ground().getY() + HEIGHT,
                            surface);
                }
            }
        }
        GraveyardShapes.blendIntoTerrain(frame.level(), frame.ground(), radius, APPROACH_RADIUS);
    }

    /** The solid skull, shrunk by {@code inset} on every side: a twin-domed cranium, cheeks and a sloping face. */
    private static boolean isSkull(int along, int side, int up, double inset) {
        double width = Math.abs(side);
        double dome = Mth.square((along + 1) / (9 - inset))
                + Mth.square((width - 3) / (6.5D - inset))
                + Mth.square((up - 10) / (8.5D - inset));
        double cheeks = Mth.square(along / (9 - inset))
                + Mth.square(side / (8.5D - inset))
                + Mth.square((up - 5) / (7 - inset));
        boolean face = along >= 0
                && along <= FRONT - inset
                && width <= 7 - inset - 0.12D * Math.max(0, up - 4)
                && up <= 17 - along - inset;
        return dome <= 1 || cheeks <= 1 || face;
    }

    private static void buildShell(Frame frame) {
        for (int along = BACK; along <= FRONT; along++) {
            for (int side = -HALF_WIDTH; side <= HALF_WIDTH; side++) {
                for (int up = 1; up <= HEIGHT; up++) {
                    if (isSkull(along, side, up, 0) && !isSkull(along, side, up, SHELL_THICKNESS)) {
                        frame.place(along, side, up, GraveyardShapes.BONE);
                    }
                }
            }
        }
    }

    private static void carveSockets(Frame frame) {
        for (int up = 8; up <= 11; up++) {
            boolean edgeRow = up == 8 || up == 11;
            for (int side = -1; side <= 1; side++) {
                carveFromFront(frame, side, up);
            }
            for (int side = edgeRow ? 5 : 4; side <= (edgeRow ? 6 : 7); side++) {
                carveFromFront(frame, side, up);
                carveFromFront(frame, -side, up);
            }
            for (int along = edgeRow ? 3 : 2; along <= (edgeRow ? 4 : 5); along++) {
                int edge = HALF_WIDTH;
                while (!isSkull(along, edge, up, 0)) {
                    edge--;
                }
                for (int cheek = -1; cheek <= 1; cheek += 2) {
                    frame.place(along, cheek * edge, up, GraveyardShapes.AIR);
                    frame.place(along, cheek * (edge - 1), up, SOCKET);
                }
            }
        }
    }

    private static void carveFromFront(Frame frame, int side, int up) {
        int face = FRONT;
        while (!isSkull(face, side, up, 0)) {
            face--;
        }
        frame.place(face, side, up, GraveyardShapes.AIR);
        frame.place(face - 1, side, up, GraveyardShapes.AIR);
        frame.place(face - 2, side, up, SOCKET);
    }

    private static void carveDoorway(Frame frame) {
        for (int along = 5; along <= FRONT; along++) {
            for (int side = -2; side <= 2; side++) {
                for (int up = 1; up <= (Math.abs(side) == 2 ? 4 : 5); up++) {
                    frame.place(along, side, up, GraveyardShapes.AIR);
                }
            }
        }
    }

    private static void buildTusks(Frame frame) {
        Direction forward = frame.forward();
        Direction right = forward.getClockWise();
        for (int step = 0; step <= TUSK_STEPS; step++) {
            double progress = step / (double) TUSK_STEPS;
            double along = 9 + 15 * Math.sin(progress * Math.PI / 2);
            double up = 4 + 9 * Math.pow(progress, 2.2D);
            double side = 5.5D + 2.5D * Math.sin(progress * Math.PI);
            for (int cheek = -1; cheek <= 1; cheek += 2) {
                GraveyardShapes.placeBall(
                        frame.level(),
                        frame.ground(),
                        along * forward.getStepX() + cheek * side * right.getStepX(),
                        up,
                        along * forward.getStepZ() + cheek * side * right.getStepZ(),
                        Mth.lerp(progress, 2.5D, 0.75D),
                        GraveyardShapes.IVORY);
            }
        }
    }

    private static void spawnResident(Frame frame, int side) {
        BlockPos pos = frame.at(0, side, 1);
        FeatureHelper.spawnEntity(
                frame.level(), EntityTypes.HYENA.get(), pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D);
    }

    private static void furnish(Frame frame, RandomSource random) {
        WorldGenLevel level = frame.level();
        FeatureHelper.placeLootChest(
                level, frame.at(-4, 3, 1), frame.forward(), GiantRibcageFeature.LOOT_TABLE, random);
        FeatureHelper.placeLootChest(
                level, frame.at(-4, -3, 1), frame.forward(), ElephantSkeletonFeature.LOOT_TABLE, random);
        spawnResident(frame, 2);
        spawnResident(frame, -2);
        frame.place(-1, 4, 1, Blocks.SOUL_LANTERN.defaultBlockState());
        frame.place(-1, -4, 1, Blocks.SOUL_LANTERN.defaultBlockState());
    }
}
