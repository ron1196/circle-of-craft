package io.github.ron1196.circleofcraft.client.renderer;

import io.github.ron1196.circleofcraft.client.model.GenericHyenaModel;
import io.github.ron1196.circleofcraft.client.model.HyenaHeadParts;
import io.github.ron1196.circleofcraft.entity.HyenaAppearance;
import io.github.ron1196.circleofcraft.entity.hostile.HyenaEntity;
import io.github.ron1196.circleofcraft.event.ClientEvents;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class HyenaRenderer extends MobRenderer<HyenaEntity, EntityModel<HyenaEntity>> {

    public HyenaRenderer(EntityRendererProvider.Context context, float shadowRadius) {
        super(context, new GenericHyenaModel<>(context.bakeLayer(ClientEvents.GENERIC_HYENA_LAYER)), shadowRadius);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull HyenaEntity entity) {
        return HyenaHeadParts.texture(HyenaAppearance.living(entity.getVariant(), entity.getUUID()));
    }
}
