package io.github.ron1196.circleofcraft.client.renderer;

import io.github.ron1196.circleofcraft.client.model.ScarModel;
import io.github.ron1196.circleofcraft.entity.npc.ScarEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class ScarRenderer extends GeoEntityRenderer<ScarEntity> {

    public ScarRenderer(EntityRendererProvider.Context context) {
        super(context, new ScarModel());
        shadowRadius = 0.7F;
        // Fit the 1.65-block model to Scar's 1.6-block hitbox.
        withScale(0.97F);
    }

    @Override
    protected float getDeathMaxRotation(@NotNull ScarEntity animatable) {
        return 0.0F;
    }
}
