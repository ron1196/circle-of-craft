package io.github.ron1196.circleofcraft.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import io.github.ron1196.circleofcraft.entity.animal.ModAnimal;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import org.jetbrains.annotations.NotNull;

public class BugRenderer<T extends ModAnimal, M extends EntityModel<T>> extends AnimalRenderer<T, M> {

    /** The ant mesh is about half a block tall. This keeps a bug a little smaller than a termite. */
    private static final float BASE_SCALE = 0.7F;

    public BugRenderer(
            @NotNull EntityRendererProvider.Context context,
            @NotNull M model,
            @NotNull String textureName,
            float shadowRadius,
            float babyScale) {
        super(context, model, textureName, shadowRadius, babyScale);
    }

    @Override
    protected void scale(@NotNull T entity, @NotNull PoseStack poseStack, float partialTick) {
        poseStack.scale(BASE_SCALE, BASE_SCALE, BASE_SCALE);
        super.scale(entity, poseStack, partialTick);
    }
}
