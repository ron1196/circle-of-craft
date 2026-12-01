package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.client.model.InsectModel;
import io.github.ron1196.circleofcraft.entity.hostile.TermiteQueenEntity;
import io.github.ron1196.circleofcraft.event.ClientEvents;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

/** Same ant mesh and termite texture as the workers, scaled up to fill the queen's hitbox. */
public class TermiteQueenRenderer extends MobRenderer<TermiteQueenEntity, InsectModel<TermiteQueenEntity>> {

    private static final ResourceLocation TEXTURE = CircleOfCraftMod.id("textures/entity/termite/termite.png");
    private static final float SCALE = 4.5F;

    public TermiteQueenRenderer(EntityRendererProvider.Context context) {
        super(context, new InsectModel<>(context.bakeLayer(ClientEvents.TERMITE_QUEEN_LAYER)), 1.0F);
    }

    @Override
    protected void scale(@NotNull TermiteQueenEntity entity, @NotNull PoseStack poseStack, float partialTick) {
        poseStack.scale(SCALE, SCALE, SCALE);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull TermiteQueenEntity entity) {
        return TEXTURE;
    }
}
