package io.github.ron1196.circleofcraft.entity;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.LivingEntity;

/** Idle, walk, and run clips shared by the herd animals. */
public final class HerdAnimations {

    public final AnimationState idle = new AnimationState();
    public final AnimationState walk = new AnimationState();
    public final AnimationState run = new AnimationState();
    public float idleWeight = 1.0F;
    public float walkWeight;
    public float runWeight;
    private boolean running;

    public void clientTick(LivingEntity entity) {
        double speedSq = entity.getDeltaMovement().horizontalDistanceSqr();
        boolean moving = speedSq > 1.0E-6D;
        boolean sprinting = entity.isSprinting() || speedSq > 0.01D;
        this.walk.animateWhen(moving && !sprinting, entity.tickCount);
        this.run.animateWhen(moving && sprinting, entity.tickCount);
        this.idle.animateWhen(!moving, entity.tickCount);
    }

    /** Keeps a finished run playing while it eases into the walk or idle. */
    public void clientTickBlended(LivingEntity entity) {
        double speedSq = entity.getDeltaMovement().horizontalDistanceSqr();
        boolean moving = speedSq > 1.0E-6D;
        if (this.running) {
            this.running = moving && (entity.isSprinting() || speedSq > 0.004D);
        } else {
            this.running = moving && (entity.isSprinting() || speedSq > 0.01D);
        }
        float idleTarget = moving ? 0.0F : 1.0F;
        float walkTarget = moving && !this.running ? 1.0F : 0.0F;
        float runTarget = this.running ? 1.0F : 0.0F;
        this.idleWeight = ease(this.idleWeight, idleTarget);
        this.walkWeight = ease(this.walkWeight, walkTarget);
        this.runWeight = ease(this.runWeight, runTarget);
        int tick = entity.tickCount;
        this.idle.animateWhen(this.idleWeight > 0.001F, tick);
        this.walk.animateWhen(this.walkWeight > 0.001F, tick);
        this.run.animateWhen(this.runWeight > 0.001F, tick);
    }

    private static float ease(float current, float target) {
        float next = current + (target - current) * 0.22F;
        return Math.abs(target - next) < 0.004F ? target : next;
    }
}
