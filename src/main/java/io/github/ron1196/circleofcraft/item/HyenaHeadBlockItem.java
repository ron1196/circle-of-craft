package io.github.ron1196.circleofcraft.item;

import io.github.ron1196.circleofcraft.entity.HyenaAppearance;
import java.util.function.Consumer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

public class HyenaHeadBlockItem extends BlockItem {

    public HyenaHeadBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.translatable(HyenaAppearance.fromStack(stack).itemTranslationKey());
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private BlockEntityWithoutLevelRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (renderer == null) {
                    renderer = new io.github.ron1196.circleofcraft.client.renderer.HyenaHeadItemRenderer();
                }
                return renderer;
            }
        });
    }
}
