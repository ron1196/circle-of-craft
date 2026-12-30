package io.github.ron1196.circleofcraft.entity;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;

public final class LionAnimations {

    public final AnimationState idle = new AnimationState();
    public final AnimationState walk = new AnimationState();
    public final AnimationState run = new AnimationState();
    public final AnimationState prey = new AnimationState();
    public final AnimationState sleep = new AnimationState();
    public final AnimationState sleepAlt = new AnimationState();
    public final AnimationState sit = new AnimationState();
    public final AnimationState attack = new AnimationState();

    private int attackTicks;

    public void clientTick(LivingEntity entity, boolean resting, boolean sitting) {
        boolean baby = entity.isBaby();
        boolean lying = resting || (!baby && sitting);
        boolean posing = lying || (baby && sitting);
        boolean altPose = useAlternateSleepPose(baby, entity.getUUID().hashCode());
        double speedSq = entity.getDeltaMovement().horizontalDistanceSqr();
        boolean moving = speedSq > 1.0E-6D || Math.hypot(entity.getX() - entity.xo, entity.getZ() - entity.zo) > 0.003;
        boolean chasing = entity instanceof Mob mob && mob.getTarget() != null;
        boolean running = moving && (chasing || entity.isSprinting());
        boolean crouching = entity.isCrouching();

        if (entity.swinging) {
            this.attackTicks = 6;
        } else if (this.attackTicks > 0) {
            this.attackTicks--;
        }

        this.sit.animateWhen(baby && sitting, entity.tickCount);
        this.sleep.animateWhen(lying && !altPose, entity.tickCount);
        this.sleepAlt.animateWhen(lying && altPose, entity.tickCount);
        this.attack.animateWhen(!posing && this.attackTicks > 0, entity.tickCount);
        this.run.animateWhen(!posing && running, entity.tickCount);
        this.prey.animateWhen(!posing && moving && !running && crouching, entity.tickCount);
        this.walk.animateWhen(!posing && moving && !running && !crouching, entity.tickCount);
        this.idle.animateWhen(!posing && !moving, entity.tickCount);
    }

    static boolean useAlternateSleepPose(boolean baby, int uuidHash) {
        return !baby && (uuidHash & 1) == 0;
    }
}
