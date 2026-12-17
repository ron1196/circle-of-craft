package io.github.ron1196.circleofcraft.client.model;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.LivingEntity;

/** Adult lion mesh for lion characters. */
public class NpcLionModel<T extends LivingEntity> extends LionModel<T> {

    public NpcLionModel(ModelPart root) {
        super(root);
    }
}
