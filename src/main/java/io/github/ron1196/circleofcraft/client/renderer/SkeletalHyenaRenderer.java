package io.github.ron1196.circleofcraft.client.renderer;

import io.github.ron1196.circleofcraft.client.model.GenericHyenaModel;
import io.github.ron1196.circleofcraft.client.model.HyenaHeadParts;
import io.github.ron1196.circleofcraft.entity.HyenaAppearance;
import io.github.ron1196.circleofcraft.entity.hostile.SkeletalHyenaEntity;
import io.github.ron1196.circleofcraft.event.ClientEvents;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public final class SkeletalHyenaRenderer
        extends net.minecraft.client.renderer.entity.MobRenderer<
                SkeletalHyenaEntity, GenericHyenaModel<SkeletalHyenaEntity>> {

    public SkeletalHyenaRenderer(EntityRendererProvider.Context context) {
        super(context, new GenericHyenaModel<>(context.bakeLayer(ClientEvents.SKELETAL_HYENA_LAYER)), 0.65F);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull SkeletalHyenaEntity entity) {
        return HyenaHeadParts.texture(HyenaAppearance.skeletal(entity.getUUID()));
    }
}
