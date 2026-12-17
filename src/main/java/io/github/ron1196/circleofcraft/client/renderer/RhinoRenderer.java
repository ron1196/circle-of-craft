package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.client.model.RhinoModel;
import io.github.ron1196.circleofcraft.entity.animal.RhinoEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class RhinoRenderer extends MobRenderer<RhinoEntity, RhinoModel> {

    private static final ResourceLocation CALM = CircleOfCraftMod.id("textures/entity/rhino/rhino.png");
    private static final ResourceLocation ANGRY = CircleOfCraftMod.id("textures/entity/rhino/rhino_angry.png");

    /** Same draw scale used for this mesh. */
    private static final float SCALE = 1.1F;

    public RhinoRenderer(EntityRendererProvider.Context context, RhinoModel model, float shadowRadius) {
        super(context, model, shadowRadius);
    }

    @Override
    protected void scale(@NotNull RhinoEntity entity, @NotNull PoseStack poseStack, float partialTick) {
        poseStack.scale(SCALE, SCALE, SCALE);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull RhinoEntity entity) {
        return entity.getTarget() != null ? ANGRY : CALM;
    }
}
