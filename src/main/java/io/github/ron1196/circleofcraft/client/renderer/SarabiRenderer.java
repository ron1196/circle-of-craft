package io.github.ron1196.circleofcraft.client.renderer;

import io.github.ron1196.circleofcraft.client.model.SarabiModel;
import io.github.ron1196.circleofcraft.entity.npc.SarabiEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class SarabiRenderer extends GeoEntityRenderer<SarabiEntity> {

    public SarabiRenderer(EntityRendererProvider.Context context) {
        super(context, new SarabiModel());
        this.shadowRadius = 0.7F;
    }

    @Override
    protected float getDeathMaxRotation(@NotNull SarabiEntity animatable) {
        return 0.0F;
    }
}
