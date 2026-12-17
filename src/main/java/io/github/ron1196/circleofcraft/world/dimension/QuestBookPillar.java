package io.github.ron1196.circleofcraft.world.dimension;

import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.registry.ModBlocks;
import io.github.ron1196.circleofcraft.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
<<<<<<< HEAD
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

/**
 * The landmark left beside a player the first time they arrive in the Pride Lands: a pillar, a
 * brick, four torches, and a chest with the quest book in the middle slot.
 */
public final class QuestBookPillar {

    private static final int SEARCH_ATTEMPTS = 128;
=======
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
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    private static final int BOOK_SLOT = 13;

    private QuestBookPillar() {}

<<<<<<< HEAD
    public static void tryPlace(ServerLevel level, ServerPlayer player) {
        WorldData data = WorldData.get(level);
        if (data.hasQuestBookPillar()) {
            return;
        }
        BlockPos origin = player.blockPosition();
        RandomSource random = player.getRandom();
        for (int attempt = 0; attempt < SEARCH_ATTEMPTS; attempt++) {
            BlockPos pos = origin.offset(
                    random.nextInt(16) - random.nextInt(16),
                    random.nextInt(8) - random.nextInt(8),
                    random.nextInt(16) - random.nextInt(16));
            if (place(level, pos, random)) {
=======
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
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
                data.markQuestBookPillar();
                return;
            }
        }
<<<<<<< HEAD
        if (placeOnSurface(level, origin.offset(3, 0, 0), random)) {
            data.markQuestBookPillar();
        }
    }

    private static boolean placeOnSurface(ServerLevel level, BlockPos column, RandomSource random) {
        int surface = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, column.getX(), column.getZ());
        BlockPos pillar = new BlockPos(column.getX(), surface, column.getZ());
        clear(level, pillar);
        clear(level, pillar.above());
        clear(level, pillar.above(2));
        for (Direction side : Direction.Plane.HORIZONTAL) {
            clear(level, pillar.above().relative(side));
        }
        return place(level, pillar, random);
    }

    static boolean place(ServerLevel level, BlockPos pillar, RandomSource random) {
        if (!canPlace(level, pillar)) {
            return false;
        }
        BlockPos brick = pillar.above();
        BlockPos chest = brick.above();
        level.setBlock(pillar, ModBlocks.PRIDE_PILLAR.get().defaultBlockState(), 3);
        level.setBlock(brick, ModBlocks.PRIDE_BRICK.get().defaultBlockState(), 3);
        for (Direction side : Direction.Plane.HORIZONTAL) {
            level.setBlock(
                    brick.relative(side),
                    Blocks.WALL_TORCH.defaultBlockState().setValue(WallTorchBlock.FACING, side),
                    3);
        }
        Direction facing = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        level.setBlock(chest, Blocks.CHEST.defaultBlockState().setValue(ChestBlock.FACING, facing), 3);
        if (!(level.getBlockEntity(chest) instanceof ChestBlockEntity chestEntity)) {
            return false;
        }
        chestEntity.setItem(BOOK_SLOT, new ItemStack(ModItems.QUEST_BOOK.get()));
        return true;
=======
    }

    private static boolean placeOnSurface(ServerLevel level, BlockPos column) {
        int surfaceY = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, column.getX(), column.getZ());
        int heightDifference = Math.abs(surfaceY - column.getY());
        return heightDifference > 0 && heightDifference <= MAX_HEIGHT_DIFFERENCE && place(level, column.atY(surfaceY));
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }

    private static boolean canPlace(ServerLevel level, BlockPos pillar) {
        BlockPos ground = pillar.below();
<<<<<<< HEAD
        if (ground.getY() < level.getMinBuildHeight() || pillar.getY() + 2 >= level.getMaxBuildHeight()) {
            return false;
        }
        BlockState below = level.getBlockState(ground);
        if (!below.isSolid() || below.getBlock() instanceof LeavesBlock) {
            return false;
        }
        if (!level.getBlockState(pillar).isAir()
                || !level.getBlockState(pillar.above()).isAir()) {
            return false;
        }
        if (!level.getBlockState(pillar.above(2)).isAir()) {
            return false;
        }
        for (Direction side : Direction.Plane.HORIZONTAL) {
            if (!level.getBlockState(pillar.above().relative(side)).isAir()) {
=======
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
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
                return false;
            }
        }
        return true;
    }

<<<<<<< HEAD
    private static void clear(ServerLevel level, BlockPos pos) {
        if (level.getBlockState(pos).isAir()) {
            return;
        }
        level.removeBlock(pos, false);
=======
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
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }
}
