package io.github.ron1196.circleofcraft.entity.npc;

import io.github.ron1196.circleofcraft.entity.SarabiEyes;
import io.github.ron1196.circleofcraft.entity.SarabiMotion;
import io.github.ron1196.circleofcraft.entity.hostile.HyenaEntity;
import io.github.ron1196.circleofcraft.entity.hostile.SkeletalHyenaEntity;
import io.github.ron1196.circleofcraft.quest.actions.PrideRockQuestActions;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import io.github.ron1196.circleofcraft.world.terrain.PrideRockLandmark;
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
 * Sarabi — regal lioness queen of the Pride Lands. Uses the full 28-clip GeckoLib motion library
 * with server-synchronized clip state, per-entity {@link SarabiEyes} eyelid swaps, chained
 * rest/sleep transitions, expressive character animations, and contact-synced melee combat.
 */
public class SarabiEntity extends PathfinderMob implements GeoEntity, SarabiMotion {

    public static final String REGISTRY_NAME = "sarabi";

    private static final EntityDataAccessor<Integer> DATA_CLIP =
            SynchedEntityData.defineId(SarabiEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_CLIP_SERIAL =
            SynchedEntityData.defineId(SarabiEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_CLIP_START_TICK =
            SynchedEntityData.defineId(SarabiEntity.class, EntityDataSerializers.INT);

    private static final EntityDataAccessor<Integer> DATA_CEREMONY_CUB =
            SynchedEntityData.defineId(SarabiEntity.class, EntityDataSerializers.INT);
    private static final Clip[] CLIPS = Clip.values();
    private static final float MAX_BODY_TURN_PER_TICK = 14.0F;
    public static final int BITE_CONTACT_TICK = 8;
    public static final int SWIPE_CONTACT_TICK = 9;

    private enum Posture {
        STANDING,
        SITTING,
        LYING,
        SLEEPING
    }

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    @Nullable
    private SarabiEyes eyes;

    private Posture posture = Posture.STANDING;
    private int actionTicksRemaining = 0;
    private int timedLoopTicksRemaining = 0;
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

    public SarabiEntity(EntityType<? extends SarabiEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 85.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.28D)
                .add(Attributes.ATTACK_DAMAGE, 8.0D)
                .add(Attributes.ARMOR, 3.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.35D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override
    protected void defineSynchedData(@NotNull SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_CLIP, Clip.IDLE.ordinal());
        builder.define(DATA_CLIP_SERIAL, 0);
        builder.define(DATA_CLIP_START_TICK, 0);
        builder.define(DATA_CEREMONY_CUB, -1);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new SarabiMeleeAttackGoal(this, 1.35D));
        this.goalSelector.addGoal(2, new SarabiStrollGoal(this, 0.55D));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 10.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(
                2, new NearestAttackableTargetGoal<>(this, Mob.class, 10, true, false, SarabiEntity::isHostileThreat));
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
        SarabiMotion.register(this, controllers);
    }

    @Override
    public @NotNull AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.geoCache;
    }

    private SarabiEyes ensureEyes() {
        if (this.eyes == null) {
            long seed = this.getUUID().getMostSignificantBits() ^ this.getUUID().getLeastSignificantBits();
            this.eyes = new SarabiEyes(seed);
        }
        return this.eyes;
    }

    @Override
    public Clip sarabiClip() {
        int ordinal = this.entityData.get(DATA_CLIP);
        if (ordinal < 0 || ordinal >= CLIPS.length) {
            return Clip.IDLE;
        }
        return CLIPS[ordinal];
    }

    @Override
    public int sarabiElapsedTicks() {
        int now = (int) this.level().getGameTime();
        return Math.max(0, now - this.entityData.get(DATA_CLIP_START_TICK));
    }

    @Override
    public int sarabiClipSerial() {
        return this.entityData.get(DATA_CLIP_SERIAL);
    }

    @Override
    public String sarabiEyeTexture() {
        return ensureEyes().texture();
    }

