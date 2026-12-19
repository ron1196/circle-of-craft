package io.github.ron1196.circleofcraft.client.model;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.npc.ScarEntity;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class ScarModel extends DefaultedEntityGeoModel<ScarEntity> {

    public ScarModel() {
        super(CircleOfCraftMod.id(ScarEntity.REGISTRY_NAME), true);
    }

    // Every clip keys the head each frame, so tracking is added on top of the animated head instead of replacing it.
    @Override
    public void setCustomAnimations(
            @NotNull ScarEntity animatable, long instanceId, @NotNull AnimationState<ScarEntity> state) {
        if (animatable.isDeadOrDying()) {
            return;
        }
        CoreGeoBone head = getAnimationProcessor().getBone(headBone);
        if (head != null) {
            EntityModelData look = state.getData(DataTickets.ENTITY_MODEL_DATA);
            head.setRotX(head.getRotX() + Mth.clamp(look.headPitch(), -18.0F, 22.0F) * Mth.DEG_TO_RAD);
            head.setRotY(head.getRotY() + Mth.clamp(look.netHeadYaw(), -34.0F, 34.0F) * Mth.DEG_TO_RAD);
        }
    }
}
