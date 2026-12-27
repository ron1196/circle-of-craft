package io.github.ron1196.circleofcraft.world.feature;

import com.mojang.serialization.Codec;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.registry.ModBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.NotNull;

/** A half-buried elephant skeleton lying along a random horizontal direction. */
public class ElephantSkeletonFeature extends Feature<NoneFeatureConfiguration> {

    public static final ResourceKey<LootTable> LOOT_TABLE =
            ResourceKey.create(Registries.LOOT_TABLE, CircleOfCraftMod.id("chests/elephant_skeleton"));

    private static final int TAIL_LENGTH = 10;
    private static final int SKULL_LENGTH = 14;
    private static final int MAX_SLOPE = 3;
    private static final int RIB_HALF_WIDTH = 4;
    private static final int RIB_STEPS = 32;
    private static final double RIB_SWEEP = 2.4D;
    private static final double BROKEN_RIB_START = 0.45D;
    private static final int TUSK_STEPS = 24;
    private static final float CHEST_CHANCE = 0.4F;

    public ElephantSkeletonFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    /** Skeleton-local coordinates: forward towards the skull, side across the ribs, up from the ground. */
    private record Frame(WorldGenLevel level, BlockPos base, Direction forward) {
        BlockPos at(double along, double side, double up) {
            return base.relative(forward, (int) Math.round(along))
                    .relative(forward.getClockWise(), (int) Math.round(side))
                    .above((int) Math.round(up));
        }

        void bone(BlockPos pos, Direction.Axis axis) {
            level.setBlock(pos, Blocks.BONE_BLOCK.defaultBlockState().setValue(RotatedPillarBlock.AXIS, axis), 2);
        }
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        Direction forward = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        if (!isOpenGraveyard(level, origin, forward)) {
            return false;
        }

        Frame frame = new Frame(level, origin.below(1 + random.nextInt(2)), forward);
        int spineHeight = 6 + random.nextInt(2);
        buildSpine(frame, spineHeight);
        for (int along = -5; along <= 3; along += 2) {
            buildRib(frame, along, 1, spineHeight, random.nextInt(4) == 0);
            buildRib(frame, along, -1, spineHeight, random.nextInt(4) == 0);
        }
        buildSkull(frame);

        if (random.nextFloat() < CHEST_CHANCE) {
            FeatureHelper.placeLootChest(level, origin, forward, LOOT_TABLE, random);
        }
        return true;
    }

    private static boolean isOpenGraveyard(WorldGenLevel level, BlockPos origin, Direction forward) {
        for (int along = -TAIL_LENGTH; along <= SKULL_LENGTH; along += 2) {
            for (int side = -RIB_HALF_WIDTH; side <= RIB_HALF_WIDTH; side += RIB_HALF_WIDTH) {
                BlockPos spot = origin.relative(forward, along).relative(forward.getClockWise(), side);
                int height = level.getHeight(Heightmap.Types.OCEAN_FLOOR, spot.getX(), spot.getZ());
                if (Math.abs(height - origin.getY()) > MAX_SLOPE
                        || !level.getBlockState(spot.atY(height - 1)).is(ModBlockTags.GRAVEYARD_GROUND)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static void buildSpine(Frame frame, int spineHeight) {
        Direction.Axis axis = frame.forward().getAxis();
        for (int along = -6; along <= 5; along++) {
            frame.bone(frame.at(along, 0, spineHeight), axis);
            if (along % 2 != 0) {
                frame.bone(frame.at(along, 0, spineHeight + 1), Direction.Axis.Y);
            }
        }
        for (int step = 1; step <= spineHeight / 2; step++) {
            frame.bone(frame.at(-6 - step, 0, spineHeight - 2 * step), Direction.Axis.Y);
            frame.bone(frame.at(-6 - step, 0, spineHeight - 2 * step + 1), Direction.Axis.Y);
        }
        frame.bone(frame.at(6, 0, spineHeight - 1), axis);
        frame.bone(frame.at(7, 0, spineHeight - 2), axis);
    }

    private static void buildRib(Frame frame, int along, int side, int spineHeight, boolean broken) {
        double middle = spineHeight * 0.45D;
        BlockPos last = null;
        for (int step = 0; step <= RIB_STEPS; step++) {
            double progress = step / (double) RIB_STEPS;
            if (broken && progress < BROKEN_RIB_START) {
                continue;
            }
            double angle = progress * RIB_SWEEP;
            last = frame.at(
                    along, side * RIB_HALF_WIDTH * Math.sin(angle), middle + (spineHeight - middle) * Math.cos(angle));
            frame.bone(last, angle < 0.6D ? frame.forward().getClockWise().getAxis() : Direction.Axis.Y);
        }
        for (int drop = 0; drop < MAX_SLOPE && last != null; drop++) {
            last = last.below();
            if (!frame.level().getBlockState(last).canBeReplaced()) {
                break;
            }
            frame.bone(last, Direction.Axis.Y);
        }
    }

    private static void buildSkull(Frame frame) {
        for (int along = 7; along <= 13; along++) {
            for (int side = -3; side <= 3; side++) {
                for (int up = 0; up <= 5; up++) {
                    double a = (along - 10) / 3.2D;
                    double s = side / 2.6D;
                    double u = (up - 2.5D) / 2.9D;
                    boolean eye = along == 11 && up == 3 && Math.abs(side) >= 2;
                    boolean trunkOpening = along >= 12 && side == 0 && (up == 3 || up == 4);
                    if (a * a + s * s + u * u > 1 || eye || trunkOpening) {
                        continue;
                    }
                    frame.bone(frame.at(along, side, up), Direction.Axis.Y);
                }
            }
        }
        for (int step = 0; step <= TUSK_STEPS; step++) {
            double progress = step / (double) TUSK_STEPS;
            double along = 12 + 3 * Math.sin(progress * Math.PI / 2);
            double up = 2 + 4 * progress * progress;
            frame.level().setBlock(frame.at(along, 2, up), GraveyardShapes.IVORY, 2);
            frame.level().setBlock(frame.at(along, -2, up), GraveyardShapes.IVORY, 2);
        }
    }
}
