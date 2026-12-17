package io.github.ron1196.circleofcraft.client.model;

import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.world.entity.AnimationState;
import org.joml.Vector3f;

final class ClipBlend {

    private static final Vector3f CACHE = new Vector3f();

    private ClipBlend() {}

    static void apply(
            HierarchicalModel<?> model,
            AnimationState state,
            AnimationDefinition definition,
            float ageInTicks,
            float speed,
            float weight) {
        if (weight <= 0.001F) {
            return;
        }
        state.updateTime(ageInTicks, speed);
        state.ifStarted(
                started -> KeyframeAnimations.animate(model, definition, started.getAccumulatedTime(), weight, CACHE));
    }
}
