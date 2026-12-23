package io.github.ron1196.circleofcraft.client.model;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.hostile.TermiteQueenEntity;
import java.util.WeakHashMap;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

public class TermiteQueenModel extends DefaultedEntityGeoModel<TermiteQueenEntity> {
    private final WeakHashMap<TermiteQueenEntity, TermiteQueenTracking> tracking = new WeakHashMap<>();

    public TermiteQueenModel() {
        super(CircleOfCraftMod.id("termite_queen"));
    }

    @Override
    public void setCustomAnimations(
            @NotNull TermiteQueenEntity queen, long instanceId, @NotNull AnimationState<TermiteQueenEntity> state) {
        if (queen.isDeadOrDying()) {
            tracking.remove(queen);
            return;
        }
        EntityModelData look = state.getData(DataTickets.ENTITY_MODEL_DATA);
        var head = getAnimationProcessor().getBone("head");
        var controller = queen.getAnimatableInstanceCache()
                .getManagerForId(instanceId)
                .getAnimationControllers()
                .get("main");
        if (look == null || head == null || controller == null || controller.getCurrentAnimation() == null) return;

        boolean free =
                switch (controller.getCurrentAnimation().animation().name()) {
                    case "animation.termite_queen.idle",
                            "animation.termite_queen.walk",
                            "animation.termite_queen.combat_idle" -> true;
                    default -> false;
                };
        var motion = tracking.computeIfAbsent(queen, ignored -> new TermiteQueenTracking());
        motion.update(
                queen.tickCount + (double) state.getPartialTick(),
                look.netHeadYaw(),
                look.headPitch(),
                !free || controller.isPlayingTriggeredAnimation(),
                controller.getAnimationState() == AnimationController.State.TRANSITIONING);

        // The controller has already sampled the head and both antennae for this frame.
        head.setRotY((float) Math.toRadians(motion.yaw(Math.toDegrees(head.getRotY()))));
        head.setRotX((float) Math.toRadians(motion.pitch(Math.toDegrees(head.getRotX()))));
        head.setRotZ((float) Math.toRadians(motion.roll(Math.toDegrees(head.getRotZ()))));
        steerAntenna("left_antenna", motion);
        steerAntenna("right_antenna", motion);
    }

    private void steerAntenna(String name, TermiteQueenTracking motion) {
        var antenna = getAnimationProcessor().getBone(name);
        if (antenna == null) return;
        antenna.setRotY(antenna.getRotY() + (float) motion.feelerYaw() * Mth.DEG_TO_RAD);
        antenna.setRotX(antenna.getRotX() + (float) motion.feelerPitch() * Mth.DEG_TO_RAD);
    }
}
