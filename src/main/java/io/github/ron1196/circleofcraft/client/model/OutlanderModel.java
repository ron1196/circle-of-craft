package io.github.ron1196.circleofcraft.client.model;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.world.entity.LivingEntity;

/** Adult lion mesh used by outlanders. */
public class OutlanderModel<T extends LivingEntity> extends LionModel<T> {

    public OutlanderModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        return LionModel.createBodyLayer();
    }
}
