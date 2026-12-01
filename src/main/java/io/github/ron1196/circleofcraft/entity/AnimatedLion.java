package io.github.ron1196.circleofcraft.entity;

import net.minecraft.world.entity.LivingEntity;

public interface AnimatedLion {

    LionAnimations lionAnimations();

    default boolean lionResting() {
        return false;
    }

    default boolean lionSitting() {
        return false;
    }

    default void tickLionAnimations() {
        if (this instanceof LivingEntity living && living.level().isClientSide()) {
            lionAnimations().clientTick(living, lionResting(), lionSitting());
        }
    }
}
