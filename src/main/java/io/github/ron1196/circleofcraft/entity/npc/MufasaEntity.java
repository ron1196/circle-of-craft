package io.github.ron1196.circleofcraft.entity.npc;

import io.github.ron1196.circleofcraft.entity.MufasaMotion;
import io.github.ron1196.circleofcraft.entity.hostile.HyenaEntity;
import io.github.ron1196.circleofcraft.entity.hostile.SkeletalHyenaEntity;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * Mufasa — noble lion defender of the Pride Lands. Uses the full 26-clip GeckoLib motion library
 * with server-synchronized clip state, eyelid blink swaps, chained rest/sleep transitions, and
 * contact-synced melee attacks against hostile threats.
 */
public class MufasaEntity extends PathfinderMob implements GeoEntity, MufasaMotion {

    public static final String REGISTRY_NAME = "mufasa";

    private static final EntityDataAccessor<Integer> DATA_CLIP =
            SynchedEntityData.defineId(MufasaEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_CLIP_SERIAL =
            SynchedEntityData.defineId(MufasaEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_CLIP_START_TICK =
            SynchedEntityData.defineId(MufasaEntity.class, EntityDataSerializers.INT);

    private static final Clip[] CLIPS = Clip.values();
    private static final float MAX_BODY_TURN_PER_TICK = 14.0F;
    private static final int SWIPE_CONTACT_TICK = 9;
    private static final int BITE_CONTACT_TICK = 8;

    private enum Posture {
        STANDING,
        SITTING,
        LYING,
        SLEEPING
    }

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    private Posture posture = Posture.STANDING;
    private int actionTicksRemaining = 0;
    private int restTimer = 0;
    private int ambientCooldown = 140;
    private boolean pendingSleep = false;
    private boolean pendingWakeToStand = false;
    private boolean hadTarget = false;
    private boolean nextAggroRoar = true;
    private int attackIndex = 0;
    private int attackCooldown = 0;
    private int pendingAttackTick = -1;

    @Nullable
    private LivingEntity pendingAttackTarget = null;

    private boolean wasAirborne = false;
    private int airTicks = 0;

    public MufasaEntity(EntityType<? extends MufasaEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 100.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.28D)
                .add(Attributes.ATTACK_DAMAGE, 9.0D)
                .add(Attributes.ARMOR, 4.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.4D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override
    protected void defineSynchedData(@NotNull SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_CLIP, Clip.IDLE.ordinal());
        builder.define(DATA_CLIP_SERIAL, 0);
        builder.define(DATA_CLIP_START_TICK, 0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MufasaMeleeAttackGoal(this, 1.35D));
        this.goalSelector.addGoal(2, new MufasaStrollGoal(this, 0.55D));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 10.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(
                2, new NearestAttackableTargetGoal<>(this, Mob.class, 10, true, false, MufasaEntity::isHostileThreat));
    }

    public static boolean isHostileThreat(@Nullable LivingEntity target) {
        if (target == null || !target.isAlive()) {
            return false;
        }
        return target instanceof Monster
                || target instanceof HyenaEntity
                || target instanceof SkeletalHyenaEntity
                || target instanceof ScarEntity
                || target instanceof ZiraEntity;
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    @Override
    public void registerControllers(@NotNull AnimatableManager.ControllerRegistrar controllers) {
        MufasaMotion.register(this, controllers);
    }

    @Override
    public @NotNull AnimatableInstanceCache getAnimatableInstanceCache() {
        return geoCache;
    }

    @Override
    public Clip mufasaClip() {
        int ordinal = this.entityData.get(DATA_CLIP);
        if (ordinal < 0 || ordinal >= CLIPS.length) {
            return Clip.IDLE;
        }
        return CLIPS[ordinal];
    }

    @Override
    public int mufasaElapsedTicks() {
        int now = (int) this.level().getGameTime();
        return Math.max(0, now - this.entityData.get(DATA_CLIP_START_TICK));
    }

    @Override
    public int mufasaClipSerial() {
        return this.entityData.get(DATA_CLIP_SERIAL);
    }

    /**
     * Synchronizes a new animation clip to all tracking clients, incrementing the clip serial so
     * repeated one-shot animations cleanly restart from frame 0.
     */
    public void playClip(@NotNull Clip clip) {
        this.entityData.set(DATA_CLIP, clip.ordinal());
        this.entityData.set(DATA_CLIP_SERIAL, this.entityData.get(DATA_CLIP_SERIAL) + 1);
        this.entityData.set(DATA_CLIP_START_TICK, (int) this.level().getGameTime());
        if (!clip.repeats) {
            this.actionTicksRemaining = clip.ticks;
        } else {
            this.actionTicksRemaining = 0;
        }
    }

    private void setLoopClip(@NotNull Clip clip) {
        if (mufasaClip() != clip) {
            this.entityData.set(DATA_CLIP, clip.ordinal());
            this.entityData.set(DATA_CLIP_START_TICK, (int) this.level().getGameTime());
        }
    }

    public boolean isMovementLocked() {
        if (isDeadOrDying()) {
            return true;
        }
        if (posture != Posture.STANDING) {
            return true;
        }
        Clip clip = mufasaClip();
        return switch (clip) {
            case STAND_TO_SIT,
                    SIT,
                    SIT_TO_STAND,
                    LIE_DOWN,
                    LIE,
                    DOZE,
                    SLEEP,
                    WAKE,
                    RISE,
                    ROAR,
                    INTIMIDATE,
                    LOOK_AROUND,
                    MANE_SHAKE,
                    NUZZLE,
                    DEATH -> true;
            default -> false;
        };
    }

    @Override
    protected float tickHeadTurn(float yaw, float movement) {
        float previousBodyYaw = yBodyRot;
        float animationMovement = super.tickHeadTurn(yaw, movement);
        if (level().isClientSide() && !isDeadOrDying()) {
            yBodyRot = Mth.approachDegrees(previousBodyYaw, yBodyRot, MAX_BODY_TURN_PER_TICK);
        }
        return animationMovement;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide()) {
            return;
        }
        if (isDeadOrDying()) {
            if (mufasaClip() != Clip.DEATH) {
                playClip(Clip.DEATH);
            }
            return;
        }

        if (attackCooldown > 0) {
            attackCooldown--;
        }

        tickPendingAttack();
        tickTargetAcquisition();
        tickAnimationStateMachine();
    }

    private void tickPendingAttack() {
        if (pendingAttackTick < 0) {
            return;
        }
        int elapsed = mufasaElapsedTicks();
        if (elapsed >= pendingAttackTick) {
            LivingEntity target = pendingAttackTarget;
            pendingAttackTick = -1;
            pendingAttackTarget = null;
            if (target != null && target.isAlive() && isWithinMeleeStrikeRange(target)) {
                super.doHurtTarget(target);
            }
        }
    }

    private boolean isWithinMeleeStrikeRange(@NotNull LivingEntity target) {
        double reach = this.getBbWidth() * 2.0D + target.getBbWidth() + 1.5D;
        return this.distanceToSqr(target) <= reach * reach;
    }

    private void tickTargetAcquisition() {
        LivingEntity target = getTarget();
        boolean hasTarget = target != null && target.isAlive();
        if (hasTarget && !hadTarget) {
            if (posture != Posture.STANDING) {
                requestStandUp(true);
            } else if (actionTicksRemaining <= 0 && !isInWater() && onGround()) {
                getLookControl().setLookAt(target, 30.0F, 30.0F);
                if (nextAggroRoar) {
                    playClip(Clip.ROAR);
                    level().playSound(
                                    null,
                                    blockPosition(),
                                    ModSoundEvents.LION_ROAR.get(),
                                    SoundSource.NEUTRAL,
                                    1.8F,
                                    0.85F + random.nextFloat() * 0.15F);
                } else {
                    playClip(Clip.INTIMIDATE);
                    level().playSound(
                                    null,
                                    blockPosition(),
                                    ModSoundEvents.LION_ANGRY.get(),
                                    SoundSource.NEUTRAL,
                                    1.3F,
                                    0.9F + random.nextFloat() * 0.15F);
                }
                nextAggroRoar = !nextAggroRoar;
            }
        }
        hadTarget = hasTarget;
    }

    private void tickAnimationStateMachine() {
        // Swimming overrides resting and ground idle
        if (isInWater()) {
            if (posture != Posture.STANDING) {
                posture = Posture.STANDING;
                pendingSleep = false;
                pendingWakeToStand = false;
            }
            if (mufasaClip() != Clip.HURT || actionTicksRemaining <= 0) {
                actionTicksRemaining = 0;
                setLoopClip(Clip.SWIM);
            } else {
                actionTicksRemaining--;
            }
            wasAirborne = false;
            airTicks = 0;
            return;
        }

        // Advance active one-shot / transition clips
        if (actionTicksRemaining > 0) {
            actionTicksRemaining--;
            if (isMovementLocked()) {
                getNavigation().stop();
            }
            if (actionTicksRemaining == 0) {
                onOneShotClipFinished(mufasaClip());
            }
            return;
        }

        // Handle resting postures
        if (posture != Posture.STANDING) {
            getNavigation().stop();
            tickRestingPosture();
            return;
        }

        // Handle airborne sequence: jump -> fall -> land
        if (!onGround() && !isNoAi()) {
            airTicks++;
            wasAirborne = true;
            if (getDeltaMovement().y > 0.08D) {
                if (mufasaClip() != Clip.JUMP) {
                    playClip(Clip.JUMP);
                }
            } else if (airTicks >= 2) {
                setLoopClip(Clip.FALL);
            }
            return;
        } else if (wasAirborne) {
            boolean shouldLand = airTicks >= 4;
            wasAirborne = false;
            airTicks = 0;
            if (shouldLand) {
                playClip(Clip.LAND);
                return;
            }
        }

        // Standing locomotion: run / walk / idle
        double horizSpeed = Math.hypot(getX() - xo, getZ() - zo);
        boolean chasing = getTarget() != null && getTarget().isAlive();
        if (horizSpeed > 0.105D || (chasing && horizSpeed > 0.08D)) {
            setLoopClip(Clip.RUN);
            ambientCooldown = Math.max(ambientCooldown, 60);
        } else if (horizSpeed > 0.008D) {
            setLoopClip(Clip.WALK);
            ambientCooldown = Math.max(ambientCooldown, 60);
        } else {
            setLoopClip(Clip.IDLE);
            tickIdleAmbient();
        }
    }

    private void onOneShotClipFinished(@NotNull Clip finished) {
        switch (finished) {
            case STAND_TO_SIT -> {
                posture = Posture.SITTING;
                restTimer = 140 + random.nextInt(120);
                setLoopClip(Clip.SIT);
            }
            case SIT_TO_STAND -> {
                posture = Posture.STANDING;
                setLoopClip(Clip.IDLE);
            }
            case LIE_DOWN -> {
                posture = Posture.LYING;
                restTimer = pendingSleep ? (40 + random.nextInt(40)) : (120 + random.nextInt(100));
                setLoopClip(Clip.LIE);
            }
            case DOZE -> {
                posture = Posture.SLEEPING;
                pendingSleep = false;
                restTimer = 180 + random.nextInt(200);
                setLoopClip(Clip.SLEEP);
            }
            case WAKE -> {
                posture = Posture.LYING;
                if (pendingWakeToStand) {
                    pendingWakeToStand = false;
                    playClip(Clip.RISE);
                } else {
                    restTimer = 40 + random.nextInt(40);
                    setLoopClip(Clip.LIE);
                }
            }
            case RISE -> {
                posture = Posture.STANDING;
                setLoopClip(Clip.IDLE);
            }
            default -> {
                if (posture == Posture.STANDING) {
                    setLoopClip(Clip.IDLE);
                }
            }
        }
    }

    private void tickRestingPosture() {
        boolean urgentWake = getTarget() != null && getTarget().isAlive();
        if (urgentWake) {
            requestStandUp(true);
            return;
        }

        if (restTimer > 0) {
            restTimer--;
        }

        switch (posture) {
            case SITTING -> {
                setLoopClip(Clip.SIT);
                if (restTimer <= 0) {
                    playClip(Clip.SIT_TO_STAND);
                }
            }
            case LYING -> {
                setLoopClip(Clip.LIE);
                if (restTimer <= 0) {
                    if (pendingSleep || isNightTime()) {
                        playClip(Clip.DOZE);
                    } else {
                        playClip(Clip.RISE);
                    }
                }
            }
            case SLEEPING -> {
                setLoopClip(Clip.SLEEP);
                if (restTimer <= 0 && !isNightTime()) {
                    pendingWakeToStand = false;
                    playClip(Clip.WAKE);
                }
            }
            default -> posture = Posture.STANDING;
        }
    }

    private void requestStandUp(boolean urgent) {
        pendingSleep = false;
        switch (posture) {
            case SITTING -> playClip(Clip.SIT_TO_STAND);
            case LYING -> playClip(Clip.RISE);
            case SLEEPING -> {
                pendingWakeToStand = urgent;
                playClip(Clip.WAKE);
            }
            default -> {}
        }
    }

    private void tickIdleAmbient() {
        if (getTarget() != null) {
            return;
        }
        if (ambientCooldown > 0) {
            ambientCooldown--;
            return;
        }
        ambientCooldown = 120 + random.nextInt(140);

        // Nuzzle a nearby player or Simba
        LivingEntity friendly = findNearbyFriendlyForNuzzle();
        if (friendly != null) {
            getLookControl().setLookAt(friendly, 30.0F, 30.0F);
            playClip(Clip.NUZZLE);
            level().playSound(
                            null,
                            blockPosition(),
                            ModSoundEvents.LION_AMBIENT.get(),
                            SoundSource.NEUTRAL,
                            0.8F,
                            0.9F + random.nextFloat() * 0.1F);
            return;
        }

        // Rest & sleep at night
        if (isNightTime()) {
            pendingSleep = true;
            playClip(Clip.LIE_DOWN);
            return;
        }

        int roll = random.nextInt(100);
        if (roll < 25) {
            playClip(Clip.LOOK_AROUND);
        } else if (roll < 45) {
            playClip(Clip.MANE_SHAKE);
        } else if (roll < 70) {
            playClip(Clip.STAND_TO_SIT);
        } else if (roll < 90) {
            pendingSleep = random.nextBoolean();
            playClip(Clip.LIE_DOWN);
        } else {
            playClip(Clip.ROAR);
            level().playSound(
                            null,
                            blockPosition(),
                            ModSoundEvents.LION_ROAR.get(),
                            SoundSource.NEUTRAL,
                            1.4F,
                            0.85F + random.nextFloat() * 0.15F);
        }
    }

    @Nullable
    private LivingEntity findNearbyFriendlyForNuzzle() {
        List<SimbaEntity> simbas =
                level().getEntitiesOfClass(SimbaEntity.class, getBoundingBox().inflate(4.5D), LivingEntity::isAlive);
        if (!simbas.isEmpty()) {
            return simbas.get(0);
        }
        return level().getNearestPlayer(this, 4.0D);
    }

    private boolean isNightTime() {
        long dayTime = level().getDayTime() % 24000L;
        return dayTime >= 13000L && dayTime < 23000L;
    }

    @Override
    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND) {
            return super.mobInteract(player, hand);
        }
        if (!level().isClientSide() && !isDeadOrDying()) {
            if (posture != Posture.STANDING) {
                requestStandUp(true);
            } else if (getTarget() == null && actionTicksRemaining <= 0) {
                getLookControl().setLookAt(player, 30.0F, 30.0F);
                playClip(Clip.NUZZLE);
                level().playSound(
                                null,
                                blockPosition(),
                                ModSoundEvents.LION_AMBIENT.get(),
                                SoundSource.NEUTRAL,
                                0.85F,
                                0.9F + random.nextFloat() * 0.1F);
            }
        }
        return InteractionResult.sidedSuccess(level().isClientSide());
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        boolean damaged = super.hurt(source, amount);
        if (damaged && !level().isClientSide() && !isDeadOrDying()) {
            posture = Posture.STANDING;
            pendingSleep = false;
            pendingWakeToStand = false;
            pendingAttackTick = -1;
            pendingAttackTarget = null;
            playClip(Clip.HURT);
        }
        return damaged;
    }

