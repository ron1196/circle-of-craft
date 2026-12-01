package io.github.ron1196.circleofcraft.world.dimension;

import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.registry.ModBlocks;
import io.github.ron1196.circleofcraft.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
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
    private static final int BOOK_SLOT = 13;

    private QuestBookPillar() {}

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
                data.markQuestBookPillar();
                return;
            }
        }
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
    }

    private static boolean canPlace(ServerLevel level, BlockPos pillar) {
        BlockPos ground = pillar.below();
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
                return false;
            }
        }
        return true;
    }

    private static void clear(ServerLevel level, BlockPos pos) {
        if (level.getBlockState(pos).isAir()) {
            return;
        }
        level.removeBlock(pos, false);
    }
}
