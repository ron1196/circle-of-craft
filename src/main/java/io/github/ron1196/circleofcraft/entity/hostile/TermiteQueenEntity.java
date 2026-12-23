package io.github.ron1196.circleofcraft.entity.hostile;

import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.entity.npc.ZiraEntity;
import io.github.ron1196.circleofcraft.network.Networking;
import io.github.ron1196.circleofcraft.network.TermiteQueenEnragedSoundPacket;
import io.github.ron1196.circleofcraft.quest.questline.OutlandsQuestline;
import io.github.ron1196.circleofcraft.quest.stage.QuestTrigger;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import io.github.ron1196.circleofcraft.util.ChatHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.PacketDistributor;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class TermiteQueenEntity extends Monster implements GeoEntity {

    private static final RawAnimation IDLE_ANIM = RawAnimation.begin().thenLoop("animation.termite_queen.idle");
    private static final RawAnimation COMBAT_IDLE_ANIM =
            RawAnimation.begin().thenLoop("animation.termite_queen.combat_idle");
    private static final RawAnimation WALK_ANIM = RawAnimation.begin().thenLoop("animation.termite_queen.walk");
    private static final RawAnimation ATTACK_ANIM = RawAnimation.begin().thenPlay("animation.termite_queen.attack");
    private static final String SUMMON = "animation.termite_queen.summon";
    private static final RawAnimation SUMMON_ANIM = RawAnimation.begin().thenPlay(SUMMON);
    private static final String HURT = "animation.termite_queen.hurt";
    private static final RawAnimation HURT_ANIM = RawAnimation.begin().thenPlay(HURT);
    private static final String ALERT = "animation.termite_queen.alert";
    private static final RawAnimation ALERT_ANIM = RawAnimation.begin().thenPlay(ALERT);
    private static final String ENRAGED = "animation.termite_queen.enraged";
    private static final RawAnimation ENRAGED_ANIM = RawAnimation.begin().thenPlay(ENRAGED);
    private static final RawAnimation DEATH_ANIM =
            RawAnimation.begin().thenPlayAndHold("animation.termite_queen.death");

    private static final EntityDataAccessor<Boolean> DATA_COMBAT_IDLE =
            SynchedEntityData.defineId(TermiteQueenEntity.class, EntityDataSerializers.BOOLEAN);

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    public static final int SPAWN_INTERVAL = 100;
    public static final int MAX_NEARBY_TERMITES = 8;
    public static final double TERMITE_SEARCH_RADIUS = 24.0;
    private static final double SPAWN_OFFSET_SPREAD = 2.0;
    private static final float DAMAGE_PER_TERMITE = 6.0F;
    private static final int EXPERIENCE_REWARD = 500;
    private static final double MELEE_SPEED = 1.0;
    private static final int TRANSITION_TICKS = 5;
    // Leave room for the 16-tick collapse and a short hold before removal on tick 20.
    private static final int DEATH_TRANSITION_TICKS = 2;
    // The mandibles close 0.20 seconds into the attack, after the controller blends in.
    private static final int BITE_DELAY_TICKS = TRANSITION_TICKS + 4;
    // 1.50 s signal. The second of two taps releases a worker 1.10 s into the clip.
    private static final int SUMMON_RELEASE = TRANSITION_TICKS + 22;
    private static final int SUMMON_DURATION = TRANSITION_TICKS + 30;
    private static final int HURT_TRANSITION_TICKS = 1;
    private static final int HURT_DURATION = HURT_TRANSITION_TICKS + 8;
    private static final int ALERT_TRANSITION_TICKS = 2;
    private static final int ALERT_DURATION = ALERT_TRANSITION_TICKS + 22;
    private static final int ALERT_RESET_TICKS = 60;
    private static final float ENRAGE_THRESHOLD = 0.30F;
    private static final int ENRAGED_TRANSITION_TICKS = 2;
    private static final int ENRAGED_DURATION = ENRAGED_TRANSITION_TICKS + 36;
    private static final String ENRAGED_TAG = "QueenEnragedShown";
    private static final int BITE_DURATION = TRANSITION_TICKS + 14;
    private static final double WANDER_SPEED = 0.8;
    private static final float LOOK_DISTANCE = 8.0F;
    private static final double MAX_HEALTH = 150.0;
    private static final double MOVEMENT_SPEED = 0.25;
    private static final double ATTACK_DAMAGE = 3.0;
    private static final double ARMOR = 4.0;
    private static final double FOLLOW_RANGE = 32.0;
    private static final double KNOCKBACK_RESISTANCE = 0.5;
    private static final int MIN_NUKA_SHARDS = 5;
    private static final int EXTRA_NUKA_SHARDS = 6;
    private static final int MIN_CRYSTALS = 1;
    private static final int EXTRA_CRYSTALS = 3;
    private static final float ZIRA_DISMOUNT_DAMAGE = 100.0F;

    private final ServerBossEvent bossEvent = new ServerBossEvent(
            Component.translatable("entity.circleofcraft.termite_queen"),
            BossEvent.BossBarColor.PURPLE,
            BossEvent.BossBarOverlay.PROGRESS);

    private int spawnCooldown;
    private int summonEndsAt;
    private int biteEndsAt;
    private int hurtEndsAt;
    private int alertEndsAt;
    private int alertRearmAt;
    private boolean enragedShown;
    private int enragedEndsAt;
    private boolean enragedSoundPending;
    private int enragedSoundAt;
    private float termiteDamageAccumulator;

    public int getSpawnCooldown() {
        int busyUntil = Math.max(Math.max(alertEndsAt, enragedEndsAt), biteEndsAt);
        int remaining = tickCount < busyUntil
                ? Math.max(spawnCooldown, busyUntil - tickCount + SUMMON_RELEASE)
                : spawnCooldown;
        return isSummoning() ? remaining : Math.max(remaining, SUMMON_RELEASE);
    }

    public int getNearbyTermiteCount() {
        return this.level()
                .getEntitiesOfClass(TermiteEntity.class, this.getBoundingBox().inflate(TERMITE_SEARCH_RADIUS))
                .size();
    }

    public boolean isCombatIdle() {
        return this.entityData.get(DATA_COMBAT_IDLE);
    }

    public boolean hasShownEnraged() {
        return this.enragedShown;
    }

    public TermiteQueenEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = EXPERIENCE_REWARD;
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_COMBAT_IDLE, false);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean(ENRAGED_TAG, enragedShown);
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        enragedShown = tag.getBoolean(ENRAGED_TAG);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new BiteGoal());
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, WANDER_SPEED));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, LOOK_DISTANCE));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public @NotNull MobType getMobType() {
        return MobType.ARTHROPOD;
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        if (source.getEntity() instanceof TermiteEntity) {
            return false;
        }
        float healthBefore = this.getHealth();
        boolean result = super.hurt(source, amount);
        if (result && this.getHealth() < healthBefore && !this.level().isClientSide) {
            termiteDamageAccumulator += healthBefore - this.getHealth();
            while (termiteDamageAccumulator >= DAMAGE_PER_TERMITE) {
                spawnTermite(true);
                termiteDamageAccumulator -= DAMAGE_PER_TERMITE;
            }
            // A flinch can yield to a new action, but must never interrupt a bite, call or low-health display.
            if (!isDeadOrDying()
                    && tickCount >= hurtEndsAt
                    && tickCount >= biteEndsAt
                    && !isSummoning()
                    && !isEnraging()) {
                // Enraged opens with its own recoil. Avoid a second flinch on the same hit.
                tickEnraged(getTarget());
                if (isEnraging()) return result;
                hurtEndsAt = tickCount + HURT_DURATION;
                // Damage can break the warning. Let the shorter flinch finish before calling.
                if (isAlerting()) alertEndsAt = hurtEndsAt;
                triggerAnim("main", HURT);
            }
        }
        return result;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide) {
            this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());

            // The target is server-side. Send just the stance to clients watching this queen.
            LivingEntity target = getTarget();
            this.entityData.set(DATA_COMBAT_IDLE, onGround() && target != null && target.isAlive());
            tickAlert();
            tickEnraged(target);
            tickSummon();
        }
    }

    private boolean isEnraging() {
        return tickCount < enragedEndsAt;
    }

    private void tickEnraged(LivingEntity target) {
        if (isDeadOrDying()) {
            enragedSoundPending = false;
            return;
        }
        if (!enragedShown
                && getHealth() <= getMaxHealth() * ENRAGE_THRESHOLD
                && target != null
                && target.isAlive()
                && onGround()
                && tickCount >= biteEndsAt
                && tickCount >= hurtEndsAt
                && !isAlerting()
                && !isSummoning()) {
            // A single threat display. The jaw snaps have no hit check or damage.
            enragedShown = true;
            enragedEndsAt = tickCount + ENRAGED_DURATION;
            enragedSoundPending = true;
            enragedSoundAt = tickCount + ENRAGED_TRANSITION_TICKS;
            triggerAnim("main", ENRAGED);
        }
        if (enragedSoundPending && tickCount >= enragedSoundAt) {
            enragedSoundPending = false;
            broadcastEnragedSound();
        }
        if (isEnraging()) getNavigation().stop();
    }

    private void broadcastEnragedSound() {
        if (!isSilent() && !level().isClientSide && Networking.CHANNEL != null) {
            Networking.CHANNEL.send(
                    PacketDistributor.TRACKING_ENTITY.with(() -> this),
                    new TermiteQueenEnragedSoundPacket(getId(), tickCount));
        }
    }

    private boolean isAlerting() {
        return tickCount < alertEndsAt;
    }

    private void tickAlert() {
        if (isDeadOrDying()) return;
        LivingEntity target = getTarget();
        boolean liveTarget = target != null && target.isAlive();
        if (liveTarget) {
            // Treat target swaps and short breaks in pursuit as the same encounter.
            boolean newEncounter = tickCount >= alertRearmAt;
            alertRearmAt = tickCount + ALERT_RESET_TICKS + 1;
            if (newEncounter
                    && !isEnraging()
                    && target instanceof Player
                    && onGround()
                    && tickCount >= biteEndsAt
                    && tickCount >= hurtEndsAt
                    && !isSummoning()
                    && getSensing().hasLineOfSight(target)) {
                alertEndsAt = tickCount + ALERT_DURATION;
                triggerAnim("main", ALERT);
            }
        }
        if (isAlerting()) {
            getNavigation().stop();
            if (liveTarget && getSensing().hasLineOfSight(target)) {
                lookAt(target, 18.0F, 10.0F);
            }
        }
    }

    private boolean isSummoning() {
        return tickCount < summonEndsAt;
    }

    private void tickSummon() {
        if (spawnCooldown > 0) spawnCooldown--;
        if (isDeadOrDying()) return;

        if (isSummoning()) {
            getNavigation().stop();
            int elapsed = tickCount - (summonEndsAt - SUMMON_DURATION);
            if (elapsed == SUMMON_RELEASE - 4 || elapsed == SUMMON_RELEASE) {
                boolean release = elapsed == SUMMON_RELEASE;
                playSound(
                        release
                                ? ModSoundEvents.TERMITE_QUEEN_SUMMON_RELEASE.get()
                                : ModSoundEvents.TERMITE_QUEEN_SUMMON_TAP.get(),
                        1.0F,
                        1.0F);
                double angle = Math.toRadians(yBodyRot);
                kickUpDust(getX() - Math.sin(angle) * 2.3, getY(), getZ() + Math.cos(angle) * 2.3);
                if (release) {
                    if (getTarget() != null && getTarget().isAlive()) {
                        spawnTermite(false);
                    }
                    spawnCooldown = SPAWN_INTERVAL;
                }
            }
            return;
        }

        // Count down to the release itself so the Jade overlay tracks the worker.
        if (isEnraging() || isAlerting() || spawnCooldown > SUMMON_RELEASE || tickCount < biteEndsAt || !onGround()) {
            return;
        }
        if (getTarget() == null || !getTarget().isAlive()) return;
        if (!hasRoomForTermite()) {
            spawnCooldown = SPAWN_INTERVAL;
            return;
        }
        getNavigation().stop();
        spawnCooldown = SUMMON_RELEASE;
        summonEndsAt = tickCount + SUMMON_DURATION;
        triggerAnim("main", SUMMON);
    }

    private void kickUpDust(double x, double y, double z) {
        if (!(level() instanceof ServerLevel server)) return;
        var ground = server.getBlockState(BlockPos.containing(x, y - 0.1, z));
        if (ground.isAir() || !ground.getFluidState().isEmpty()) return;
        server.sendParticles(
                new BlockParticleOption(ParticleTypes.BLOCK, ground), x, y + 0.04, z, 10, 0.16, 0.04, 0.16, 0.09);
    }

    @Override
    protected void positionRider(@NotNull Entity passenger, @NotNull MoveFunction callback) {
        super.positionRider(passenger, callback);
        if (passenger instanceof ZiraEntity) {
            passenger.setYRot(getYRot());
            passenger.setXRot(getXRot());
            passenger.setYBodyRot(yBodyRot);
            passenger.setYHeadRot(getYHeadRot());
        }
    }

    @Override
    public void die(@NotNull DamageSource source) {
        enragedSoundPending = false;
        if (!level().isClientSide() && level() instanceof ServerLevel serverLevel) {
            // Dismount and damage Zira
            for (Entity passenger : getPassengers()) {
                if (passenger instanceof ZiraEntity zira) {
                    zira.stopRiding();
                    zira.hurt(damageSources().magic(), ZIRA_DISMOUNT_DAMAGE);
                    ChatHelper.broadcastNpcMessage(
                            level(),
                            "Zira",
                            "I don't NEED that overgrown insect! I'll tear you apart with my OWN claws!");
                }
            }

            // Explosion at queen's death location
            level().explode(this, getX(), getY() + 3.0, getZ(), 3.0F, Level.ExplosionInteraction.NONE);

            // Advance quest from DEFEAT_TERMITE_QUEEN to DEFEAT_ZIRA
            if (source.getEntity() instanceof ServerPlayer player) {
                WorldData data = WorldData.get(serverLevel);
                data.getQuestManager()
                        .tryAdvance(OutlandsQuestline.QUEST_ID, player, QuestTrigger.TERMITE_QUEEN_KILLED);
            }
        }
        super.die(source);
    }

    private boolean hasRoomForTermite() {
        return getNearbyTermiteCount() < MAX_NEARBY_TERMITES;
    }

    private void spawnTermite(boolean exploding) {
        if (!hasRoomForTermite()) return;

        TermiteEntity termite = EntityTypes.TERMITE.get().create(this.level());
        if (termite == null) return;
        termite.setExploding(exploding);
        termite.moveTo(
                this.getX() + this.getRandom().nextGaussian() * SPAWN_OFFSET_SPREAD,
                this.getY(),
                this.getZ() + this.getRandom().nextGaussian() * SPAWN_OFFSET_SPREAD,
                this.getRandom().nextFloat() * 360.0F,
                0.0F);
        if (this.getTarget() != null) {
            termite.setTarget(this.getTarget());
        }
        if (this.level().addFreshEntity(termite) && !exploding) {
            kickUpDust(termite.getX(), termite.getY(), termite.getZ());
        }
    }

    @Override
    protected void dropCustomDeathLoot(@NotNull DamageSource source, int lootingLevel, boolean recentlyHit) {
        super.dropCustomDeathLoot(source, lootingLevel, recentlyHit);
        int nukShardCount = MIN_NUKA_SHARDS + this.getRandom().nextInt(EXTRA_NUKA_SHARDS);
        for (int i = 0; i < nukShardCount; i++) {
            this.spawnAtLocation(new ItemStack(ModItems.NUKA_SHARD.get()));
        }
        int crystalCount = MIN_CRYSTALS + this.getRandom().nextInt(EXTRA_CRYSTALS);
        for (int i = 0; i < crystalCount; i++) {
            this.spawnAtLocation(new ItemStack(ModItems.CRYSTAL.get()));
        }
    }

    @Override
    public void startSeenByPlayer(@NotNull ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(@NotNull ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }

    @Override
    public boolean canChangeDimensions() {
        return false;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.MOVEMENT_SPEED, MOVEMENT_SPEED)
                .add(Attributes.ATTACK_DAMAGE, ATTACK_DAMAGE)
                .add(Attributes.ARMOR, ARMOR)
                .add(Attributes.FOLLOW_RANGE, FOLLOW_RANGE)
                .add(Attributes.KNOCKBACK_RESISTANCE, KNOCKBACK_RESISTANCE);
    }

    @Override
    public void registerControllers(@NotNull AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "main", TRANSITION_TICKS, this::mainController)
                .triggerableAnim("animation.termite_queen.attack", ATTACK_ANIM)
                .triggerableAnim(SUMMON, SUMMON_ANIM)
                .triggerableAnim(HURT, HURT_ANIM)
                .triggerableAnim(ALERT, ALERT_ANIM)
                .triggerableAnim(ENRAGED, ENRAGED_ANIM)
                .receiveTriggeredAnimations());
    }

    private PlayState mainController(@NotNull AnimationState<TermiteQueenEntity> state) {
        var controller = state.getController();
        boolean dying = isDeadOrDying();
        if (controller.isPlayingTriggeredAnimation()) {
            var active = controller.getTriggeredAnimation();
            int transition = TRANSITION_TICKS;
            if (active == HURT_ANIM) transition = HURT_TRANSITION_TICKS;
            if (active == ALERT_ANIM) transition = ALERT_TRANSITION_TICKS;
            if (active == ENRAGED_ANIM) transition = ENRAGED_TRANSITION_TICKS;
            controller.transitionLength(transition);
            // STOP clears the current action. GeckoLib then calls this handler again in the same frame.
            return dying ? PlayState.STOP : PlayState.CONTINUE;
        }
        controller.transitionLength(dying ? DEATH_TRANSITION_TICKS : TRANSITION_TICKS);
        if (dying) {
            return state.setAndContinue(DEATH_ANIM);
        }
        if (state.isMoving()) {
            return state.setAndContinue(WALK_ANIM);
        }
        return state.setAndContinue(this.entityData.get(DATA_COMBAT_IDLE) ? COMBAT_IDLE_ANIM : IDLE_ANIM);
    }

    private final class BiteGoal extends MeleeAttackGoal {
        private LivingEntity biteTarget;
        private int contactTick;
        private int nextBiteTick;

        private BiteGoal() {
            super(TermiteQueenEntity.this, MELEE_SPEED, false);
        }

        @Override
        public boolean canUse() {
            return !isEnraging() && !isAlerting() && !isSummoning() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            if (isEnraging() || isAlerting() || isSummoning()) return false;
            // Reaching the end of the path during the windup must not cancel a stationary bite.
            if (biteTarget != null) {
                return biteTarget == getTarget() && biteTarget.isAlive() && canAttack(biteTarget);
            }
            return super.canContinueToUse();
        }

        @Override
        protected void checkAndPerformAttack(@NotNull LivingEntity target, double distanceSqr) {
            if (biteTarget != null) {
                if (tickCount < contactTick) return;
                LivingEntity original = biteTarget;
                biteTarget = null;
                if (tickCount == contactTick && target == original && canBite(target, distanceSqr)) {
                    swing(InteractionHand.MAIN_HAND);
                    doHurtTarget(target);
                }
                return;
            }

            // MeleeAttackGoal resets its own cooldown on path restarts.
            if (isEnraging() || isAlerting() || isSummoning()) return;
            if (tickCount >= nextBiteTick && isTimeToAttack() && canBite(target, distanceSqr)) {
                biteEndsAt = tickCount + BITE_DURATION;
                resetAttackCooldown();
                nextBiteTick = tickCount + getAttackInterval();
                biteTarget = target;
                contactTick = tickCount + BITE_DELAY_TICKS;
                triggerAnim("main", "animation.termite_queen.attack");
            }
        }

        private boolean canBite(LivingEntity target, double distanceSqr) {
            return isAlive()
                    && target.isAlive()
                    && canAttack(target)
                    && distanceSqr <= getAttackReachSqr(target)
                    && getSensing().hasLineOfSight(target);
        }

        @Override
        public void stop() {
            biteTarget = null;
            super.stop();
        }
    }

    @Override
    public @NotNull AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.geoCache;
    }
}
