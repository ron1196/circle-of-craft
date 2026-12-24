package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import io.github.ron1196.circleofcraft.block.HyenaHeadBlock;
import io.github.ron1196.circleofcraft.block.entity.HyenaHeadBlockEntity;
import io.github.ron1196.circleofcraft.client.model.HyenaHeadParts;
import io.github.ron1196.circleofcraft.entity.HyenaAppearance;
import io.github.ron1196.circleofcraft.event.ClientEvents;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;

public class HyenaHeadBlockEntityRenderer implements BlockEntityRenderer<HyenaHeadBlockEntity> {
    private final HyenaHeadParts living;
    private final HyenaHeadParts skeletal;

    public HyenaHeadBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        this(context.getModelSet());
    }

    HyenaHeadBlockEntityRenderer(EntityModelSet models) {
        living = new HyenaHeadParts(models.bakeLayer(ClientEvents.GENERIC_HYENA_LAYER));
        skeletal = new HyenaHeadParts(models.bakeLayer(ClientEvents.SKELETAL_HYENA_LAYER));
    }

    @Override
    public void render(
            HyenaHeadBlockEntity block,
            float partialTick,
            PoseStack stack,
            MultiBufferSource buffer,
            int light,
            int overlay) {
        HyenaAppearance skin = HyenaAppearance.byId(block.getHyenaType());
        float rotation = block.getBlockState().getValue(HyenaHeadBlock.ROTATION) * -22.5F;
        float open = 0;
        if (block.getBlockState().getValue(HyenaHeadBlock.POWERED) && block.getLevel() != null) {
            float ticks = block.getLevel().getGameTime() % 120 + partialTick;
            open = HyenaHeadParts.poweredJaw(skin.isSkeletal(), ticks);
        }
        draw(skin, rotation, open, 0.62F, stack, buffer, light, overlay);
    }

    void draw(
            HyenaAppearance skin,
            float rotation,
            float open,
            float scale,
            PoseStack stack,
            MultiBufferSource buffer,
            int light,
            int overlay) {
        HyenaHeadParts parts = skin.isSkeletal() ? skeletal : living;
        parts.pose(0, scale, open, 0, 0);
        stack.pushPose();
        stack.translate(0.5F, 0, 0.5F);
        stack.mulPose(Axis.YP.rotationDegrees(rotation));
        stack.scale(1, -1, 1);
        parts.head.render(
                stack, buffer.getBuffer(RenderType.entityCutoutNoCull(HyenaHeadParts.texture(skin))), light, overlay);
        stack.popPose();
    }
}
