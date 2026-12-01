package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.client.model.CrocodileModel;
import io.github.ron1196.circleofcraft.entity.hostile.CrocodileEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class CrocodileRenderer extends MobRenderer<CrocodileEntity, CrocodileModel> {

    private static final ResourceLocation TEXTURE = CircleOfCraftMod.id("textures/entity/crocodile/crocodile.png");
    /** Same scale the source renderer uses for this mesh. */
    private static final float SCALE = 0.9F;

    public CrocodileRenderer(EntityRendererProvider.Context context, CrocodileModel model, float shadowRadius) {
        super(context, model, shadowRadius);
    }

    @Override
    protected void scale(@NotNull CrocodileEntity entity, @NotNull PoseStack poseStack, float partialTick) {
        poseStack.scale(SCALE, SCALE, SCALE);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull CrocodileEntity entity) {
        return TEXTURE;
    }
}
