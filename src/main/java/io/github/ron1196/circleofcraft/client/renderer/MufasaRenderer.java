package io.github.ron1196.circleofcraft.client.renderer;

import io.github.ron1196.circleofcraft.client.model.MufasaModel;
import io.github.ron1196.circleofcraft.entity.npc.MufasaEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class MufasaRenderer extends GeoEntityRenderer<MufasaEntity> {

    public MufasaRenderer(EntityRendererProvider.Context context) {
        super(context, new MufasaModel());
        shadowRadius = 0.75F;
    }

    @Override
    protected float getDeathMaxRotation(@NotNull MufasaEntity animatable) {
        return 0.0F;
    }
}
