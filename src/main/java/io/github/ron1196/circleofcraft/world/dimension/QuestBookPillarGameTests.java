package io.github.ron1196.circleofcraft.world.dimension;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.registry.ModBlocks;
import io.github.ron1196.circleofcraft.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class QuestBookPillarGameTests {

    @GameTest(template = "empty", timeoutTicks = 40)
    public void preservesExistingBlocksAndRetriesWhenSpaceOpens(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        WorldData data = new WorldData();
        // Keep the two sites in one chunk, above the ground and the neighboring test arenas.
        BlockPos anchor = helper.absolutePos(BlockPos.ZERO);
        BlockPos arrival = new BlockPos((anchor.getX() & ~15) + 8, 200, (anchor.getZ() & ~15) + 8);
        BlockPos blocked = arrival.east(3);
        BlockPos playerChest = blocked.above().east();
        BlockPos clear = arrival.west(3);

        level.setBlockAndUpdate(blocked.below(), Blocks.STONE.defaultBlockState());
        level.setBlockAndUpdate(playerChest, Blocks.CHEST.defaultBlockState());
        ChestBlockEntity originalChest = (ChestBlockEntity) level.getBlockEntity(playerChest);
        originalChest.setItem(0, new ItemStack(Items.GOLD_INGOT));

        QuestBookPillar.tryPlace(level, arrival, data);
        if (data.hasQuestBookPillar() || !level.isEmptyBlock(blocked)) {
            helper.fail("An occupied site must not place or record the pillar");
        }

        level.setBlockAndUpdate(clear.below(), Blocks.STONE.defaultBlockState());
        QuestBookPillar.tryPlace(level, arrival, data);

        if (level.getBlockEntity(playerChest) != originalChest
                || !originalChest.getItem(0).is(Items.GOLD_INGOT)) {
            helper.fail("Searching and placing the pillar must preserve the existing chest and its contents");
        }
        if (!data.hasQuestBookPillar()) {
            helper.fail("An open site must record the pillar");
        }
        if (!level.getBlockState(clear).is(ModBlocks.PRIDE_PILLAR.get())
                || !level.getBlockState(clear.above()).is(ModBlocks.PRIDE_BRICK.get())) {
            helper.fail("The pillar and brick must be placed on the clear support");
        }
        if (!(level.getBlockEntity(clear.above(2)) instanceof ChestBlockEntity chest)
                || !chest.getItem(13).is(ModItems.QUEST_BOOK.get())) {
            helper.fail("The pillar chest must contain a quest book");
        }
        for (Direction side : Direction.Plane.HORIZONTAL) {
            if (!level.getBlockState(clear.above().relative(side)).is(Blocks.WALL_TORCH)) {
                helper.fail("The pillar must have a torch on each side of the brick");
            }
        }

        BlockPos secondSite = arrival.south(3);
        level.setBlockAndUpdate(secondSite.below(), Blocks.STONE.defaultBlockState());
        QuestBookPillar.tryPlace(level, arrival, data);
        if (!level.isEmptyBlock(secondSite)) {
            helper.fail("Later arrivals must not create another pillar");
        }
        helper.succeed();
    }
}
