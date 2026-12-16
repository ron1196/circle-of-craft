package io.github.ron1196.circleofcraft.world.dimension;

import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.registry.ModBlocks;
import io.github.ron1196.circleofcraft.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.levelgen.Heightmap;

/** Places a quest book landmark near the first Pride Lands arrival with room for it. */
public final class QuestBookPillar {

    private static final int MIN_DISTANCE = 3;
    private static final int SEARCH_RADIUS = 15;
    private static final int MAX_HEIGHT_DIFFERENCE = 7;
    private static final int BOOK_SLOT = 13;

    private QuestBookPillar() {}

    public static void tryPlace(ServerLevel level, BlockPos arrival) {
        tryPlace(level, arrival, WorldData.get(level));
    }

    static void tryPlace(ServerLevel level, BlockPos arrival, WorldData data) {
        if (data.hasQuestBookPillar()) {
            return;
        }

        for (BlockPos column : BlockPos.spiralAround(arrival, SEARCH_RADIUS, Direction.EAST, Direction.SOUTH)) {
            if (column.distSqr(arrival) < MIN_DISTANCE * MIN_DISTANCE
                    || !level.getWorldBorder().isWithinBounds(column)) {
                continue;
            }
            // The arrival level can have a clear floor even when the heightmap points above a cave or canopy.
            if (place(level, column) || placeOnSurface(level, column)) {
                data.markQuestBookPillar();
                return;
            }
        }
    }

    private static boolean placeOnSurface(ServerLevel level, BlockPos column) {
        int surfaceY = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, column.getX(), column.getZ());
        int heightDifference = Math.abs(surfaceY - column.getY());
        return heightDifference > 0 && heightDifference <= MAX_HEIGHT_DIFFERENCE && place(level, column.atY(surfaceY));
    }

    private static boolean canPlace(ServerLevel level, BlockPos pillar) {
        BlockPos ground = pillar.below();
        BlockPos brick = pillar.above();
        BlockPos chest = brick.above();
        if (level.isOutsideBuildHeight(ground)
                || level.isOutsideBuildHeight(chest.above())
                || !level.getBlockState(ground).isFaceSturdy(level, ground, Direction.UP)
                || !level.isEmptyBlock(pillar)
                || !level.isEmptyBlock(brick)
                || !level.isEmptyBlock(chest)
                || !level.isEmptyBlock(chest.above())) {
            return false;
        }
        for (Direction side : Direction.Plane.HORIZONTAL) {
            BlockPos torch = brick.relative(side);
            if (!level.getWorldBorder().isWithinBounds(torch) || !level.isEmptyBlock(torch)) {
                return false;
            }
        }
        return true;
    }

    private static boolean place(ServerLevel level, BlockPos pillar) {
        if (!canPlace(level, pillar)) {
            return false;
        }
        BlockPos brick = pillar.above();
        BlockPos chest = brick.above();
        Direction facing = Direction.Plane.HORIZONTAL.getRandomDirection(level.random);
        if (!level.setBlockAndUpdate(chest, Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing))) {
            return false;
        }
        if (!(level.getBlockEntity(chest) instanceof ChestBlockEntity chestEntity)) {
            level.removeBlock(chest, false);
            return false;
        }

        level.setBlockAndUpdate(pillar, ModBlocks.PRIDE_PILLAR.get().defaultBlockState());
        level.setBlockAndUpdate(brick, ModBlocks.PRIDE_BRICK.get().defaultBlockState());
        for (Direction side : Direction.Plane.HORIZONTAL) {
            level.setBlockAndUpdate(
                    brick.relative(side), Blocks.WALL_TORCH.defaultBlockState().setValue(WallTorchBlock.FACING, side));
        }
        chestEntity.setItem(BOOK_SLOT, new ItemStack(ModItems.QUEST_BOOK.get()));
        return true;
    }
}
