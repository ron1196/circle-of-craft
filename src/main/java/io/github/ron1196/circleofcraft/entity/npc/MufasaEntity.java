package io.github.ron1196.circleofcraft.entity.npc;

import io.github.ron1196.circleofcraft.data.ModCriteriaTriggers;
import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.entity.MufasaMotion;
import io.github.ron1196.circleofcraft.entity.hostile.HyenaEntity;
import io.github.ron1196.circleofcraft.entity.hostile.SkeletalHyenaEntity;
import io.github.ron1196.circleofcraft.item.QuestBookItem;
import io.github.ron1196.circleofcraft.quest.CharacterSpeech;
import io.github.ron1196.circleofcraft.quest.NpcInteraction;
import io.github.ron1196.circleofcraft.quest.ZazuScouting;
import io.github.ron1196.circleofcraft.quest.actions.PrideRockQuestActions;
import io.github.ron1196.circleofcraft.quest.questline.PrideRockQuestline;
import io.github.ron1196.circleofcraft.quest.stage.QuestTrigger;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import io.github.ron1196.circleofcraft.util.ChatHelper;
import io.github.ron1196.circleofcraft.world.dimension.Dimensions;
import io.github.ron1196.circleofcraft.world.terrain.PrideRockLandmark;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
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
    @Override
    public boolean isEffectiveAi() {
        return super.isEffectiveAi() && !PrideRockQuestActions.isStaging(this);
    }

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
    private boolean prideRockKing = false;
    private int talkCooldown = 0;
    private int scheduleCheckTicks = 0;
    private long terraceUntil;

    public void returnToTerrace() {
        standForCeremony();
        // Allow time for the walk and a brief rest before resuming the daytime lookout.
        terraceUntil = level().getGameTime() + 20 * 90;
    }

    private int questCheckTicks = 0;

    public MufasaEntity(EntityType<? extends MufasaEntity> type, Level level) {
        super(type, level);
    }

    public boolean isPrideRockKing() {
        return prideRockKing;
    }

    public void setPrideRockKing(boolean king) {
        this.prideRockKing = king;
        if (king && !hasCustomName()) {
            setCustomName(Component.literal("Mufasa"));
        }
    }

    /** Stands Mufasa upright immediately in a proud ceremonial pose facing out over the savannah. */
    public void standForCeremony() {
        posture = Posture.STANDING;
        pendingSleep = false;
        pendingWakeToStand = false;
        actionTicksRemaining = 0;
        getNavigation().stop();
        setLoopClip(Clip.IDLE);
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
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 10.0F) {
            @Override
            public boolean canUse() {
                if (PrideRockQuestActions.isCeremonyActive()) {
                    return false;
                }
                // While scouting from the cliff edge, keep facing out over the savannah unless a player is very close
                if (MufasaEntity.this.isHoldingCliffWatch()) {
                    Player nearest = MufasaEntity.this.level().getNearestPlayer(MufasaEntity.this, 4.5D);
                    return nearest != null && super.canUse();
                }
                return super.canUse();
            }
        });
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this) {
            @Override
            public boolean canUse() {
                return !PrideRockQuestActions.isCeremonyActive()
                        && !MufasaEntity.this.isHoldingCliffWatch()
                        && super.canUse();
            }
        });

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
        if (talkCooldown > 0) {
            talkCooldown--;
        }

        if (prideRockKing && level() instanceof ServerLevel serverLevel) {
            tickPrideRockCourt(serverLevel);
        }

        tickPendingAttack();
        tickTargetAcquisition();
        tickAnimationStateMachine();
    }

    private void tickPrideRockCourt(@NotNull ServerLevel serverLevel) {
        if (getTarget() == null && tickCount % 40 == 0 && getHealth() < getMaxHealth()) {
            heal(1.0F);
        }

        if (++questCheckTicks >= 100) {
            questCheckTicks = 0;
            PrideRockQuestline.Stage stage = WorldData.get(serverLevel)
                    .getQuestManager()
                    .getStage(PrideRockQuestline.QUEST_ID, PrideRockQuestline.Stage.class);
            PrideRockQuestActions.ensureWorldState(serverLevel, stage);
        }

        if (serverLevel.dimension() != Dimensions.PRIDE_LANDS_LEVEL) {
            return;
        }
        if (PrideRockQuestActions.isCeremonyActive() || PrideRockQuestActions.isStaging(this)) {
            return;
        }
        if (++scheduleCheckTicks < 40) {
            return;
        }
        scheduleCheckTicks = 0;

        WorldData worldData = WorldData.get(serverLevel);
        PrideRockQuestline.Stage stage =
                worldData.getQuestManager().getStage(PrideRockQuestline.QUEST_ID, PrideRockQuestline.Stage.class);
        boolean raidActive = stage == PrideRockQuestline.Stage.DEFEND_PRIDE_ROCK || worldData.isNightChallengeActive();
        boolean ceremonyReady =
                stage == PrideRockQuestline.Stage.SUNRISE_LESSON || stage == PrideRockQuestline.Stage.DAWN_CEREMONY;
        BlockPos desiredPost = PrideRockLandmark.mufasaPost(serverLevel.getDayTime(), raidActive, ceremonyReady);

        if (!raidActive
                && !ceremonyReady
                && desiredPost.equals(PrideRockLandmark.PROMONTORY_OVERLOOK)
                && serverLevel.getGameTime() < terraceUntil) {
            desiredPost = PrideRockLandmark.NORTH_TERRACE;
        }

        // Keep Mufasa anchored to Pride Rock if knocked far away or off the cliff
        double centerDistSq = blockPosition().distSqr(PrideRockLandmark.DEN_HEART);
        boolean wanderedTooFar =
                centerDistSq > (double) PrideRockLandmark.KING_LEASH_RADIUS * PrideRockLandmark.KING_LEASH_RADIUS;
        boolean fellOffCliff = !raidActive && getY() < PrideRockLandmark.DEN_FLOOR_Y - 14;
        if (wanderedTooFar || (fellOffCliff && getTarget() == null)) {
            BlockPos safe = raidActive ? PrideRockLandmark.SOUTH_PATH_TOP : PrideRockLandmark.DEN_MOUTH;
            moveTo(safe.getX() + 0.5D, safe.getY(), safe.getZ() + 0.5D, -90.0F, 0.0F);
            getNavigation().stop();
            return;
        }

        if (getTarget() != null && getTarget().isAlive()) {
            return;
        }

        double postDistSq = blockPosition().distSqr(desiredPost);
        boolean onCliffWatch = desiredPost.equals(PrideRockLandmark.PROMONTORY_OVERLOOK);
        double maxDriftSq = onCliffWatch ? 12.25D : 36.0D;

        if (postDistSq > maxDriftSq) {
            if (posture != Posture.STANDING) {
                requestStandUp(true);
            } else if (!isMovementLocked()) {
                getNavigation().moveTo(desiredPost.getX() + 0.5D, desiredPost.getY(), desiredPost.getZ() + 0.5D, 0.7D);
            }
        } else if (onCliffWatch) {
            // Scout east out over the Pride Lands savannah from the edge of the cliff
            if (posture == Posture.STANDING || posture == Posture.SITTING) {
                getLookControl().setLookAt(getX() + 24.0D, getEyeY() - 1.5D, getZ(), 20.0F, 20.0F);
                yBodyRot = Mth.approachDegrees(yBodyRot, -90.0F, 25.0F);
            }
        }
    }

    /** Cleanly stands from any resting posture, faces east over the Pride Lands, and plays a ceremonial roar. */
    public void performCeremonialRoar() {
        this.posture = Posture.STANDING;
        this.pendingSleep = false;
        this.pendingWakeToStand = false;
        this.getNavigation().stop();
        this.setYRot(-90.0F);
        this.yBodyRot = -90.0F;
        this.setYHeadRot(-90.0F);
        this.getLookControl().setLookAt(getX() + 24.0D, getEyeY(), getZ(), 90.0F, 30.0F);
        playClip(Clip.ROAR);
    }

    /** True when this Mufasa is currently holding his daytime cliff-edge overlook post. */
    boolean isHoldingCliffWatch() {
        if (!prideRockKing || level().dimension() != Dimensions.PRIDE_LANDS_LEVEL || getTarget() != null) {
            return false;
        }
        return !isNightTime() && blockPosition().distSqr(PrideRockLandmark.PROMONTORY_OVERLOOK) <= 20.0D;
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

        if (PrideRockQuestActions.isStaging(this)) {
            setLoopClip(PrideRockQuestActions.isWalkingToMark(this) ? Clip.WALK : Clip.IDLE);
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
        if (getTarget() != null || PrideRockQuestActions.isCeremonyActive()) {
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

        // Rest & sleep at night (court Mufasa only sleeps once back inside the Royal Den)
        if (isNightTime()) {
            if (!prideRockKing || blockPosition().distSqr(PrideRockLandmark.ROYAL_SHELF) <= 36.0D) {
                pendingSleep = true;
                playClip(Clip.LIE_DOWN);
            }
            return;
        }

        // On the cliff edge by day: strongly favor sitting & scouting the realm, looking around, or roaring
        if (isHoldingCliffWatch()) {
            getLookControl().setLookAt(getX() + 24.0D, getEyeY() - 1.5D, getZ(), 30.0F, 30.0F);
            int cliffRoll = random.nextInt(100);
            if (cliffRoll < 50) {
                playClip(Clip.STAND_TO_SIT);
            } else if (cliffRoll < 72) {
                playClip(Clip.LOOK_AROUND);
            } else if (cliffRoll < 86) {
                playClip(Clip.MANE_SHAKE);
            } else {
                playClip(Clip.ROAR);
                level().playSound(
                                null,
                                blockPosition(),
                                ModSoundEvents.LION_ROAR.get(),
                                SoundSource.NEUTRAL,
                                1.6F,
                                0.85F + random.nextFloat() * 0.12F);
            }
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
        NpcInteraction ctx = NpcInteraction.tryCreate(player);
        if (ctx == null) {
            return InteractionResult.SUCCESS;
        }
        if (isDeadOrDying() || talkCooldown > 0) {
            return InteractionResult.SUCCESS;
        }
        talkCooldown = 30;

        if (posture != Posture.STANDING) {
            requestStandUp(true);
        }
        getLookControl().setLookAt(player, 30.0F, 30.0F);

        QuestBookItem.giveFirstCopy(ctx.serverPlayer());
        ModCriteriaTriggers.MEET_MUFASA.trigger(ctx.serverPlayer());

        PrideRockQuestline.Stage stage = ctx.stage(PrideRockQuestline.QUEST_ID, PrideRockQuestline.Stage.class);

        // Allow completing the Sunrise Lesson or Dawn Ceremony by speaking with Mufasa at dawn
        if (PrideRockLandmark.isDawnTime(ctx.serverLevel().getDayTime())) {
            if (stage == PrideRockQuestline.Stage.SUNRISE_LESSON
                    && ctx.quests()
                            .tryAdvance(
                                    PrideRockQuestline.QUEST_ID,
                                    ctx.serverPlayer(),
                                    QuestTrigger.PRIDE_ROCK_SUNRISE_LESSON)) {
                ctx.syncPlayerData();
                return InteractionResult.SUCCESS;
            }
            if (stage == PrideRockQuestline.Stage.DAWN_CEREMONY
                    && ctx.quests()
                            .tryAdvance(
                                    PrideRockQuestline.QUEST_ID,
                                    ctx.serverPlayer(),
                                    QuestTrigger.PRIDE_ROCK_DAWN_CEREMONY)) {
                ctx.syncPlayerData();
                return InteractionResult.SUCCESS;
            }
        }

        // Standard claim-then-advance quest path (MEET_MUFASA, REPORT_TO_MUFASA, PREPARE_ROYAL_FEAST, reward claims)
        if (ctx.tryClaimOrAdvance(
                PrideRockQuestline.QUEST_ID,
                PrideRockQuestline.Stage.class,
                QuestTrigger.MUFASA_TALK,
                s -> {
                    playClip(Clip.NUZZLE);
                    ChatHelper.sendNpcMessage(
                            player,
                            "Mufasa",
                            "You stood with the Pride when it mattered most. Take the King's Horn — may its roar guard you across the lands.");
                },
                newStage -> sendStageDialogue(player, newStage))) {
            return InteractionResult.SUCCESS;
        }

        // Repeatable post-quest hyena bone bounty (8 Hyena Bones -> Royal gifts + Pride's Blessing)
        if (stage == PrideRockQuestline.Stage.COMPLETE
                && PrideRockQuestActions.tryMufasaBoneBounty(ctx.serverPlayer())) {
            playClip(Clip.ROAR);
            return InteractionResult.SUCCESS;
        }

        // Contextual dialogue based on current Pride Rock quest stage
        sendContextualDialogue(player, ctx, stage);
        return InteractionResult.SUCCESS;
    }

    private void sendStageDialogue(@NotNull Player player, @NotNull PrideRockQuestline.Stage newStage) {
        if (newStage == PrideRockQuestline.Stage.SUNRISE_LESSON) {
            playClip(Clip.ROAR);
            level().playSound(null, blockPosition(), ModSoundEvents.LION_ROAR.get(), SoundSource.NEUTRAL, 1.4F, 0.88F);
            ChatHelper.sendNpcMessage(
                    player,
                    "Mufasa",
                    "Welcome to Pride Rock, traveler. Come stand beside me at the cliff's edge when the morning sun rises — I would show you the kingdom we guard.");
        } else if (newStage == PrideRockQuestline.Stage.SEEK_RAFIKIS_BLESSING) {
            playClip(Clip.INTIMIDATE);
            ChatHelper.sendNpcMessage(
                    player,
                    "Mufasa",
                    "Scouts already probing our foothills... then Shenzi, Banzai, and Ed are rallying inside the Elephant Graveyard. Visit Rafiki at his great baobab tree first — ask for his ancestral blessing before you cross into those shadows.");
        }
    }

    private void sendContextualDialogue(
            @NotNull Player player, @NotNull NpcInteraction ctx, @NotNull PrideRockQuestline.Stage stage) {
        if (getTarget() == null && actionTicksRemaining <= 0) {
            playClip(Clip.NUZZLE);
            level().playSound(
                            null,
                            blockPosition(),
                            ModSoundEvents.LION_AMBIENT.get(),
                            SoundSource.NEUTRAL,
                            0.85F,
                            0.9F + random.nextFloat() * 0.1F);
        }

        boolean isDawn = PrideRockLandmark.isDawnTime(ctx.serverLevel().getDayTime());
        switch (stage) {
            case SUNRISE_LESSON -> ChatHelper.sendNpcMessage(
                    player,
                    "Mufasa",
                    isDawn
                            ? "The golden light is here — step out onto the tip of Pride Rock beside me!"
                            : "Rest in our Royal Den below until sunrise, then stand with me at the edge of Pride Rock as the sun touches the plains.");
            case MORNING_WATCH -> ChatHelper.sendNpcMessage(
                    player,
                    "Mufasa",
                    isDawn
                            ? "The sun is up! Speak with Zazu out on the promontory ledge for his Morning Report."
                            : "Meet Zazu out on the promontory at sunrise. He keeps watch over our borders — and never misses a Morning Report.");
            case CLEAR_FOOTHILL_SCOUTS -> ChatHelper.sendNpcMessage(
                    player,
                    "Mufasa",
                    "Zazu spotted hyena scouts prowling our western foothills. Drive them away from Pride Rock before they learn our paths!");
            case REPORT_TO_MUFASA -> ChatHelper.sendNpcMessage(
                    player,
                    "Mufasa",
                    "You drove the scouts off — speak with me so we may plan our next step against the Graveyard.");
            case SEEK_RAFIKIS_BLESSING -> ChatHelper.sendNpcMessage(
                    player,
                    "Mufasa",
                    "Seek Rafiki at his baobab tree before entering the Elephant Graveyard. His ancestral blessing will guard you in the shadows.");
            case ENTER_GRAVEYARD -> ChatHelper.sendNpcMessage(
                    player,
                    "Mufasa",
                    "With Rafiki's ward upon you, cross into the shadowy Elephant Graveyard. Zazu's Morning Report can always point your way.");
            case DEFEAT_HYENA_TRIO -> {
                int mask = ctx.worldData().getDefeatedHyenaTrioMask();
                String remaining = ZazuScouting.formatRemainingTrio(mask);
                ChatHelper.sendNpcMessage(
                        player,
                        "Mufasa",
                        "Hyena leaders still stir in the Elephant Graveyard: "
                                + remaining
                                + " remain. Break their hold at the Giant Ribcage.");
            }
            case DEFEND_PRIDE_ROCK -> ChatHelper.sendNpcMessage(
                    player,
                    "Mufasa",
                    "Hyenas are swarming up the south path! Stand with me and break both waves before they reach the den!");
            case PREPARE_ROYAL_FEAST -> ChatHelper.sendNpcMessage(
                    player,
                    "Mufasa",
                    "The pride fought bravely beside you and needs its strength restored. Bring me 4 Cooked Zebra Chops so we may feast together before dawn.");
            case DAWN_CEREMONY -> ChatHelper.sendNpcMessage(
                    player,
                    "Mufasa",
                    isDawn
                            ? "Rafiki and the herds await! Step onto the very tip of Pride Rock now!"
                            : "Rest in our Royal Den until morning, then join Rafiki and me at the tip of Pride Rock when the golden light hits the ridge.");
            case COMPLETE -> {
                List<SimbaEntity> simbas = ctx.serverLevel()
                        .getEntitiesOfClass(
                                SimbaEntity.class,
                                getBoundingBox().inflate(12.0D),
                                s -> s.isAlive() && player.getUUID().equals(s.getOwnerUUID()));
                if (!simbas.isEmpty()) {
                    CharacterSpeech.sendSpeech(player, CharacterSpeech.MUFASA_SIMBA);
                } else {
                    CharacterSpeech.sendSpeech(player, CharacterSpeech.MUFASA_WISDOM);
                }
            }
            default -> CharacterSpeech.sendSpeech(player, CharacterSpeech.MUFASA_WISDOM);
        }
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, @NotNull DamageSource source) {
        if (prideRockKing) {
            return false;
        }
        return super.causeFallDamage(fallDistance, multiplier, source);
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        if (prideRockKing && source.getEntity() instanceof Player player) {
            if (!level().isClientSide() && !isDeadOrDying()) {
                if (talkCooldown <= 0) {
                    talkCooldown = 40;
                    playClip(Clip.INTIMIDATE);
                    ChatHelper.sendNpcMessage(
                            player, "Mufasa", "Easy there, friend — save your strength for the hyenas!");
                }
            }
            return false;
        }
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
        tag.putBoolean("PrideRockKing", prideRockKing);
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("PrideRockKing")) {
            setPrideRockKing(tag.getBoolean("PrideRockKing"));
        }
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
            if (mufasa.isMovementLocked() || PrideRockQuestActions.isCeremonyActive()) {
                return false;
            }
            if (mufasa.isHoldingCliffWatch()) {
                // Occasionally pace 1-2 steps along the cliff rim instead of wandering back off the ledge
                if (mufasa.random.nextInt(4) != 0) {
                    return false;
                }
            }
            return super.canUse();
        }

        @Override
        protected @Nullable net.minecraft.world.phys.Vec3 getPosition() {
            if (mufasa.isHoldingCliffWatch()) {
                BlockPos overlook = PrideRockLandmark.PROMONTORY_OVERLOOK;
                int dx = mufasa.random.nextInt(3) - 1; // localX 49..51 (right along the cliff tip)
                int dz = mufasa.random.nextInt(5) - 2; // z -2..+2
                return new net.minecraft.world.phys.Vec3(
                        overlook.getX() + dx + 0.5D, overlook.getY(), overlook.getZ() + dz + 0.5D);
            }
            return super.getPosition();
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
