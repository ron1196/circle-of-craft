package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.entity.HyenaAppearance;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class HyenaHeadItemRenderer extends BlockEntityWithoutLevelRenderer {
    private HyenaHeadBlockEntityRenderer renderer;

    public HyenaHeadItemRenderer() {
        super(
                Minecraft.getInstance().getBlockEntityRenderDispatcher(),
                Minecraft.getInstance().getEntityModels());
    }

    @Override
    public void renderByItem(
            ItemStack stack,
            ItemDisplayContext context,
            PoseStack pose,
            MultiBufferSource buffer,
            int light,
            int overlay) {
        if (renderer == null)
            renderer = new HyenaHeadBlockEntityRenderer(Minecraft.getInstance().getEntityModels());
        renderer.draw(HyenaAppearance.fromStack(stack), 210F, 0, 0.92F, pose, buffer, light, overlay);
    }
}
