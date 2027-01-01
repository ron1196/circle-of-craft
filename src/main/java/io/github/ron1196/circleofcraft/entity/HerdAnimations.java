package io.github.ron1196.circleofcraft.entity;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.LivingEntity;

/** Idle, walk, and run clips shared by the herd animals. */
public final class HerdAnimations {

    private static final float WALK_SPEED_START = 0.04F;
    private static final float WALK_SPEED_STOP = 0.015F;
    private static final float RUN_SPEED_START = 0.85F;
    private static final float RUN_SPEED_STOP = 0.65F;
    private static final int STOP_HOLD_TICKS = 4;

    public final AnimationState idle = new AnimationState();
    public final AnimationState walk = new AnimationState();
    public final AnimationState run = new AnimationState();
    public float idleWeight = 1.0F;
    public float walkWeight;
    public float runWeight;
    private boolean moving;
    private boolean running;
    private int stillTicks;

    /**
     * Smooth horizontal motion check that works for both AI-driven movement and server-staged
     * movement synced in 3-tick network packets without flickering to idle between packets.
     */
    public static double horizontalSpeedSq(LivingEntity entity) {
        double velSq = entity.getDeltaMovement().horizontalDistanceSqr();
        double dx = entity.getX() - entity.xo;
        double dz = entity.getZ() - entity.zo;
        double posSq = dx * dx + dz * dz;
        float walkSpeed = entity.walkAnimation.speed();
        double walkSq = (walkSpeed * 0.25D) * (walkSpeed * 0.25D);
        return Math.max(Math.max(velSq, posSq), walkSq);
    }

    public static boolean isMovingClient(LivingEntity entity) {
        return entity.walkAnimation.speed() > WALK_SPEED_START || horizontalSpeedSq(entity) > 1.0E-5D;
    }

    private void updateMotionState(LivingEntity entity) {
        float walkSpeed = entity.walkAnimation.speed();
        double velSq = entity.getDeltaMovement().horizontalDistanceSqr();
        double dx = entity.getX() - entity.xo;
        double dz = entity.getZ() - entity.zo;
        double posSq = dx * dx + dz * dz;

        boolean activeNow = this.moving
                ? (walkSpeed > WALK_SPEED_STOP || velSq > 1.0E-6D || posSq > 1.0E-6D)
                : (walkSpeed > WALK_SPEED_START || velSq > 1.0E-5D || posSq > 1.0E-5D);
        if (activeNow) {
            this.moving = true;
            this.stillTicks = 0;
        } else if (this.moving) {
            if (++this.stillTicks >= STOP_HOLD_TICKS) {
                this.moving = false;
            }
        }

        if (!this.moving) {
            this.running = false;
        } else if (this.running) {
            this.running = entity.isSprinting() || walkSpeed > RUN_SPEED_STOP || velSq > 0.012D;
        } else {
            this.running = entity.isSprinting() || walkSpeed > RUN_SPEED_START || velSq > 0.025D;
        }
    }

    public void clientTick(LivingEntity entity) {
        updateMotionState(entity);
        int tick = entity.tickCount;
        this.walk.animateWhen(this.moving && !this.running, tick);
        this.run.animateWhen(this.moving && this.running, tick);
        this.idle.animateWhen(!this.moving, tick);
    }

    /** Keeps a finished run playing while it eases into the walk or idle. */
    public void clientTickBlended(LivingEntity entity) {
        updateMotionState(entity);
        float idleTarget = this.moving ? 0.0F : 1.0F;
        float walkTarget = this.moving && !this.running ? 1.0F : 0.0F;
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
