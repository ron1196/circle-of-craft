package io.github.ron1196.circleofcraft.client.model;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.world.entity.LivingEntity;

/** Adult lion mesh used by Simba. Cubs use {@link LionBabyModel}. */
public class SimbaModel<T extends LivingEntity> extends LionModel<T> {

    public SimbaModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        return LionModel.createBodyLayer();
    }
}
