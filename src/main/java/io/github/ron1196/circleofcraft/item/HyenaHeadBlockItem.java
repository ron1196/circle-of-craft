package io.github.ron1196.circleofcraft.item;

import io.github.ron1196.circleofcraft.entity.HyenaAppearance;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

public class HyenaHeadBlockItem extends BlockItem {

    public HyenaHeadBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public @NotNull Component getName(@NotNull ItemStack stack) {
        return Component.translatable(HyenaAppearance.fromStack(stack).itemTranslationKey());
    }
}
