package io.github.ron1196.circleofcraft.client.renderer;

import io.github.ron1196.circleofcraft.client.model.HyenaHeadParts;
import io.github.ron1196.circleofcraft.client.model.SkeletalHyenaHeadModel;
import io.github.ron1196.circleofcraft.entity.HyenaAppearance;
import io.github.ron1196.circleofcraft.entity.hostile.SkeletalHyenaHeadEntity;
import io.github.ron1196.circleofcraft.event.ClientEvents;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public final class SkeletalHyenaHeadRenderer
        extends net.minecraft.client.renderer.entity.MobRenderer<SkeletalHyenaHeadEntity, SkeletalHyenaHeadModel> {
    public SkeletalHyenaHeadRenderer(EntityRendererProvider.Context context) {
        super(context, new SkeletalHyenaHeadModel(context.bakeLayer(ClientEvents.SKELETAL_HYENA_LAYER)), 0.3F);
    }

    @Override
    public ResourceLocation getTextureLocation(SkeletalHyenaHeadEntity entity) {
        return HyenaHeadParts.texture(HyenaAppearance.skeletal(entity.getUUID()));
    }
}