    /**
     * Synchronizes a new animation clip to all tracking clients, incrementing the clip serial so
     * repeated one-shot animations cleanly restart from frame 0.
     */
    public void playClip(@NotNull Clip clip) {
        this.timedLoopTicksRemaining = 0;
        this.entityData.set(DATA_CLIP, clip.ordinal());
        this.entityData.set(DATA_CLIP_SERIAL, this.entityData.get(DATA_CLIP_SERIAL) + 1);
        this.entityData.set(DATA_CLIP_START_TICK, (int) this.level().getGameTime());
        if (!clip.repeats) {
            this.actionTicksRemaining = clip.ticks;
        } else {
            this.actionTicksRemaining = 0;
        }
    }

    /**
     * Plays a looping character behavior clip (such as {@link Clip#REGAL_STANCE} or
     * {@link Clip#TALKING}) for a bounded number of ticks before returning to idle.
     */
    public void playTimedLoopClip(@NotNull Clip clip, int durationTicks) {
        this.actionTicksRemaining = 0;
        this.timedLoopTicksRemaining = Math.max(1, durationTicks);
        this.entityData.set(DATA_CLIP, clip.ordinal());
        this.entityData.set(DATA_CLIP_SERIAL, this.entityData.get(DATA_CLIP_SERIAL) + 1);
        this.entityData.set(DATA_CLIP_START_TICK, (int) this.level().getGameTime());
    }

    private void setLoopClip(@NotNull Clip clip) {
        if (sarabiClip() != clip) {
            this.entityData.set(DATA_CLIP, clip.ordinal());
            this.entityData.set(DATA_CLIP_START_TICK, (int) this.level().getGameTime());
        }
    }

