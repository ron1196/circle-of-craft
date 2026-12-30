package io.github.ron1196.circleofcraft.entity.npc;

import io.github.ron1196.circleofcraft.data.ModCriteriaTriggers;
import io.github.ron1196.circleofcraft.data.PlayerData;
import io.github.ron1196.circleofcraft.data.PlayerDataProvider;
import io.github.ron1196.circleofcraft.entity.ai.SimbaAttackGoal;
import io.github.ron1196.circleofcraft.entity.ai.SimbaFishingGoal;
import io.github.ron1196.circleofcraft.entity.ai.SimbaWanderGoal;
import io.github.ron1196.circleofcraft.item.AstralCharmItem;
import io.github.ron1196.circleofcraft.menu.SimbaInventoryMenu;
import io.github.ron1196.circleofcraft.network.Networking;
import io.github.ron1196.circleofcraft.network.PlayerDataSyncPacket;
import io.github.ron1196.circleofcraft.quest.actions.PrideRockQuestActions;
import io.github.ron1196.circleofcraft.registry.ModItems;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import io.github.ron1196.circleofcraft.util.ChatHelper;
import java.util.EnumSet;
import java.util.List;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.PacketDistributor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.Animation;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class SimbaEntity extends TamableAnimal implements GeoEntity {

    public static final String REGISTRY_NAME = "simba";

    /** Three in-game days from cub to adult; feeding meat takes 10% off the remaining time each time. */
    public static final int GROW_UP_TICKS = 72000;

    private static final EntityDataAccessor<Float> DATA_GROWTH =
            SynchedEntityData.defineId(SimbaEntity.class, EntityDataSerializers.FLOAT);
    private static final float CUB_START_SCALE = 0.5F;
    private static final float CUB_END_SCALE = 0.7F;
    private static final EntityDataAccessor<Boolean> DATA_HAS_CHARM =
            SynchedEntityData.defineId(SimbaEntity.class, EntityDataSerializers.BOOLEAN);

    private static final EntityDataAccessor<Boolean> DATA_PRESENTED =
            SynchedEntityData.defineId(SimbaEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_PRESENTER =
            SynchedEntityData.defineId(SimbaEntity.class, EntityDataSerializers.INT);
    private static final RawAnimation CUB_IDLE = RawAnimation.begin().thenLoop("animation.simba_cub.idle");
    private static final RawAnimation PRESENTED = RawAnimation.begin().thenLoop("animation.simba_cub.presented");

    private static final String CUB_ANIMATION_PREFIX = "animation.simba_cub.";
    private static final String ADULT_ANIMATION_PREFIX = "animation.simba_adult.";

    // Clip ground speeds at render scale (adult / cub): walk 0.39 / 0.25 blocks/s, run 2.17 / 1.67 blocks/s.
    // Walk plays at 2x. Cubs follow at about 2.2 blocks/s, with a correspondingly slower run cycle.
    // AI ground speed is about 57.3 * (attribute * modifier)^2 blocks/s.
    private static final double WALK_ANIMATION_RATE = 2.0;
    private static final double ADULT_RUN_ANIMATION_RATE = 1.65;
    private static final double CUB_RUN_ANIMATION_RATE = 1.33;
    private static final double CUB_FOLLOW_SPEED_MODIFIER = 0.79;
    private static final double CUB_CATCH_UP_SPEED_MODIFIER = 0.92;
    private static final double OWNER_REUNION_RANGE_SQ = 5.0 * 5.0;
    private static final EntityDataAccessor<Boolean> DATA_WATCHING_WATER =
            SynchedEntityData.defineId(SimbaEntity.class, EntityDataSerializers.BOOLEAN);
    private static final double ADULT_STROLL_SPEED_MODIFIER = 0.47;
    private static final double CUB_STROLL_SPEED_MODIFIER = 0.37;
    private static final double RUN_THRESHOLD_SQUARED = 0.075 * 0.075;
    private static final float MAX_BODY_TURN_PER_TICK = 20.0F;
    private static final float MAX_RUN_HEADING_ERROR = 50.0F;
    private static final float TURN_STEP_ANIMATION_RATE = 0.85F;
    private static final float MAX_RUNNING_HEAD_YAW = 25.0F;

    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    public final ItemStackHandler inventory = new ItemStackHandler(9);

    public SimbaEntity(EntityType<? extends SimbaEntity> type, Level level) {
        super(type, level);
        this.setCustomName(net.minecraft.network.chat.Component.literal("Simba"));
        this.setCustomNameVisible(true);
        this.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.WATER_BORDER, 0.0F);
        if (!level.isClientSide()) {
            this.setAge(-GROW_UP_TICKS);
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return TamableAnimal.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 30.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 6.0D);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_GROWTH, 0.0F);
        this.entityData.define(DATA_HAS_CHARM, false);
        this.entityData.define(DATA_WATCHING_WATER, false);
        entityData.define(DATA_PRESENTED, false);
        entityData.define(DATA_PRESENTER, -1);
    }

    public float cubRenderScale() {
        return Mth.lerp(growth(), 0.55F, 0.77F);
    }

    public void setPresenter(@Nullable RafikiEntity presenter, boolean lifted) {
        entityData.set(DATA_PRESENTER, presenter == null ? -1 : presenter.getId());
        entityData.set(DATA_PRESENTED, presenter != null && lifted);
    }

    // Face the same direction as Rafiki before his arms close around the cub.
    private boolean hasPresenter() {
        return isBaby() && entityData.get(DATA_PRESENTER) != -1;
    }

    public boolean isPresented() {
        return isBaby() && entityData.get(DATA_PRESENTED);
    }

    public @Nullable RafikiEntity presenter() {
        return hasPresenter() && level().getEntity(entityData.get(DATA_PRESENTER)) instanceof RafikiEntity rafiki
                ? rafiki
                : null;
    }

    @Override
    public boolean isEffectiveAi() {
        return super.isEffectiveAi() && !hasPresenter() && !PrideRockQuestActions.isStaging(this);
    }

    public boolean hasCharm() {
        return this.entityData.get(DATA_HAS_CHARM);
    }

    public void setHasCharm(boolean hasCharm) {
        this.entityData.set(DATA_HAS_CHARM, hasCharm);
    }

    @Override
    public boolean canChangeDimensions() {
        return hasCharm() && !isOrderedToSit();
    }

    @Nullable
    private UUID motherId;

    @Nullable
    private Vec3 lastOwnerPosition;

    private boolean ownerWasAway;
    private boolean returningToOwner;

    public void followMotherAfterCeremony(SarabiEntity mother) {
        if (!isBaby() || !mother.isAlive() || isOrderedToSit()) return;
        motherId = mother.getUUID();
        // The owner is normally already at the presentation. Let the pair leave together first.
        LivingEntity owner = getOwner();
        lastOwnerPosition = owner == null ? null : owner.position();
        ownerWasAway = owner == null || distanceToSqr(owner) > OWNER_REUNION_RANGE_SQ;
        returningToOwner = false;
        getNavigation().stop();
    }

    /** Use ordinary ground navigation, including for the short reunion with a nearby spectator owner. */
    private final class FollowMotherGoal extends Goal {
        private int repath;

        FollowMotherGoal() {
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            return motherId != null && !isOrderedToSit() && !isPassenger() && !isLeashed();
        }

        @Override
        public void start() {
            repath = 0;
        }

        @Override
        public void stop() {
            getNavigation().stop();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            if (motherId == null) return;
            LivingEntity owner = getOwner();
            // Measure the owner's movement against the cub's current position. Walking past
            // a stationary player must not pull Simba away from Sarabi.
            double range = owner == null || !owner.isAlive() ? Double.MAX_VALUE : distanceToSqr(owner);
            if (range > OWNER_REUNION_RANGE_SQ) {
                ownerWasAway = true;
                if (range > 8 * 8) returningToOwner = false;
            } else if (ownerWasAway
                    && !returningToOwner
                    && (lastOwnerPosition == null || distanceToSqr(lastOwnerPosition) > range + 0.001)) {
                returningToOwner = true;
                repath = 0;
            }
            lastOwnerPosition = owner == null ? null : owner.position();
            LivingEntity target;
            if (returningToOwner && owner != null && owner.isAlive()) {
                target = owner;
            } else if (((ServerLevel) level()).getEntity(motherId) instanceof SarabiEntity mother && mother.isAlive()) {
                target = mother;
            } else {
                motherId = null;
                getNavigation().stop();
                return;
            }
            getLookControl().setLookAt(target, 20, getMaxHeadXRot());
            double distance = distanceToSqr(target);
            if (distance <= (target == owner ? 1.8 * 1.8 : 4.0)) {
                getNavigation().stop();
                repath = 0;
                if (target == owner) motherId = null;
            } else if (--repath <= 0
                    && (target == owner || distance > 6.25 || !getNavigation().isDone())) {
                repath = 5;
                // Run a little faster on long descents so Sarabi cannot steadily pull away.
                double speed = target != owner && distance > 2.8 * 2.8
                        ? CUB_CATCH_UP_SPEED_MODIFIER
                        : CUB_FOLLOW_SPEED_MODIFIER;
                getNavigation().moveTo(target, speed);
            }
        }
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
        this.goalSelector.addGoal(2, new SimbaAttackGoal(this));
        this.goalSelector.addGoal(3, new FollowMotherGoal());
        this.goalSelector.addGoal(3, new FollowOwnerGoal(this, 1.0D, 10.0F, 2.0F, false) {
            @Override
            public boolean canUse() {
                return motherId == null && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return motherId == null && super.canContinueToUse();
            }

            @Override
            public void tick() {
                super.tick();
                SimbaEntity.this.getNavigation().setSpeedModifier(isBaby() ? CUB_FOLLOW_SPEED_MODIFIER : 1.0);
            }
        });
        this.goalSelector.addGoal(4, new SimbaFishingGoal(this));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(7, new SimbaWanderGoal(this));

        this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
        this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
    }

    @Override
    public void setBaby(boolean baby) {
        setAge(baby ? -GROW_UP_TICKS : 0);
    }

    /** 0 for a newborn cub, rising to 1 as the cub reaches adulthood; synced because clients never see the age. */
    public float growth() {
        return isBaby() ? entityData.get(DATA_GROWTH) : 1.0F;
    }

    private void updateGrowth() {
        float growth = isBaby() ? Math.max(0.0F, 1.0F - (float) -getAge() / GROW_UP_TICKS) : 1.0F;
        if (Math.abs(growth - entityData.get(DATA_GROWTH)) > 0.005F) {
            entityData.set(DATA_GROWTH, growth);
        }
    }

    @Override
    public void aiStep() {
        // The long climb can outlast a cub's remaining growth time. Delay only the final
        // age tick until the host releases the cub, keeping normal growth and the blessing.
        if (!level().isClientSide() && (hasPresenter() || PrideRockQuestActions.isStaging(this)) && getAge() == -1)
            setAge(-2);
        if (motherId != null && (!isBaby() || isOrderedToSit() || isLeashed() || isPassenger())) motherId = null;
        super.aiStep();
        if (!level().isClientSide() && hasPresenter() && presenter() == null) {
            setPresenter(null, false);
        }
        if (!level().isClientSide() && tickCount % 20 == 0) {
            updateGrowth();
        }
    }

    @Override
    public float getScale() {
        return isBaby() ? CUB_START_SCALE + (CUB_END_SCALE - CUB_START_SCALE) * growth() : 1.0F;
    }

    @Override
    public void onSyncedDataUpdated(@NotNull EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (DATA_GROWTH.equals(key)) {
            refreshDimensions();
        }
    }

    @Override
    protected void ageBoundaryReached() {
        super.ageBoundaryReached();
        if (!level().isClientSide() && !isBaby()) {
            playSound(ModSoundEvents.LION_ROAR.get(), 1.0F, 1.0F);
            if (getOwner() instanceof Player owner) {
                owner.sendSystemMessage(Component.literal("Simba has grown up!"));
            }
        }
    }

    public double strollSpeedModifier() {
        return isBaby() ? CUB_STROLL_SPEED_MODIFIER : ADULT_STROLL_SPEED_MODIFIER;
    }

    @Override
    protected float tickHeadTurn(float yaw, float movement) {
        if (hasPresenter()) {
            yHeadRot = yBodyRot = -90.0F;
            return 0;
        }
        float previousBodyYaw = yBodyRot;
        float animationMovement = super.tickHeadTurn(yaw, movement);
        if (level().isClientSide()) {
            double dx = getX() - xo;
            double dz = getZ() - zo;
            boolean running = dx * dx + dz * dz > RUN_THRESHOLD_SQUARED && !isInSittingPose() && !isWatchingWater();
            // Use the travel heading during a run and keep vanilla look behavior at other speeds.
            float targetYaw = running ? travelYaw(dx, dz) : yBodyRot;
            yBodyRot = Mth.approachDegrees(previousBodyYaw, targetYaw, MAX_BODY_TURN_PER_TICK);
            if (running) {
                yHeadRot = Mth.rotateIfNecessary(yHeadRot, yBodyRot, MAX_RUNNING_HEAD_YAW);
            }
        }
        return animationMovement;
    }

    private static float travelYaw(double dx, double dz) {
        return (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90.0F;
    }

    @Override
    public void registerControllers(@NotNull AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "main", 5, state -> {
            if (hasPresenter()) {
                state.getController().setAnimationSpeed(1.0);
                // Blend the paws back to their planted pose over the final five ticks of descent.
                RafikiEntity rafiki = presenter();
                boolean landing = rafiki != null
                        && rafiki.presentationTick(state.getPartialTick()) >= RafikiEntity.CUB_LANDING_TICK - 5;
                return state.setAndContinue(isPresented() && !landing ? PRESENTED : CUB_IDLE);
            }
            String prefix = clipPrefix();
            double dx = getX() - xo;
            double dz = getZ() - zo;
            double speedSquared = dx * dx + dz * dz;
            if (isInSittingPose()) {
                state.getController().setAnimationSpeed(1.0);
                return state.setAndContinue(RawAnimation.begin().thenLoop(prefix + "sit"));
            }
            if (isWatchingWater()) {
                state.getController().setAnimationSpeed(1.0);
                return state.setAndContinue(RawAnimation.begin().thenLoop(prefix + "watch_water"));
            }
            if (speedSquared > RUN_THRESHOLD_SQUARED
                    && Mth.degreesDifferenceAbs(yBodyRot, travelYaw(dx, dz)) <= MAX_RUN_HEADING_ERROR) {
                state.getController().setAnimationSpeed(isBaby() ? CUB_RUN_ANIMATION_RATE : ADULT_RUN_ANIMATION_RATE);
                return state.setAndContinue(RawAnimation.begin().thenLoop(prefix + "run"));
            }
            if (speedSquared > 1.0E-6) {
                state.getController().setAnimationSpeed(WALK_ANIMATION_RATE);
                return state.setAndContinue(RawAnimation.begin().thenLoop(prefix + "walk"));
            }
            if (Mth.degreesDifferenceAbs(yBodyRot, yBodyRotO) > 1.5F) {
                state.getController().setAnimationSpeed(TURN_STEP_ANIMATION_RATE);
                return state.setAndContinue(RawAnimation.begin().thenLoop(prefix + "walk"));
            }
            state.getController().setAnimationSpeed(1.0);
            return state.setAndContinue(RawAnimation.begin().thenLoop(prefix + "idle"));
        }));
        AnimationController<SimbaEntity> actions =
                new AnimationController<>(this, "actions", 2, state -> PlayState.STOP);
        for (String prefix : List.of(CUB_ANIMATION_PREFIX, ADULT_ANIMATION_PREFIX)) {
            for (String action : List.of("attack", "sit_down", "stand_up", "nibble", "fish_scoop")) {
                String clip = prefix + action;
                actions.triggerableAnim(clip, playOnce(clip));
            }
        }
        controllers.add(actions);
    }

    @Override
    public boolean doHurtTarget(@NotNull Entity target) {
        playAction("attack");
        return super.doHurtTarget(target);
    }

    @Override
    public void setInSittingPose(boolean sitting) {
        boolean changed = sitting != isInSittingPose();
        super.setInSittingPose(sitting);
        if (changed && tickCount > 0 && !level().isClientSide()) {
            playAction(sitting ? "sit_down" : "stand_up");
        }
    }

    public boolean isWatchingWater() {
        return entityData.get(DATA_WATCHING_WATER);
    }

    public void setWatchingWater(boolean watching) {
        entityData.set(DATA_WATCHING_WATER, watching);
    }

    public void playFishingScoop() {
        playAction("fish_scoop");
    }

    private void playAction(String clip) {
        triggerAnim("actions", clipPrefix() + clip);
    }

    private static RawAnimation playOnce(String animation) {
        return RawAnimation.begin().then(animation, Animation.LoopType.PLAY_ONCE);
    }

    private String clipPrefix() {
        return isBaby() ? CUB_ANIMATION_PREFIX : ADULT_ANIMATION_PREFIX;
    }

    @Override
    public @NotNull AnimatableInstanceCache getAnimatableInstanceCache() {
        return geoCache;
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob otherParent) {
        return null;
    }

    /** Toggles sitting state and notifies the player. Used by both mob interaction and keybind. */
    public void toggleSitting(Player player) {
        setOrderedToSit(!isOrderedToSit());
        this.navigation.stop();
        String msg = isOrderedToSit() ? "Simba sits down." : "Simba stands up and follows you.";
        player.sendSystemMessage(Component.literal(msg));
    }

    @Override
    public @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        if (level().isClientSide()) return InteractionResult.SUCCESS;

        if (!isTame()) {
            tame(player);
            player.sendSystemMessage(Component.literal("Simba is now following you!"));
            return InteractionResult.SUCCESS;
        }

        if (!isOwnedBy(player)) return InteractionResult.PASS;

        ItemStack held = player.getItemInHand(hand);
        if (held.is(ModItems.ASTRAL_CHARM.get()) && AstralCharmItem.isActive(held) && !hasCharm()) {
            if (!level().isClientSide()) {
                held.shrink(1);
                setHasCharm(true);
                ChatHelper.sendNpcMessage(player, "Simba", "*accepts the charm and roars proudly*");
            }
            return InteractionResult.SUCCESS;
        }

        // Sneak+interact opens Simba's inventory
        if (player.isShiftKeyDown() && player instanceof ServerPlayer serverPlayer) {
            NetworkHooks.openScreen(serverPlayer, new MenuProvider() {
                @Override
                public @NotNull Component getDisplayName() {
                    return Component.translatable("container.circleofcraft.simba_inventory");
                }

                @Override
                public @NotNull AbstractContainerMenu createMenu(
                        int containerId, @NotNull Inventory inv, @NotNull Player p) {
                    return new SimbaInventoryMenu(containerId, inv, inventory);
                }
            });
            return InteractionResult.SUCCESS;
        }

        if (held.isEdible()
                && held.getFoodProperties(this) != null
                && held.getFoodProperties(this).isMeat()) {
            held.shrink(1);
            if (isBaby()) {
                ageUp(getSpeedUpSecondsWhenFeeding(-getAge()), true);
            }
            playAction("nibble");
            return InteractionResult.SUCCESS;
        }

        // Toggle sitting
        toggleSitting(player);
        return InteractionResult.SUCCESS;
    }

    /**
     * Authoritative check for "this player already has a Simba" — searches loaded levels rather
     * than trusting the persisted {@code hasSimba} flag, which can desync (missed death, old save).
     * A Simba sitting in an unloaded chunk won't be found, trading a rare duplicate for never being
     * locked out of re-summoning.
     */
    public static boolean playerHasLivingSimba(@NotNull ServerPlayer player) {
        UUID id = player.getUUID();
        MinecraftServer server = player.getServer();
        if (server == null) return false;
        for (ServerLevel level : server.getAllLevels()) {
            boolean found = !level.getEntities(
                            EntityTypeTest.forClass(SimbaEntity.class),
                            simba -> simba.isAlive() && id.equals(simba.getOwnerUUID()))
                    .isEmpty();
            if (found) return true;
        }
        return false;
    }

    @Override
    public @Nullable Entity changeDimension(@NotNull ServerLevel destination) {
        Entity result = super.changeDimension(destination);
        if (result != null && getOwner() instanceof ServerPlayer owner) {
            ModCriteriaTriggers.TELEPORT_SIMBA.trigger(owner);
        }
        return result;
    }

    @Override
    public void die(@NotNull DamageSource source) {
        super.die(source);
        if (level().isClientSide()) return;
        for (int i = 0; i < inventory.getSlots(); i++) {
            ItemStack stack = inventory.getStackInSlot(i);
            if (stack.isEmpty()) continue;
            spawnAtLocation(stack);
            inventory.setStackInSlot(i, ItemStack.EMPTY);
        }
        if (hasCharm()) {
            spawnAtLocation(AstralCharmItem.createActive());
        }
        if (getOwner() instanceof ServerPlayer owner) {
            PlayerData data = PlayerDataProvider.get(owner);
            data.setHasSimba(false);
            Networking.CHANNEL.send(PacketDistributor.PLAYER.with(() -> owner), new PlayerDataSyncPacket(data));
        }
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (motherId != null) {
            tag.putUUID("CeremonyMother", motherId);
            tag.putBoolean("OwnerWasAway", ownerWasAway);
            tag.putBoolean("ReturningToOwner", returningToOwner);
        }
        tag.putBoolean("HasCharm", hasCharm());
        tag.put("Inventory", inventory.serializeNBT());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        // Saves made before growing up existed store a Baby flag instead of an age; a cub restarts its growth.
        // Without either tag (e.g. /summon) the constructor's cub age stands.
        if (tag.contains("Baby")) {
            setBaby(tag.getBoolean("Baby"));
        } else if (!tag.contains("Age")) {
            setBaby(true);
        }
        updateGrowth();
        motherId = tag.hasUUID("CeremonyMother") ? tag.getUUID("CeremonyMother") : null;
        ownerWasAway = tag.getBoolean("OwnerWasAway");
        returningToOwner = tag.getBoolean("ReturningToOwner");
        setHasCharm(tag.getBoolean("HasCharm"));
        if (tag.contains("Inventory")) inventory.deserializeNBT(tag.getCompound("Inventory"));
    }
}
