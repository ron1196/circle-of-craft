package io.github.ron1196.circleofcraft.entity.animal;

import io.github.ron1196.circleofcraft.data.ModCriteriaTriggers;
import io.github.ron1196.circleofcraft.data.WorldData;
import io.github.ron1196.circleofcraft.entity.ai.ZazuLayEggGoal;
import io.github.ron1196.circleofcraft.quest.CharacterSpeech;
import io.github.ron1196.circleofcraft.quest.ZazuScouting;
import io.github.ron1196.circleofcraft.quest.actions.PrideRockQuestActions;
import io.github.ron1196.circleofcraft.quest.questline.PrideRockQuestline;
import io.github.ron1196.circleofcraft.quest.questline.QuestlineManager;
import io.github.ron1196.circleofcraft.quest.stage.QuestTrigger;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import io.github.ron1196.circleofcraft.util.ChatHelper;
import io.github.ron1196.circleofcraft.world.dimension.Dimensions;
import io.github.ron1196.circleofcraft.world.terrain.PrideRockLandmark;
import java.util.EnumSet;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class ZazuEntity extends ModAnimal {

    public static final float BABY_SCALE = 0.4F; // hornbill chicks are small
    public static final float SHADOW_RADIUS = 0.25F;

    private static final int TALK_COOLDOWN = 300;
    private static final int TALK_ANIMATION_TICKS = 60;
    private static final int TALK_LOOP_TICKS = 40;
    private static final int FLIGHT_LOOP_TICKS = 12;
    private static final int PANIC_LOOP_TICKS = 10;

    private static final EntityDataAccessor<Integer> DATA_TALK_TICKS =
            SynchedEntityData.defineId(ZazuEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_PANICKING =
            SynchedEntityData.defineId(ZazuEntity.class, EntityDataSerializers.BOOLEAN);

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState flyAnimationState = new AnimationState();
    public final AnimationState talkAnimationState = new AnimationState();
    public final AnimationState panicAnimationState = new AnimationState();

    private final PathNavigation groundNavigation;
    private final MoveControl groundControl;
    private final FlyingPathNavigation flightNavigation;
    private final FlyingMoveControl flightControl;
    private PanicGoal panicGoal;
    private int talkTick = TALK_COOLDOWN;
    private int talkPoseTicks;
    private int airborneTicks;
    private int panicPoseTicks;
    private boolean royalMajordomo;

    public ZazuEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
        this.groundNavigation = this.getNavigation();
        this.groundControl = this.getMoveControl();
        this.flightNavigation = new FlyingPathNavigation(this, level);
        this.flightControl = new FlyingMoveControl(this, 40, true);
    }

    public boolean isRoyalMajordomo() {
        return royalMajordomo;
    }

    public void setRoyalMajordomo(boolean royal) {
        this.royalMajordomo = royal;
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return !royalMajordomo && super.removeWhenFarAway(distanceToClosestPlayer);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_TALK_TICKS, 0);
        builder.define(DATA_PANICKING, false);
    }

    public boolean isTalking() {
        return this.entityData.get(DATA_TALK_TICKS) > 0;
    }

    public boolean isPanicking() {
        return this.entityData.get(DATA_PANICKING);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.panicGoal = new PanicGoal(this, 1.5);
        this.goalSelector.addGoal(1, this.panicGoal);
        addTemptGoal(3, 1.0, Items.WHEAT_SEEDS, ModItems.CORN_KERNELS.get());
        this.goalSelector.addGoal(3, new ZazuLayEggGoal(this));
        this.goalSelector.addGoal(4, new ShortFlightGoal());
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ModAnimal.createLKAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 8.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FLYING_SPEED, 0.22);
    }

    @Override
    public void tick() {
        super.tick();
        if (talkTick < TALK_COOLDOWN) {
            talkTick++;
        }

        boolean airborne = isAirborne();
        if (airborne && !this.isNoGravity()) {
            Vec3 movement = this.getDeltaMovement();
            if (movement.y < 0.0D) {
                this.setDeltaMovement(movement.multiply(1.0D, 0.6D, 1.0D));
            }
        }

        if (this.level().isClientSide()) {
            boolean panicking = this.isPanicking();
            boolean talking = this.isTalking();
            this.flyAnimationState.animateWhen(airborne, this.tickCount);
            this.panicAnimationState.animateWhen(!airborne && panicking, this.tickCount);
            this.talkAnimationState.animateWhen(!airborne && !panicking && talking, this.tickCount);
            this.idleAnimationState.animateWhen(!airborne && !panicking && !talking, this.tickCount);
        } else {
            int remainingTalk = this.entityData.get(DATA_TALK_TICKS);
            if (remainingTalk > 0) {
                this.entityData.set(DATA_TALK_TICKS, remainingTalk - 1);
            }
            boolean panicking = (this.panicGoal != null && this.panicGoal.isRunning()) || this.hurtTime > 0;
            if (panicking != this.isPanicking()) {
                this.entityData.set(DATA_PANICKING, panicking);
                if (panicking && !airborne && this.hurtTime == 0 && this.isAlive()) {
                    this.playSound(ModSoundEvents.ZAZU_HURT.get(), this.getSoundVolume(), this.getVoicePitch());
                }
            }
            tickAnimationSounds(airborne, panicking, remainingTalk > 0);
            if (royalMajordomo
                    && tickCount % 80 == 0
                    && !PrideRockQuestActions.isStaging(this)
                    && level().dimension() == Dimensions.PRIDE_LANDS_LEVEL) {
                BlockPos perch = PrideRockLandmark.PROMONTORY_PERCH;
                if (blockPosition().distSqr(perch)
                        > (double) PrideRockLandmark.ZAZU_PERCH_RADIUS * PrideRockLandmark.ZAZU_PERCH_RADIUS) {
                    moveTo(perch.getX() + 0.5D, perch.getY(), perch.getZ() + 0.5D, -90.0F, 0.0F);
                    getNavigation().stop();
                }
            }
        }
    }

    public boolean isAirborne() {
        return !this.onGround() && !this.isInWater();
    }

    private void tickAnimationSounds(boolean airborne, boolean panicking, boolean talking) {
        this.airborneTicks = airborne ? this.airborneTicks + 1 : 0;
        this.panicPoseTicks = !airborne && panicking ? this.panicPoseTicks + 1 : 0;
        this.talkPoseTicks = !airborne && !panicking && talking ? this.talkPoseTicks + 1 : 0;
        if (!this.isAlive()) {
            return;
        }

        // Follow the wing downstrokes at 0.15s in flight and 0.125s/0.375s in panic.
        int panicFrame = this.panicPoseTicks % PANIC_LOOP_TICKS;
        if (this.airborneTicks % FLIGHT_LOOP_TICKS == 3 || panicFrame == 3 || panicFrame == 8) {
            this.playSound(ModSoundEvents.ZAZU_FLAP.get(), 0.35F, 1.0F);
        }

        // Chirp on three of the beak openings in each two-second talk loop.
        int talkFrame = this.talkPoseTicks % TALK_LOOP_TICKS;
        if (talkFrame == 3 || talkFrame == 16 || talkFrame == 30) {
            this.playSound(ModSoundEvents.ZAZU_TALK.get(), this.getSoundVolume(), this.getVoicePitch());
        }
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, @NotNull DamageSource source) {
        return false;
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
        if (royalMajordomo && source.getEntity() instanceof Player player) {
            if (!level().isClientSide() && talkTick >= 40) {
                ChatHelper.sendNpcMessage(
                        player, "Zazu", "How dare you! I am the King's majordomo — hands off the plumage!");
                talkTick = 0;
            }
            return false;
        }
        return super.hurt(source, amount);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("RoyalMajordomo", royalMajordomo);
        if (this.navigation == this.flightNavigation) {
            // A reloaded bird glides down because its flight path is transient.
            tag.remove("NoGravity");
        }
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.royalMajordomo = tag.getBoolean("RoyalMajordomo");
    }

    @Override
    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (isFood(held)) {
            return super.mobInteract(player, hand);
        }
        if (level().isClientSide || isBaby()) {
            return super.mobInteract(player, hand);
        }
        boolean waitingForMorningWatch = isWaitingForMorningWatch(player);
        boolean morning = isMorning();
        if (talkTick >= TALK_COOLDOWN || (morning && waitingForMorningWatch)) {
            if (morning) {
                player.sendSystemMessage(Component.literal(CharacterSpeech.giveSpeech(CharacterSpeech.MORNING_REPORT)));
                if (player instanceof ServerPlayer serverPlayer && level() instanceof ServerLevel serverLevel) {
                    ModCriteriaTriggers.SPEAK_TO_ZAZU.trigger(serverPlayer);
                    QuestlineManager quests = WorldData.get(serverLevel).getQuestManager();
                    String scouting = ZazuScouting.buildScoutingLine(serverLevel, serverPlayer, quests);
                    quests.tryAdvance(
                            PrideRockQuestline.QUEST_ID, serverPlayer, QuestTrigger.PRIDE_ROCK_MORNING_REPORT);
                    if (scouting != null) {
                        ChatHelper.sendNpcMessage(serverPlayer, "Zazu", scouting);
                    }
                }
            } else if (waitingForMorningWatch) {
                ChatHelper.sendNpcMessage(
                        player,
                        "Zazu",
                        "I am OFF duty until sunrise! Come back at first light for the official Morning Report — the sun hasn't even cleared the horizon!");
            } else {
                player.sendSystemMessage(Component.literal(CharacterSpeech.giveSpeech(CharacterSpeech.ZAZU_SLEEPING)));
            }
            this.entityData.set(DATA_TALK_TICKS, TALK_ANIMATION_TICKS);
            talkTick = 0;
        }
        return InteractionResult.SUCCESS;
    }

    private boolean isWaitingForMorningWatch(@NotNull Player player) {
        if (!(level() instanceof ServerLevel serverLevel)) {
            return false;
        }
        PrideRockQuestline.Stage stage = WorldData.get(serverLevel)
                .getQuestManager()
                .getStage(PrideRockQuestline.QUEST_ID, PrideRockQuestline.Stage.class);
        return stage == PrideRockQuestline.Stage.MORNING_WATCH;
    }

    private boolean isMorning() {
        return PrideRockLandmark.isDawnTime(level().getDayTime());
    }

    @Override
    public void playAmbientSound() {
        if (!this.isTalking() && !this.isPanicking()) {
            super.playAmbientSound();
        }
    }

    @Override
    protected @NotNull SoundEvent getAmbientSound() {
        return ModSoundEvents.ZAZU_AMBIENT.get();
    }

    @Override
    protected @NotNull SoundEvent getHurtSound(@NotNull DamageSource source) {
        return ModSoundEvents.ZAZU_HURT.get();
    }

    @Override
    protected @NotNull SoundEvent getDeathSound() {
        return ModSoundEvents.ZAZU_HURT.get();
    }

    @Override
    public boolean isFood(@NotNull ItemStack stack) {
        return stack.is(Items.WHEAT_SEEDS) || stack.is(ModItems.CORN_KERNELS.get());
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob mate) {
        return EntityTypes.ZAZU.get().create(level);
    }

    private final class ShortFlightGoal extends Goal {
        private static final int MAX_FLIGHT_TICKS = 120;
        private static final int MIN_GROUND_TICKS = 160;

        private int nextTakeoff = 80 + random.nextInt(80);
        private int finishTick;
        private Path route;

        private ShortFlightGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (tickCount < this.nextTakeoff
                    || !onGround()
                    || isInWater()
                    || isBaby()
                    || isInLove()
                    || isTalking()
                    || level().getNearestPlayer(ZazuEntity.this, 4.0D) != null) {
                return false;
            }

            this.nextTakeoff = tickCount + MIN_GROUND_TICKS + random.nextInt(120);
            BlockPos origin = blockPosition();
            BlockPos anchor = royalMajordomo && level().dimension() == Dimensions.PRIDE_LANDS_LEVEL
                    ? PrideRockLandmark.PROMONTORY_PERCH
                    : origin;
            int spread = royalMajordomo ? 4 : 9;
            int minDistSq = royalMajordomo ? 4 : 36;
            for (int attempt = 0; attempt < 8; attempt++) {
                int dx = random.nextInt(spread * 2 + 1) - spread;
                int dz = random.nextInt(spread * 2 + 1) - spread;
                BlockPos column = anchor.offset(dx, 0, dz);
                if (column.distSqr(origin) < minDistSq || !level().hasChunkAt(column)) {
                    continue;
                }
                BlockPos feet = level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, column);
                BlockPos floor = feet.below();
                if (Math.abs(feet.getY() - anchor.getY()) > 3
                        || !level().getBlockState(floor).isFaceSturdy(level(), floor, Direction.UP)
                        || !level().getFluidState(feet).isEmpty()) {
                    continue;
                }
                // Leave room below the last waypoint for the descent.
                this.route = flightNavigation.createPath(feet.above(3), 0);
                if (this.route != null && this.route.canReach()) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public void start() {
            groundNavigation.stop();
            navigation = flightNavigation;
            moveControl = flightControl;
            setNoGravity(true);
            setDeltaMovement(Vec3.ZERO);
            this.finishTick = tickCount + MAX_FLIGHT_TICKS;
            flightNavigation.moveTo(this.route, 1.0D);
        }

        @Override
        public boolean canContinueToUse() {
            return tickCount < this.finishTick && !flightNavigation.isDone() && !isInWater() && !isTalking();
        }

        @Override
        public void stop() {
            flightNavigation.stop();
            navigation = groundNavigation;
            moveControl = groundControl;
            setNoGravity(false);
            setYya(0.0F);
            setXRot(0.0F);
            setDeltaMovement(Vec3.ZERO);
            this.nextTakeoff = tickCount + MIN_GROUND_TICKS + random.nextInt(120);
        }
    }
}