    public boolean isMovementLocked() {
        if (isDeadOrDying()) {
            return true;
        }
        if (this.posture != Posture.STANDING) {
            return true;
        }
        Clip clip = sarabiClip();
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
                    LOOK_AROUND,
                    ROAR,
                    GROWL,
                    REGAL_STANCE,
                    PROTECTIVE_STANCE,
                    NUZZLE,
                    GROOMING,
                    SORROW,
                    DEFIANCE,
                    TALKING,
                    DEATH -> true;
            default -> false;
        };
    }

    @Override
    public void tick() {
        super.tick();
        ensureEyes().tick(sarabiClip().shortName, sarabiElapsedTicks());
    }

    @Override
    protected float tickHeadTurn(float yaw, float movement) {
        float previousBodyYaw = this.yBodyRot;
        float animationMovement = super.tickHeadTurn(yaw, movement);
        if (this.level().isClientSide() && !isDeadOrDying()) {
            this.yBodyRot = Mth.approachDegrees(previousBodyYaw, this.yBodyRot, MAX_BODY_TURN_PER_TICK);
        }
        return animationMovement;
    }

    public boolean isPrideRockQueen() {
        return isAlive()
                && getTags().contains(PrideRockQuestActions.PRIDE_SARABI_TAG)
                && getTags().contains(PrideRockQuestActions.PRIDE_RESIDENT_TAG);
    }

    public void watchCeremonyCub(@Nullable SimbaEntity cub) {
        entityData.set(DATA_CEREMONY_CUB, cub == null ? -1 : cub.getId());
        if (cub == null && sarabiClip() == Clip.NUZZLE) playClip(Clip.IDLE);
    }

    public @Nullable SimbaEntity ceremonyCub() {
        int id = entityData.get(DATA_CEREMONY_CUB);
        return id >= 0 && level().getEntity(id) instanceof SimbaEntity cub && cub.isAlive() && cub.isBaby()
                ? cub
                : null;
    }

    public void prepareForCeremony() {
        getNavigation().stop();
        pendingAttackTick = -1;
        pendingAttackTarget = null;
        pendingSleep = false;
        pendingWakeToStand = false;
        if (posture == Posture.STANDING) playClip(Clip.IDLE);
        else requestStandUp(true);
    }

    public boolean isStandingForCeremony() {
        return posture == Posture.STANDING;
    }

    @Override
    public boolean isEffectiveAi() {
        return super.isEffectiveAi() && !PrideRockQuestActions.isStaging(this);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.level().isClientSide()) {
            return;
        }
        if (isDeadOrDying()) {
            if (sarabiClip() != Clip.DEATH) {
                playClip(Clip.DEATH);
            }
            return;
        }

        if (this.attackCooldown > 0) {
            this.attackCooldown--;
        }

        if (PrideRockQuestActions.isStaging(this)) {
            // The ceremony clock owns the full cheek sweep, including the return to standing.
            if (sarabiClip() == Clip.NUZZLE && ceremonyCub() != null) return;
            if (!isStandingForCeremony()) tickAnimationStateMachine();
            else setLoopClip(PrideRockQuestActions.isWalkingToMark(this) ? Clip.WALK : Clip.REGAL_STANCE);
            return;
        }
        if (tickCount % 100 == 0
                && isPrideRockQueen()
                && getTarget() == null
                && blockPosition().distSqr(PrideRockLandmark.DEN_HEART)
                        > (double) PrideRockLandmark.RESIDENT_LEASH_RADIUS * PrideRockLandmark.RESIDENT_LEASH_RADIUS) {
            var home = PrideRockLandmark.DEN_MOUTH;
            getNavigation().moveTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5, 0.9);
        }
        tickPendingAttack();
        tickTargetAcquisition();
        tickAnimationStateMachine();
    }

    private void tickPendingAttack() {
        if (this.pendingAttackTick < 0) {
            return;
        }
        int elapsed = sarabiElapsedTicks();
        if (elapsed >= this.pendingAttackTick) {
            LivingEntity target = this.pendingAttackTarget;
            this.pendingAttackTick = -1;
            this.pendingAttackTarget = null;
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
        if (!hasTarget) {
            this.hadTarget = false;
            return;
        }
        if (!this.hadTarget) {
            this.timedLoopTicksRemaining = 0;
            if (this.posture != Posture.STANDING) {
                requestStandUp(true);
                this.hadTarget = true;
            } else if (isInWater()) {
                this.hadTarget = true;
            } else if (this.actionTicksRemaining <= 0 && onGround()) {
                getLookControl().setLookAt(target, 30.0F, 30.0F);
                if (target instanceof ScarEntity || target instanceof ZiraEntity) {
                    playClip(Clip.DEFIANCE);
                    this.level()
                            .playSound(
                                    null,
                                    blockPosition(),
                                    ModSoundEvents.LION_ANGRY.get(),
                                    SoundSource.NEUTRAL,
                                    1.3F,
                                    1.05F + this.random.nextFloat() * 0.12F);
                } else if (hasNearbyPrideMember(8.0D)) {
                    playClip(Clip.PROTECTIVE_STANCE);
                    this.level()
                            .playSound(
                                    null,
                                    blockPosition(),
                                    ModSoundEvents.LION_ANGRY.get(),
                                    SoundSource.NEUTRAL,
                                    1.25F,
                                    1.05F + this.random.nextFloat() * 0.12F);
                } else if (this.nextAggroRoar) {
                    playClip(Clip.ROAR);
                    this.level()
                            .playSound(
                                    null,
                                    blockPosition(),
                                    ModSoundEvents.LION_ROAR.get(),
                                    SoundSource.NEUTRAL,
                                    1.5F,
                                    1.05F + this.random.nextFloat() * 0.12F);
                    this.nextAggroRoar = false;
                } else {
                    playClip(Clip.GROWL);
                    this.level()
                            .playSound(
                                    null,
                                    blockPosition(),
                                    ModSoundEvents.LION_ANGRY.get(),
                                    SoundSource.NEUTRAL,
                                    1.2F,
                                    1.05F + this.random.nextFloat() * 0.12F);
                    this.nextAggroRoar = true;
                }
                this.hadTarget = true;
            }
        }
    }

    private void tickAnimationStateMachine() {
        // Swimming resets resting posture and falls back to locomotion
        if (isInWater()) {
            if (this.posture != Posture.STANDING) {
                this.posture = Posture.STANDING;
                this.pendingSleep = false;
                this.pendingWakeToStand = false;
            }
            this.timedLoopTicksRemaining = 0;
            if (sarabiClip() == Clip.HURT && this.actionTicksRemaining > 0) {
                this.actionTicksRemaining--;
            } else {
                this.actionTicksRemaining = 0;
                double waterSpeed = Math.hypot(getX() - this.xo, getZ() - this.zo);
                setLoopClip(waterSpeed > 0.008D ? Clip.WALK : Clip.IDLE);
            }
            return;
        }

        // Advance active one-shot / transition clips
        if (this.actionTicksRemaining > 0) {
            this.actionTicksRemaining--;
            if (isMovementLocked()) {
                getNavigation().stop();
            }
            if (this.actionTicksRemaining == 0) {
                onOneShotClipFinished(sarabiClip());
            }
            return;
        }

        // Advance bounded looping expressions (regal_stance, talking)
        if (this.timedLoopTicksRemaining > 0) {
            if (getTarget() != null && getTarget().isAlive()) {
                this.timedLoopTicksRemaining = 0;
            } else {
                getNavigation().stop();
                this.timedLoopTicksRemaining--;
                if (this.timedLoopTicksRemaining == 0) {
                    setLoopClip(Clip.IDLE);
                }
                return;
            }
        }

        // Handle resting postures
        if (this.posture != Posture.STANDING) {
            getNavigation().stop();
            tickRestingPosture();
            return;
        }

        // Standing locomotion: run / walk / idle
        double horizSpeed = Math.hypot(getX() - this.xo, getZ() - this.zo);
        boolean chasing = getTarget() != null && getTarget().isAlive();
        if (horizSpeed > 0.105D || (chasing && horizSpeed > 0.08D)) {
            setLoopClip(Clip.RUN);
            this.ambientCooldown = Math.max(this.ambientCooldown, 60);
        } else if (horizSpeed > 0.008D) {
            setLoopClip(Clip.WALK);
            this.ambientCooldown = Math.max(this.ambientCooldown, 60);
        } else {
            setLoopClip(Clip.IDLE);
            tickIdleAmbient();
        }
    }

    private void onOneShotClipFinished(@NotNull Clip finished) {
        switch (finished) {
            case STAND_TO_SIT -> {
                this.posture = Posture.SITTING;
                this.restTimer = 140 + this.random.nextInt(120);
                setLoopClip(Clip.SIT);
            }
            case SIT_TO_STAND -> {
                this.posture = Posture.STANDING;
                setLoopClip(Clip.IDLE);
            }
            case LIE_DOWN -> {
                this.posture = Posture.LYING;
                this.restTimer = this.pendingSleep ? (40 + this.random.nextInt(40)) : (120 + this.random.nextInt(100));
                setLoopClip(Clip.LIE);
            }
            case DOZE -> {
                this.posture = Posture.SLEEPING;
                this.pendingSleep = false;
                this.restTimer = 180 + this.random.nextInt(200);
                setLoopClip(Clip.SLEEP);
            }
            case WAKE -> {
                this.posture = Posture.LYING;
                if (this.pendingWakeToStand) {
                    this.pendingWakeToStand = false;
                    playClip(Clip.RISE);
                } else {
                    this.restTimer = 40 + this.random.nextInt(40);
                    setLoopClip(Clip.LIE);
                }
            }
            case RISE -> {
                this.posture = Posture.STANDING;
                setLoopClip(Clip.IDLE);
            }
            default -> {
                if (this.posture == Posture.STANDING) {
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

        if (this.restTimer > 0) {
            this.restTimer--;
        }

        switch (this.posture) {
            case SITTING -> {
                setLoopClip(Clip.SIT);
                if (this.restTimer <= 0) {
                    playClip(Clip.SIT_TO_STAND);
                }
            }
            case LYING -> {
                setLoopClip(Clip.LIE);
                if (this.restTimer <= 0) {
                    if (this.pendingSleep || isNightTime()) {
                        playClip(Clip.DOZE);
                    } else {
                        playClip(Clip.RISE);
                    }
                }
            }
            case SLEEPING -> {
                setLoopClip(Clip.SLEEP);
                if (this.restTimer <= 0 && !isNightTime()) {
                    this.pendingWakeToStand = false;
                    playClip(Clip.WAKE);
                }
            }
            default -> this.posture = Posture.STANDING;
        }
    }

    private void requestStandUp(boolean urgent) {
        this.pendingSleep = false;
        switch (this.posture) {
            case SITTING -> playClip(Clip.SIT_TO_STAND);
            case LYING -> playClip(Clip.RISE);
            case SLEEPING -> {
                this.pendingWakeToStand = urgent;
                playClip(Clip.WAKE);
            }
            default -> {}
        }
    }

    private void tickIdleAmbient() {
        if (getTarget() != null) {
            return;
        }
        if (this.ambientCooldown > 0) {
            this.ambientCooldown--;
            return;
        }
        this.ambientCooldown = 120 + this.random.nextInt(140);

        // Nuzzle nearby Mufasa, Simba, or player
        LivingEntity friendly = findNearbyFriendlyForNuzzle();
        if (friendly != null) {
            startNuzzleToward(friendly);
            return;
        }

        // Rest & sleep at night
        if (isNightTime()) {
            this.pendingSleep = true;
            playClip(Clip.LIE_DOWN);
            return;
        }

        // Quiet sorrow during rain
        if (this.level().isRaining() && this.random.nextInt(4) == 0) {
            playClip(Clip.SORROW);
            return;
        }

        int roll = this.random.nextInt(100);
        if (roll < 15) {
            playClip(Clip.LOOK_AROUND);
        } else if (roll < 27) {
            playClip(Clip.EAR_TWITCH);
        } else if (roll < 42) {
            playClip(Clip.GROOMING);
        } else if (roll < 56) {
            playTimedLoopClip(Clip.REGAL_STANCE, Clip.REGAL_STANCE.ticks);
        } else if (roll < 72) {
            playClip(Clip.STAND_TO_SIT);
        } else if (roll < 86) {
            this.pendingSleep = this.random.nextBoolean();
            playClip(Clip.LIE_DOWN);
        } else if (roll < 92) {
            playClip(Clip.SORROW);
        } else if (roll < 96) {
            playClip(Clip.BLINK);
        } else {
            playClip(Clip.ROAR);
            this.level()
                    .playSound(
                            null,
                            blockPosition(),
                            ModSoundEvents.LION_ROAR.get(),
                            SoundSource.NEUTRAL,
                            1.25F,
                            1.05F + this.random.nextFloat() * 0.12F);
        }
    }

    private void startNuzzleToward(@NotNull LivingEntity partner) {
        // Nuzzle sweeps Sarabi's cheek toward a partner on her right; offset body yaw slightly left
        // of the partner direction while looking toward them so the sweep aligns naturally.
        double dx = partner.getX() - this.getX();
        double dz = partner.getZ() - this.getZ();
        float yawToPartner = (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90.0F;
        this.yBodyRot = yawToPartner - 35.0F;
        getLookControl().setLookAt(partner, 30.0F, 30.0F);
        playClip(Clip.NUZZLE);
        this.level()
                .playSound(
                        null,
                        blockPosition(),
                        ModSoundEvents.LION_AMBIENT.get(),
                        SoundSource.NEUTRAL,
                        0.8F,
                        1.05F + this.random.nextFloat() * 0.12F);
    }

    private boolean hasNearbyPrideMember(double radius) {
        if (!this.level()
                .getEntitiesOfClass(SimbaEntity.class, getBoundingBox().inflate(radius), LivingEntity::isAlive)
                .isEmpty()) {
            return true;
        }
        if (!this.level()
                .getEntitiesOfClass(MufasaEntity.class, getBoundingBox().inflate(radius), LivingEntity::isAlive)
                .isEmpty()) {
            return true;
        }
        return this.level().getNearestPlayer(this, radius) != null;
    }

    @Nullable
    private LivingEntity findNearbyFriendlyForNuzzle() {
        List<MufasaEntity> mufasas = this.level()
                .getEntitiesOfClass(MufasaEntity.class, getBoundingBox().inflate(4.5D), LivingEntity::isAlive);
        if (!mufasas.isEmpty()) {
            return mufasas.get(0);
        }
        List<SimbaEntity> simbas = this.level()
                .getEntitiesOfClass(SimbaEntity.class, getBoundingBox().inflate(4.5D), LivingEntity::isAlive);
        if (!simbas.isEmpty()) {
            return simbas.get(0);
        }
        return this.level().getNearestPlayer(this, 4.0D);
    }

    private boolean isNightTime() {
        long dayTime = this.level().getDayTime() % 24000L;
        return dayTime >= 13000L && dayTime < 23000L;
    }

    @Override
    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND) {
            return super.mobInteract(player, hand);
        }
        if (!this.level().isClientSide() && !isDeadOrDying()) {
            if (this.posture != Posture.STANDING) {
                requestStandUp(true);
            } else if (getTarget() == null && this.actionTicksRemaining <= 0) {
                if (player.isShiftKeyDown()) {
                    startNuzzleToward(player);
                } else {
                    getLookControl().setLookAt(player, 30.0F, 30.0F);
                    playTimedLoopClip(Clip.TALKING, Clip.TALKING.ticks);
                    this.level()
                            .playSound(
                                    null,
                                    blockPosition(),
                                    ModSoundEvents.LION_AMBIENT.get(),
                                    SoundSource.NEUTRAL,
                                    0.85F,
                                    1.05F + this.random.nextFloat() * 0.12F);
                }
            }
        }
        return InteractionResult.sidedSuccess(this.level().isClientSide());
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        boolean damaged = super.hurt(source, amount);
        if (damaged && !this.level().isClientSide() && !isDeadOrDying()) {
            this.posture = Posture.STANDING;
            this.pendingSleep = false;
            this.pendingWakeToStand = false;
            this.timedLoopTicksRemaining = 0;
            this.pendingAttackTick = -1;
            this.pendingAttackTarget = null;
            playClip(Clip.HURT);
        }
        return damaged;
    }

    @Override
    public void die(@NotNull DamageSource source) {
        if (!this.level().isClientSide()) {
            this.timedLoopTicksRemaining = 0;
            this.pendingAttackTick = -1;
            this.pendingAttackTarget = null;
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
        Clip attackClip = (this.attackIndex % 2 == 0) ? Clip.SWIPE_RIGHT : Clip.BITE;
        this.attackIndex++;
        this.attackCooldown = attackClip.ticks + 4;
        this.pendingAttackTarget = target;
        this.pendingAttackTick = (attackClip == Clip.BITE) ? BITE_CONTACT_TICK : SWIPE_CONTACT_TICK;
        playClip(attackClip);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Posture", this.posture.name());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Posture")) {
            try {
                this.posture = Posture.valueOf(tag.getString("Posture"));
                switch (this.posture) {
                    case SITTING -> setLoopClip(Clip.SIT);
                    case LYING -> setLoopClip(Clip.LIE);
                    case SLEEPING -> setLoopClip(Clip.SLEEP);
                    default -> setLoopClip(Clip.IDLE);
                }
            } catch (IllegalArgumentException ignored) {
                this.posture = Posture.STANDING;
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

    @Override
    public float getVoicePitch() {
        return super.getVoicePitch() * 1.12F;
    }

    private static final class SarabiStrollGoal extends WaterAvoidingRandomStrollGoal {

        private final SarabiEntity sarabi;

        SarabiStrollGoal(SarabiEntity sarabi, double speedModifier) {
            super(sarabi, speedModifier);
            this.sarabi = sarabi;
        }

        @Override
        public boolean canUse() {
            return !this.sarabi.isMovementLocked() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return !this.sarabi.isMovementLocked() && super.canContinueToUse();
        }
    }

    private static final class SarabiMeleeAttackGoal extends Goal {

        private final SarabiEntity sarabi;
        private final double speedModifier;
        private int repathTicks = 0;

        SarabiMeleeAttackGoal(SarabiEntity sarabi, double speedModifier) {
            this.sarabi = sarabi;
            this.speedModifier = speedModifier;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = this.sarabi.getTarget();
            return target != null && target.isAlive();
        }

        @Override
        public boolean canContinueToUse() {
            LivingEntity target = this.sarabi.getTarget();
            return target != null && target.isAlive();
        }

        @Override
        public void start() {
            this.repathTicks = 0;
        }

        @Override
        public void stop() {
            this.sarabi.getNavigation().stop();
        }

        @Override
        public void tick() {
            LivingEntity target = this.sarabi.getTarget();
            if (target == null) {
                return;
            }
            this.sarabi.getLookControl().setLookAt(target, 30.0F, 30.0F);
            if (this.sarabi.isMovementLocked()) {
                this.sarabi.getNavigation().stop();
                return;
            }

            double distSqr = this.sarabi.distanceToSqr(target);
            double attackReach = this.sarabi.getBbWidth() * 1.8D + target.getBbWidth() + 0.6D;
            if (distSqr <= attackReach * attackReach) {
                this.sarabi.getNavigation().stop();
                if (this.sarabi.attackCooldown <= 0 && this.sarabi.actionTicksRemaining <= 0) {
                    this.sarabi.startMeleeAttack(target);
                }
            } else if (--this.repathTicks <= 0) {
                this.repathTicks = 4;
                this.sarabi.getNavigation().moveTo(target, this.speedModifier);
            }
        }
    }
}
