package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.client.model.ToucanModel;
import io.github.ron1196.circleofcraft.entity.animal.ToucanEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class ToucanRenderer extends MobRenderer<ToucanEntity, ToucanModel> {

    private static final ResourceLocation TEXTURE = CircleOfCraftMod.id("textures/entity/toucan.png");
    /** Same draw scale used for this mesh. */
    private static final float SCALE = 0.9F;

    private final float babyScale;

    public ToucanRenderer(
            EntityRendererProvider.Context context, ToucanModel model, float shadowRadius, float babyScale) {
        super(context, model, shadowRadius);
        this.babyScale = babyScale;
    }

    @Override
    protected void scale(@NotNull ToucanEntity entity, @NotNull PoseStack poseStack, float partialTick) {
        poseStack.scale(SCALE, SCALE, SCALE);
        if (entity.isBaby()) {
            poseStack.scale(this.babyScale, this.babyScale, this.babyScale);
        }
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull ToucanEntity entity) {
        return TEXTURE;
    }
}