    @Override
    public void die(@NotNull DamageSource source) {
        if (!level().isClientSide()) {
            pendingAttackTick = -1;
            pendingAttackTarget = null;
            playClip(Clip.DEATH);
        }
        super.die(source);
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime >= Clip.DEATH.ticks && !this.level().isClientSide() && !this.isRemoved()) {
            this.level().broadcastEntityEvent(this, EntityEvent.POOF);
            this.remove(Entity.RemovalReason.KILLED);
        }
    }

    private void startMeleeAttack(@NotNull LivingEntity target) {
        Clip attackClip =
                switch (attackIndex % 3) {
                    case 0 -> Clip.SWIPE_RIGHT;
                    case 1 -> Clip.SWIPE_LEFT;
                    default -> Clip.BITE;
                };
        attackIndex++;
        attackCooldown = attackClip.ticks + 4;
        pendingAttackTarget = target;
        pendingAttackTick = (attackClip == Clip.BITE) ? BITE_CONTACT_TICK : SWIPE_CONTACT_TICK;
        playClip(attackClip);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Posture", posture.name());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Posture")) {
            try {
                posture = Posture.valueOf(tag.getString("Posture"));
                switch (posture) {
                    case SITTING -> setLoopClip(Clip.SIT);
                    case LYING -> setLoopClip(Clip.LIE);
                    case SLEEPING -> setLoopClip(Clip.SLEEP);
                    default -> setLoopClip(Clip.IDLE);
                }
            } catch (IllegalArgumentException ignored) {
                posture = Posture.STANDING;
            }
        }
    }

    @Override
    protected @NotNull SoundEvent getAmbientSound() {
        return ModSoundEvents.LION_AMBIENT.get();
    }

    @Override
    protected @NotNull SoundEvent getHurtSound(@NotNull DamageSource source) {
        return ModSoundEvents.LION_ANGRY.get();
    }

    @Override
    protected @NotNull SoundEvent getDeathSound() {
        return ModSoundEvents.LION_DEATH.get();
    }

    private static final class MufasaStrollGoal extends WaterAvoidingRandomStrollGoal {

        private final MufasaEntity mufasa;

        MufasaStrollGoal(MufasaEntity mufasa, double speedModifier) {
            super(mufasa, speedModifier);
            this.mufasa = mufasa;
        }

        @Override
        public boolean canUse() {
            return !mufasa.isMovementLocked() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return !mufasa.isMovementLocked() && super.canContinueToUse();
        }
    }

    private static final class MufasaMeleeAttackGoal extends Goal {

        private final MufasaEntity mufasa;
        private final double speedModifier;
        private int repathTicks = 0;

        MufasaMeleeAttackGoal(MufasaEntity mufasa, double speedModifier) {
            this.mufasa = mufasa;
            this.speedModifier = speedModifier;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = mufasa.getTarget();
            return target != null && target.isAlive();
        }

        @Override
        public boolean canContinueToUse() {
            LivingEntity target = mufasa.getTarget();
            return target != null && target.isAlive();
        }

        @Override
        public void start() {
            repathTicks = 0;
        }

        @Override
        public void stop() {
            mufasa.getNavigation().stop();
        }

        @Override
        public void tick() {
            LivingEntity target = mufasa.getTarget();
            if (target == null) {
                return;
            }
            mufasa.getLookControl().setLookAt(target, 30.0F, 30.0F);
            if (mufasa.isMovementLocked()) {
                mufasa.getNavigation().stop();
                return;
            }

            double distSqr = mufasa.distanceToSqr(target);
            double attackReach = mufasa.getBbWidth() * 1.8D + target.getBbWidth() + 0.6D;
            if (distSqr <= attackReach * attackReach) {
                mufasa.getNavigation().stop();
                if (mufasa.attackCooldown <= 0 && mufasa.actionTicksRemaining <= 0) {
                    mufasa.startMeleeAttack(target);
                }
            } else if (--repathTicks <= 0) {
                repathTicks = 4;
                mufasa.getNavigation().moveTo(target, speedModifier);
            }
        }
    }
}
