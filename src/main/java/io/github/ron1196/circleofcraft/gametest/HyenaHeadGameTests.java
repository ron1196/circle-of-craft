package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.block.HyenaHeadBlock;
import io.github.ron1196.circleofcraft.block.entity.HyenaHeadBlockEntity;
import io.github.ron1196.circleofcraft.entity.HyenaAppearance;
import io.github.ron1196.circleofcraft.registry.ModBlocks;
import io.github.ron1196.circleofcraft.registry.ModItems;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class HyenaHeadGameTests {

    @GameTest(batch = "hyena_heads", template = "empty")
    public void hyenaHeadDropsPreserveVariant(GameTestHelper helper) {
        BlockPos relPos = new BlockPos(2, 2, 2);
        BlockPos absPos = helper.absolutePos(relPos);
        BlockState state = ModBlocks.HYENA_HEAD.get().defaultBlockState();

        for (int hyenaType = 0; hyenaType < HyenaAppearance.values().length; hyenaType++) {
            helper.setBlock(relPos, state);
            HyenaHeadBlockEntity blockEntity = helper.getBlockEntity(relPos);
            blockEntity.setHyenaType(hyenaType);

            List<ItemStack> drops = Block.getDrops(state, helper.getLevel(), absPos, blockEntity);
            helper.assertTrue(drops.size() == 1, "Expected one dropped hyena head for variant " + hyenaType);
            ItemStack dropped = drops.get(0);
            helper.assertTrue(dropped.is(ModItems.HYENA_HEAD_ITEM.get()), "Expected hyena head item");
            CustomData beData = dropped.getOrDefault(DataComponents.BLOCK_ENTITY_DATA, CustomData.EMPTY);
            helper.assertTrue(
                    beData.copyTag().getInt("HyenaType") == hyenaType,
                    "Expected dropped hyena head to preserve variant " + hyenaType);
        }

        helper.setBlock(relPos.below(), Blocks.REDSTONE_BLOCK);
        helper.assertTrue(helper.getBlockState(relPos).getValue(HyenaHeadBlock.POWERED), "Head should power on");
        helper.setBlock(relPos.below(), Blocks.AIR);
        helper.assertTrue(!helper.getBlockState(relPos).getValue(HyenaHeadBlock.POWERED), "Head should close");
        helper.succeed();
    }
}
