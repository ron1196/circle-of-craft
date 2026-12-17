package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.hostile.TermiteEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class TermiteRenderer<M extends EntityModel<TermiteEntity>> extends MobRenderer<TermiteEntity, M> {

    private static final ResourceLocation TEXTURE = CircleOfCraftMod.id("textures/entity/termite/termite.png");
    /** Ant mesh is already the size of the termite hitbox. The old 0.4 scale was for a much larger mesh. */
    private static final float SCALE = 0.9F;

    public TermiteRenderer(EntityRendererProvider.Context context, M model, float shadowRadius) {
        super(context, model, shadowRadius);
    }

    @Override
    protected void scale(@NotNull TermiteEntity entity, @NotNull PoseStack poseStack, float partialTick) {
        poseStack.scale(SCALE, SCALE, SCALE);
    }

    @Override
    protected float getWhiteOverlayProgress(@NotNull TermiteEntity entity, float partialTick) {
        float swelling = entity.getSwelling(partialTick);
        return (int) (swelling * 10.0F) % 2 == 0 ? 0.0F : Mth.clamp(swelling, 0.5F, 1.0F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull TermiteEntity entity) {
        return TEXTURE;
    }
}
