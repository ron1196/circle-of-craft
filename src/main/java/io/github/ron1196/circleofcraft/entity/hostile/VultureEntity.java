package io.github.ron1196.circleofcraft.entity.hostile;

import io.github.ron1196.circleofcraft.registry.ModBlocks;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
<<<<<<< HEAD
import java.util.EnumSet;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
=======
import java.util.Comparator;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
<<<<<<< HEAD
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
=======
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
<<<<<<< HEAD
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
=======
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Outlands scavenger. It walks when the destination is close to the ground, and flies to cover
 * distance, climb to a perch, or glide back down.
 */
public class VultureEntity extends Monster {
    private static final Ingredient SCAVENGE_FOOD = Ingredient.of(
            Items.ROTTEN_FLESH, Items.BEEF, Items.CHICKEN, Items.PORKCHOP, Items.MUTTON, Items.RABBIT, Items.COD);
    private static final int EAT_TICKS = 160;
    private static final int PERCH_COOLDOWN = 200;
    private static final String SCAVENGING_INITIALIZED = "ScavengingInitialized";

    private final PathNavigation groundNavigation;
    private final FlyingPathNavigation flightNavigation;
    private final MoveControl groundControl;
    private final FlyingMoveControl flightControl;
    private int heldFoodTicks;
    private boolean flying;
    private BlockPos perch;
    private int perchCooldownUntil;
    private int startleUntil;
    private Vec3 dangerPosition;

    private static final Ingredient FOOD = Ingredient.of(
            Items.ROTTEN_FLESH, Items.BEEF, Items.CHICKEN, Items.PORKCHOP, Items.MUTTON, Items.RABBIT, Items.COD);

    private static final EntityDataAccessor<Boolean> DATA_FLYING =
            SynchedEntityData.defineId(VultureEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_PERCHED =
            SynchedEntityData.defineId(VultureEntity.class, EntityDataSerializers.BOOLEAN);

    private static final int PERCH_COOLDOWN_AFTER_HURT = 200;
    private static final int EAT_TIME = 160;
    private static final double WALK_RANGE = 10.0D;

    /** Smoothed 0-1 blend for the model. Updated on both sides. */
    public float flyAmount;

    public float perchAmount;

    /** Smoothed body pitch while flying, in degrees. Keeps the chest from twitching with packet noise. */
    public float flightPitch;

    private boolean usingGroundNav = true;
    private int landCooldown;
    private int perchCooldown;
    private int cruiseTicks;
    private int ticksSinceEaten;
    private boolean glideSet;
    private float glideYaw;
    private boolean flyLerpReady;
    private double flyLerpX;
    private double flyLerpY;
    private double flyLerpZ;
    private float flyLerpYaw;

    private static final double GLIDE_SPEED = 0.32D;
    private static final float GLIDE_TURN = 2.2F;

    public VultureEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.setCanPickUpLoot(true);
<<<<<<< HEAD
=======
        this.groundNavigation = this.getNavigation();
        this.groundControl = this.getMoveControl();
        this.flightNavigation = new FlyingPathNavigation(this, level);
        this.flightNavigation.setCanFloat(true);
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        this.setMaxUpStep(1.0F);
        this.setPathfindingMalus(BlockPathTypes.WATER, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.WATER_BORDER, 8.0F);
        this.setPathfindingMalus(BlockPathTypes.LAVA, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.DANGER_OTHER, 0.0F);
        this.setPathfindingMalus(BlockPathTypes.DAMAGE_OTHER, 0.0F);
<<<<<<< HEAD
    }

    public static boolean isFood(ItemStack stack) {
        return FOOD.test(stack);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_FLYING, false);
        this.entityData.define(DATA_PERCHED, false);
    }

    public boolean isFlying() {
        return this.entityData.get(DATA_FLYING);
    }

    public void setFlying(boolean flying) {
        if (!flying && (this.landCooldown > 0 || this.cruiseTicks > 0) && !this.isPerched()) {
            flying = true;
        }
        boolean takingOff = flying && !this.isFlying();
        if (flying) {
            this.entityData.set(DATA_PERCHED, false);
        }
        this.entityData.set(DATA_FLYING, flying);
        if (takingOff) {
            this.glideYaw = this.getYRot();
        }
        if (!this.level().isClientSide) {
            this.syncNavigation();
        }
    }

    public boolean isPerched() {
        return this.entityData.get(DATA_PERCHED);
    }

    public void setPerched(boolean perched) {
        this.entityData.set(DATA_PERCHED, perched);
        if (perched) {
            this.getNavigation().stop();
            this.setDeltaMovement(Vec3.ZERO);
            this.entityData.set(DATA_FLYING, false);
            if (!this.level().isClientSide) {
                this.syncNavigation();
            }
        }
    }

    public boolean canPerch() {
        return this.perchCooldown <= 0
                && this.getTarget() == null
                && this.getMainHandItem().isEmpty();
    }

    public int getLandCooldown() {
        return this.landCooldown;
    }

    public boolean isCruising() {
        return this.cruiseTicks > 0;
    }

    public void startCruise(int ticks) {
        this.cruiseTicks = Math.max(this.cruiseTicks, ticks);
        this.setFlying(true);
    }

    public void endCruise() {
        this.cruiseTicks = 0;
    }

    /**
     * Walks when the point is nearby and near this height. Flies when it is far or well above or
     * below, and glides down before touching the ground.
     */
    public void approach(double x, double y, double z, double speed) {
        double horizontal = Math.sqrt(this.distanceToSqr(x, this.getY(), z));
        double dy = y - this.getY();
        if (this.isFlying() && this.isCruising()) {
            this.getNavigation().stop();
            double altitude = y + 9.0D;
            if (this.getY() >= altitude - 1.5D) {
                altitude = this.getY();
            }
            this.getMoveControl().setWantedPosition(x, altitude, z, speed);
            return;
        }
        boolean near = horizontal <= WALK_RANGE && dy <= 2.0D && dy >= -2.5D;
        if (near && this.landCooldown <= 0 && this.getY() <= y + 2.5D) {
            this.setFlying(false);
            this.getNavigation().moveTo(x, y, z, speed);
            return;
        }
        this.setFlying(true);
        this.getNavigation().stop();
        this.getMoveControl().setWantedPosition(x, y + 1.5D, z, speed);
    }

    /** A point ahead along the circle's tangent, biased back toward the ring so the glide holds a steady curve. */
    public Vec3 circlePoint(double centerX, double centerZ, double altitude, double radius, float direction) {
        double dx = this.getX() - centerX;
        double dz = this.getZ() - centerZ;
        double dist = Math.sqrt(dx * dx + dz * dz);
        double radialX;
        double radialZ;
        if (dist < 1.0E-4D) {
            float yawRad = this.glideYaw * ((float) Math.PI / 180F);
            radialX = -Mth.sin(yawRad);
            radialZ = Mth.cos(yawRad);
        } else {
            radialX = dx / dist;
            radialZ = dz / dist;
        }
        double tangentX = direction >= 0.0F ? -radialZ : radialZ;
        double tangentZ = direction >= 0.0F ? radialX : -radialX;
        double correct = Mth.clamp((dist - radius) * 0.12D, -0.35D, 0.35D);
        double aheadX = tangentX - radialX * correct;
        double aheadZ = tangentZ - radialZ * correct;
        double ahead = Math.sqrt(aheadX * aheadX + aheadZ * aheadZ);
        if (ahead > 1.0E-4D) {
            aheadX /= ahead;
            aheadZ /= ahead;
        }
        return new Vec3(this.getX() + aheadX * 12.0D, altitude, this.getZ() + aheadZ * 12.0D);
=======
        this.flightControl = new FlyingMoveControl(this, 40, true);
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new EscapeFlightGoal());
        this.goalSelector.addGoal(0, new FloatGoal(this));
<<<<<<< HEAD
        this.goalSelector.addGoal(1, new VultureAttackGoal(this));
        this.goalSelector.addGoal(2, new VultureScavengeGoal(this));
        this.goalSelector.addGoal(3, new VulturePerchGoal(this));
        this.goalSelector.addGoal(4, new VultureSoarGoal(this));
        this.goalSelector.addGoal(5, new VultureLandGoal(this));
        this.goalSelector.addGoal(6, new VultureWalkGoal(this));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        GroundPathNavigation navigation = new GroundPathNavigation(this, level);
        navigation.setCanOpenDoors(false);
        navigation.setCanFloat(true);
        return navigation;
    }

    private void syncNavigation() {
        boolean wantGround = !this.isFlying();
        if (wantGround == this.usingGroundNav) {
            this.setNoGravity(this.isFlying() || this.isPerched());
            return;
        }
        if (wantGround) {
            this.moveControl = new MoveControl(this);
            GroundPathNavigation ground = new GroundPathNavigation(this, this.level());
            ground.setCanOpenDoors(false);
            ground.setCanFloat(true);
            this.navigation = ground;
            this.usingGroundNav = true;
        } else {
            this.moveControl = new VultureSoarMoveControl(this);
            FlyingPathNavigation flying = new FlyingPathNavigation(this, this.level());
            flying.setCanOpenDoors(false);
            flying.setCanFloat(true);
            flying.getNodeEvaluator().setCanPassDoors(true);
            this.navigation = flying;
            this.usingGroundNav = false;
        }
        this.setNoGravity(this.isFlying() || this.isPerched());
=======
        this.goalSelector.addGoal(1, new CircleGoal(true));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.15D, true) {
            @Override
            public boolean canUse() {
                return !isFlying() && getMainHandItem().isEmpty() && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return !isFlying() && getMainHandItem().isEmpty() && super.canContinueToUse();
            }
        });
        this.goalSelector.addGoal(3, new ScavengeGoal());
        this.goalSelector.addGoal(4, new PerchGoal());
        this.goalSelector.addGoal(5, new CircleGoal(false));
        this.goalSelector.addGoal(6, new LandGoal());
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0) {
            @Override
            public boolean canUse() {
                return !isFlying() && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return !isFlying() && super.canContinueToUse();
            }
        });
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(
                1,
                new HurtByTargetGoal(this) {
                    @Override
                    public boolean canUse() {
                        return !SCAVENGE_FOOD.test(getMainHandItem()) && super.canUse();
                    }
                }.setAlertOthers());
        this.targetSelector.addGoal(
                2,
                new NearestAttackableTargetGoal<>(
                        this, Player.class, true, player -> !SCAVENGE_FOOD.test(this.getMainHandItem())));
    }

    public boolean isFlying() {
        return this.flying;
    }

    public boolean isPerched() {
        return this.perch != null;
    }

    private void setFlying(boolean flying) {
        if (this.flying != flying) {
            this.navigation.stop();
            this.flying = flying;
            this.navigation = flying ? this.flightNavigation : this.groundNavigation;
            this.moveControl = flying ? this.flightControl : this.groundControl;
            this.setDeltaMovement(Vec3.ZERO);
        }
        this.setNoGravity(flying || this.isPerched());
    }

    private void startFlight(Path path, double speed) {
        this.perch = null;
        this.setFlying(true);
        this.fallDistance = 0.0F;
        this.flightNavigation.moveTo(path, speed);
    }

    private static boolean reaches(@Nullable Path path) {
        return path != null && path.canReach();
    }

    private boolean fitsAt(BlockPos feet) {
        Vec3 offset = Vec3.atBottomCenterOf(feet).subtract(this.position());
        return this.level().noCollision(this, this.getBoundingBox().move(offset))
                && this.level().getFluidState(feet).isEmpty();
    }

    private boolean isPerch(BlockPos support) {
        BlockState state = this.level().getBlockState(support);
        return (state.is(Blocks.CACTUS) || state.is(BlockTags.LOGS) || state.is(ModBlocks.DEADWOOD_LOG.get()))
                && this.fitsAt(support.above());
    }

    private boolean isLandingSite(BlockPos feet) {
        BlockPos floor = feet.below();
        BlockState support = this.level().getBlockState(floor);
        return !support.is(Blocks.CACTUS)
                && support.isFaceSturdy(this.level(), floor, Direction.UP)
                && this.fitsAt(feet);
    }

    private boolean isNearFeet(BlockPos feet) {
        Vec3 offset = Vec3.atBottomCenterOf(feet).subtract(this.position());
        return offset.horizontalDistanceSqr() <= 0.36D && Math.abs(offset.y) <= 0.8D;
    }

    private void placeFeet(BlockPos feet) {
        Vec3 position = Vec3.atBottomCenterOf(feet);
        this.setPos(position.x, position.y, position.z);
        this.setDeltaMovement(Vec3.ZERO);
    }

    @Override
    public boolean canHoldItem(@NotNull ItemStack stack) {
        return this.getMainHandItem().isEmpty() && SCAVENGE_FOOD.test(stack);
    }

    @Override
    public boolean wantsToPickUp(@NotNull ItemStack stack) {
        return this.canHoldItem(stack);
    }

    @Override
    protected void pickUpItem(@NotNull ItemEntity itemEntity) {
        ItemStack stack = itemEntity.getItem();
        if (!this.canHoldItem(stack)) {
            return;
        }

        this.onItemPickup(itemEntity);
        this.setItemSlot(EquipmentSlot.MAINHAND, stack.split(1));
        this.setGuaranteedDrop(EquipmentSlot.MAINHAND);
        this.take(itemEntity, 1);
        if (stack.isEmpty()) {
            itemEntity.discard();
        }
        this.heldFoodTicks = 0;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }

    @Override
    public void aiStep() {
<<<<<<< HEAD
        AttributeInstance flyingSpeed = this.getAttribute(Attributes.FLYING_SPEED);
        if (flyingSpeed != null && flyingSpeed.getBaseValue() != 0.8D) {
            flyingSpeed.setBaseValue(0.8D);
        }
        if (!this.level().isClientSide && this.isAlive()) {
            if (this.landCooldown > 0) {
                --this.landCooldown;
            }
            if (this.perchCooldown > 0) {
                --this.perchCooldown;
            }
            if (this.cruiseTicks > 0) {
                --this.cruiseTicks;
            }
            this.syncNavigation();
            if (this.isInWater()) {
                this.setFlying(true);
            }
            if (isFood(this.getMainHandItem())) {
                this.setTarget(null);
            }
            if (!this.isFlying() && !this.onGround() && this.fallDistance > 3.0F) {
                this.setFlying(true);
                this.landCooldown = 12;
            }
        }
        super.aiStep();
        if (this.level().isClientSide && this.isFlying()) {
            this.followFlightLerp();
        } else if (this.isFlying()) {
            this.setYRot(this.glideYaw);
            this.yBodyRot = this.glideYaw;
            this.yHeadRot = this.glideYaw;
        }
        float vertical = (float) (this.getY() - this.yo);
        float wantedPitch = Mth.clamp(-vertical * 35.0F, -12.0F, 16.0F);
        this.flightPitch += (wantedPitch - this.flightPitch) * 0.2F;
        this.flyAmount += ((this.isFlying() ? 1.0F : 0.0F) - this.flyAmount) * 0.2F;
        this.perchAmount += ((this.isPerched() ? 1.0F : 0.0F) - this.perchAmount) * 0.2F;
        if (!this.level().isClientSide && this.isAlive()) {
            this.tickScavenging();
        }
    }

    private void tickScavenging() {
        ItemStack stack = this.getMainHandItem();
        if (!isFood(stack)) {
            return;
        }
        this.setPerched(false);
        ++this.ticksSinceEaten;
        if (this.ticksSinceEaten > EAT_TIME) {
            stack.shrink(1);
            if (stack.isEmpty()) {
                this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
            }
            this.heal(2.0F);
            this.ticksSinceEaten = 0;
            this.playSound(SoundEvents.GENERIC_EAT, 0.8F, 1.0F);
            this.gameEvent(GameEvent.EAT);
        } else if (this.ticksSinceEaten > 100 && this.random.nextFloat() < 0.12F) {
            this.playSound(SoundEvents.GENERIC_EAT, 0.5F, 0.9F + this.random.nextFloat() * 0.2F);
            this.level().broadcastEntityEvent(this, (byte) 45);
=======
        super.aiStep();
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        ItemStack food = this.getMainHandItem();
        if (!SCAVENGE_FOOD.test(food)) {
            this.heldFoodTicks = 0;
            return;
        }

        this.setTarget(null);
        if (this.isFlying() || !this.onGround()) {
            return;
        }
        this.getNavigation().stop();
        this.heldFoodTicks++;
        if (this.heldFoodTicks >= EAT_TICKS) {
            food.shrink(1);
            if (food.isEmpty()) {
                this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
            }
            this.heldFoodTicks = 0;
            this.heal(2.0F);
            this.playSound(SoundEvents.GENERIC_EAT, 0.8F, 1.0F);
            this.gameEvent(GameEvent.EAT);
        } else if (this.heldFoodTicks > 100 && this.random.nextFloat() < 0.12F) {
            this.playSound(SoundEvents.GENERIC_EAT, 0.5F, 0.9F + this.random.nextFloat() * 0.2F);
            Vec3 look = this.getLookAngle();
            serverLevel.sendParticles(
                    new ItemParticleOption(ParticleTypes.ITEM, food),
                    this.getX() + look.x * 0.6D,
                    this.getEyeY() - 0.2D,
                    this.getZ() + look.z * 0.6D,
                    6,
                    0.05D,
                    0.05D,
                    0.05D,
                    0.1D);
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        }
    }

    @Override
<<<<<<< HEAD
    public void handleEntityEvent(byte id) {
        if (id == 45) {
            ItemStack stack = this.getMainHandItem();
            if (!stack.isEmpty()) {
                for (int i = 0; i < 6; ++i) {
                    Vec3 motion = new Vec3(
                                    (this.random.nextFloat() - 0.5D) * 0.1D,
                                    this.random.nextFloat() * 0.1D + 0.1D,
                                    0.0D)
                            .xRot(-this.getXRot() * ((float) Math.PI / 180F))
                            .yRot(-this.getYRot() * ((float) Math.PI / 180F));
                    this.level()
                            .addParticle(
                                    new ItemParticleOption(ParticleTypes.ITEM, stack),
                                    this.getX() + this.getLookAngle().x * 0.6D,
                                    this.getEyeY() - 0.2D,
                                    this.getZ() + this.getLookAngle().z * 0.6D,
                                    motion.x,
                                    motion.y,
                                    motion.z);
                }
            }
        } else {
            super.handleEntityEvent(id);
        }
    }

    /**
     * Glides forward at a steady speed and banks toward the point. Heading and height change slowly, so a moving
     * waypoint cannot snap the bird around.
     */
    public void glideToward(double x, double y, double z) {
        double dx = x - this.getX();
        double dz = z - this.getZ();
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        if (horizontal >= 4.0D) {
            float desired = (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90.0F;
            float turn = Mth.wrapDegrees(desired - this.glideYaw);
            this.glideYaw = Mth.wrapDegrees(this.glideYaw + Mth.clamp(turn, -GLIDE_TURN, GLIDE_TURN));
        }
        this.faceGlide();
        float yawRad = this.glideYaw * ((float) Math.PI / 180F);
        double wantedVy = Mth.clamp((y - this.getY()) * 0.02D, -0.04D, 0.03D);
        double vy = this.getDeltaMovement().y;
        vy += Mth.clamp(wantedVy - vy, -0.008D, 0.008D);
        if (this.onGround() && this.flyAmount < 0.4F && (y - this.getY()) > 0.5D) {
            vy = 0.14D;
        }
        this.setDeltaMovement(-Mth.sin(yawRad) * GLIDE_SPEED, vy, Mth.cos(yawRad) * GLIDE_SPEED);
        this.glideSet = true;
    }

    private void faceGlide() {
        this.setYRot(this.glideYaw);
        this.yBodyRot = this.glideYaw;
        this.yHeadRot = this.glideYaw;
    }

    @Override
    public void travel(@NotNull Vec3 travelVector) {
        if (this.isPerched() || (this.onGround() && isFood(this.getMainHandItem()))) {
            this.getNavigation().stop();
            this.setDeltaMovement(Vec3.ZERO);
            super.travel(Vec3.ZERO);
            this.setDeltaMovement(Vec3.ZERO);
            this.glideSet = false;
            return;
        }
        if (this.isFlying()) {
            this.setNoGravity(true);
            if (!this.glideSet) {
                Vec3 coast = this.getDeltaMovement();
                double horizontal = Math.sqrt(coast.x * coast.x + coast.z * coast.z);
                if (horizontal < GLIDE_SPEED * 0.5D) {
                    float yawRad = this.glideYaw * ((float) Math.PI / 180F);
                    this.setDeltaMovement(-Mth.sin(yawRad) * GLIDE_SPEED, coast.y, Mth.cos(yawRad) * GLIDE_SPEED);
                } else {
                    this.setDeltaMovement(coast.x, coast.y * 0.9D, coast.z);
                }
            }
            this.glideSet = false;
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setOnGround(false);
            this.hasImpulse = false;
            return;
        }
        this.setNoGravity(this.isPerched());
        super.travel(travelVector);
    }

    @Override
    public void lerpTo(double x, double y, double z, float yRot, float xRot, int steps, boolean teleport) {
        if (!this.isFlying()) {
            this.flyLerpReady = false;
            super.lerpTo(x, y, z, yRot, xRot, steps, teleport);
            return;
        }
        // Rotation-only packets pass the current position. Leave the flight target alone so the bird does not stall.
        if (!this.flyLerpReady || this.distanceToSqr(x, y, z) > 1.0E-6D) {
            this.flyLerpX = x;
            this.flyLerpY = y;
            this.flyLerpZ = z;
        }
        this.flyLerpYaw = yRot;
        this.flyLerpReady = true;
        this.lerpSteps = 0;
        this.setXRot(xRot);
    }

    /** Moves the client bird partway to the latest server position. A new packet only updates the target. */
    private void followFlightLerp() {
        if (!this.flyLerpReady) {
            return;
        }
        double dx = this.flyLerpX - this.getX();
        double dy = this.flyLerpY - this.getY();
        double dz = this.flyLerpZ - this.getZ();
        if (dx * dx + dy * dy + dz * dz > 64.0D) {
            this.setPos(this.flyLerpX, this.flyLerpY, this.flyLerpZ);
            this.setYRot(this.flyLerpYaw);
        } else {
            float yawRad = this.getYRot() * ((float) Math.PI / 180F);
            double predictedX = this.getX() - Mth.sin(yawRad) * GLIDE_SPEED;
            double predictedZ = this.getZ() + Mth.cos(yawRad) * GLIDE_SPEED;
            this.setPos(
                    predictedX + (this.flyLerpX - predictedX) * 0.4D,
                    this.getY() + (this.flyLerpY - this.getY()) * 0.4D,
                    predictedZ + (this.flyLerpZ - predictedZ) * 0.4D);
            this.setYRot(this.getYRot() + Mth.wrapDegrees(this.flyLerpYaw - this.getYRot()) * 0.4F);
        }
        this.yBodyRot = this.getYRot();
        this.yHeadRot = this.getYRot();
    }

    @Override
    public void lerpHeadTo(float yaw, int steps) {
        if (this.isFlying()) {
            this.yHeadRot = this.getYRot();
            this.lerpHeadSteps = 0;
            return;
        }
        super.lerpHeadTo(yaw, steps);
=======
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean(SCAVENGING_INITIALIZED, true);
        tag.putBoolean("Flying", this.isFlying());
        tag.putBoolean("Perched", this.isPerched());
        tag.putInt("PerchCooldown", Math.max(0, this.perchCooldownUntil - this.tickCount));
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.perch = null;
        this.perchCooldownUntil = this.tickCount + Math.min(PERCH_COOLDOWN, Math.max(0, tag.getInt("PerchCooldown")));
        // Recheck a saved perch with the current world blocks before settling again.
        this.setFlying(tag.getBoolean("Flying") || tag.getBoolean("Perched"));
        if (!tag.getBoolean(SCAVENGING_INITIALIZED)) {
            this.setCanPickUpLoot(true);
        }
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float amount) {
<<<<<<< HEAD
        boolean hurt = super.hurt(source, amount);
        if (hurt && !this.level().isClientSide) {
            this.startle(source.getSourcePosition());
        }
        return hurt;
    }

    private void startle(@Nullable Vec3 from) {
        this.perchCooldown = PERCH_COOLDOWN_AFTER_HURT;
        this.landCooldown = 20;
        this.startCruise(140 + this.random.nextInt(80));
        this.setPerched(false);
        this.setFlying(true);
        double dx = 0.0D;
        double dz = 0.0D;
        if (from != null) {
            dx = this.getX() - from.x;
            dz = this.getZ() - from.z;
        }
        if (dx * dx + dz * dz < 1.0E-4D) {
            float yawRad = this.getYRot() * ((float) Math.PI / 180F);
            dx = -Mth.sin(yawRad);
            dz = Mth.cos(yawRad);
        }
        this.glideYaw = (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90.0F;
        this.faceGlide();
        float yawRad = this.glideYaw * ((float) Math.PI / 180F);
        this.setDeltaMovement(-Mth.sin(yawRad) * GLIDE_SPEED, 0.2D, Mth.cos(yawRad) * GLIDE_SPEED);
        this.glideSet = true;
        this.swing(InteractionHand.MAIN_HAND);
=======
        boolean damaged = super.hurt(source, amount);
        if (damaged && !this.level().isClientSide && this.isAlive()) {
            this.perchCooldownUntil = this.tickCount + PERCH_COOLDOWN;
            this.startleUntil = this.tickCount + 40;
            this.dangerPosition = source.getSourcePosition();
            if (this.getTarget() == null
                    && !SCAVENGE_FOOD.test(this.getMainHandItem())
                    && source.getEntity() instanceof LivingEntity attacker
                    && this.canAttack(attacker)
                    && this.canAttackType(attacker.getType())
                    && !this.isAlliedTo(attacker)
                    && this.isWithinRestriction(attacker.blockPosition())) {
                this.setTarget(attacker);
            }
            this.swing(net.minecraft.world.InteractionHand.MAIN_HAND);
        }
        return damaged;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, @NotNull DamageSource source) {
        return false;
    }

    @Override
<<<<<<< HEAD
    protected void checkFallDamage(double y, boolean onGround, @NotNull BlockState state, @NotNull BlockPos pos) {}

    @Override
=======
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    protected boolean isSunBurnTick() {
        return false;
    }

    @Override
    public boolean isInvulnerableTo(@NotNull DamageSource source) {
        return source.is(DamageTypes.CACTUS) || super.isInvulnerableTo(source);
    }

    @Override
    public boolean canBeAffected(@NotNull MobEffectInstance effect) {
<<<<<<< HEAD
        return effect.getEffect() != MobEffects.HUNGER && super.canBeAffected(effect);
    }

    @Override
    public boolean canHoldItem(@NotNull ItemStack stack) {
        return isFood(stack) && !isFood(this.getMainHandItem());
    }

    @Override
    public boolean wantsToPickUp(@NotNull ItemStack stack) {
        return this.canHoldItem(stack);
    }

    @Override
    protected void pickUpItem(@NotNull ItemEntity itemEntity) {
        ItemStack stack = itemEntity.getItem();
        if (!this.canHoldItem(stack)) {
            return;
        }
        this.onItemPickup(itemEntity);
        this.setItemSlot(EquipmentSlot.MAINHAND, stack.split(1));
        this.setGuaranteedDrop(EquipmentSlot.MAINHAND);
        this.take(itemEntity, 1);
        if (stack.isEmpty()) {
            itemEntity.discard();
        }
        this.ticksSinceEaten = 0;
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Flying", this.isFlying());
        tag.putBoolean("Perched", this.isPerched());
        tag.putInt("PerchCooldown", this.perchCooldown);
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.perchCooldown = tag.getInt("PerchCooldown");
        this.setPerched(tag.getBoolean("Perched"));
        this.setFlying(tag.getBoolean("Flying"));
=======
        return !(effect.getEffect() == MobEffects.HUNGER) && super.canBeAffected(effect);
    }

    @Override
    public int getAmbientSoundInterval() {
        return 90;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }

    @Override
    protected @NotNull SoundEvent getAmbientSound() {
        return ModSoundEvents.VULTURE_AMBIENT.get();
    }

    @Override
    protected @NotNull SoundEvent getHurtSound(@NotNull DamageSource source) {
        return ModSoundEvents.VULTURE_HURT.get();
    }

    @Override
    protected @NotNull SoundEvent getDeathSound() {
        return ModSoundEvents.VULTURE_HURT.get();
    }

    @Override
    public int getAmbientSoundInterval() {
        return 90;
    }

    @Nullable
    private Vec3 groundAt(double x, double z) {
        int groundY = this.level().getHeight(Heightmap.Types.MOTION_BLOCKING, Mth.floor(x), Mth.floor(z));
        BlockPos ground = new BlockPos(Mth.floor(x), groundY - 1, Mth.floor(z));
        if (!this.level().hasChunkAt(ground)) {
            return null;
        }
        if (this.level().getFluidState(ground).is(FluidTags.LAVA)
                || this.level().getBlockState(ground).is(Blocks.LAVA)) {
            return null;
        }
        return new Vec3(x, groundY, z);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
<<<<<<< HEAD
                .add(Attributes.MAX_HEALTH, 16.0D)
                .add(Attributes.ATTACK_DAMAGE, 3.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.23D)
                .add(Attributes.FLYING_SPEED, 0.8D)
                .add(Attributes.FOLLOW_RANGE, 24.0D);
    }

    private static final class VultureAttackGoal extends MeleeAttackGoal {
        private final VultureEntity vulture;
        private final double speed;
        private float direction = 1.0F;

        private VultureAttackGoal(VultureEntity vulture) {
            super(vulture, 1.15D, true);
            this.vulture = vulture;
            this.speed = 1.15D;
        }

        @Override
        public boolean canUse() {
            return this.vulture.getMainHandItem().isEmpty() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return this.vulture.getMainHandItem().isEmpty() && super.canContinueToUse();
        }

        @Override
        public void tick() {
            LivingEntity target = this.vulture.getTarget();
            if (target == null) {
                return;
            }
            if (this.vulture.isFlying()) {
                if (this.vulture.isCruising()) {
                    this.circleTarget(target);
                    return;
                }
                this.vulture.getNavigation().stop();
                this.vulture
                        .getMoveControl()
                        .setWantedPosition(target.getX(), target.getY(), target.getZ(), this.speed);
                if (this.vulture.onGround() || this.vulture.getY() <= target.getY() + 1.25D) {
                    this.vulture.setFlying(false);
                }
                return;
            }
            if (this.vulture.distanceToSqr(target) > 36.0D
                    && this.vulture.getLandCooldown() <= 0
                    && this.vulture.getRandom().nextInt(20) == 0) {
                this.direction = this.vulture.getRandom().nextBoolean() ? 1.0F : -1.0F;
                this.vulture.startCruise(360 + this.vulture.getRandom().nextInt(200));
            }
            super.tick();
            this.vulture.approach(target.getX(), target.getY(), target.getZ(), this.speed);
        }

        private void circleTarget(LivingEntity target) {
            this.vulture.getNavigation().stop();
            Vec3 ground = this.vulture.groundAt(target.getX(), target.getZ());
            double altitude = (ground != null ? ground.y : target.getY()) + 9.0D;
            Vec3 point = this.vulture.circlePoint(target.getX(), target.getZ(), altitude, 14.0D, this.direction);
            this.vulture.getMoveControl().setWantedPosition(point.x, point.y, point.z, this.speed);
        }
    }

    private static final class VultureScavengeGoal extends Goal {
        private final VultureEntity vulture;

        @Nullable
        private ItemEntity targetItem;

        private VultureScavengeGoal(VultureEntity vulture) {
            this.vulture = vulture;
=======
                .add(Attributes.MAX_HEALTH, 16.0)
                .add(Attributes.ATTACK_DAMAGE, 3.0)
                .add(Attributes.MOVEMENT_SPEED, 0.23D)
                .add(Attributes.FOLLOW_RANGE, 24.0D)
                .add(Attributes.FLYING_SPEED, 0.25D);
    }

    private final class EscapeFlightGoal extends Goal {
        private Path escapePath;
        private int nextSearchTick;
        private int until;
        private boolean risingFromWater;
        private double waterExitY;

        private EscapeFlightGoal() {
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
<<<<<<< HEAD
            if (this.vulture.getTarget() != null
                    || !this.vulture.getMainHandItem().isEmpty()
                    || this.vulture.isPerched()) {
                return false;
            }
            this.targetItem = this.findFood();
            return this.targetItem != null;
        }

        @Override
        public boolean canContinueToUse() {
            return this.targetItem != null
                    && this.targetItem.isAlive()
                    && this.vulture.getMainHandItem().isEmpty()
                    && this.vulture.getTarget() == null;
        }

        @Override
        public void tick() {
            if (this.targetItem == null) {
                return;
            }
            this.vulture.approach(this.targetItem.getX(), this.targetItem.getY(), this.targetItem.getZ(), 1.1D);
        }

        @Override
        public void stop() {
            this.targetItem = null;
            if (this.vulture.onGround()) {
                this.vulture.setFlying(false);
            }
        }

        @Nullable
        private ItemEntity findFood() {
            List<ItemEntity> items = this.vulture
                    .level()
                    .getEntitiesOfClass(
                            ItemEntity.class,
                            this.vulture.getBoundingBox().inflate(12.0D, 8.0D, 12.0D),
                            item -> item.isAlive() && !item.hasPickUpDelay() && isFood(item.getItem()));
            ItemEntity closest = null;
            double best = Double.MAX_VALUE;
            for (ItemEntity item : items) {
                double distance = this.vulture.distanceToSqr(item);
                if (distance < best) {
                    best = distance;
                    closest = item;
                }
            }
            return closest;
        }
    }

    private static final class VulturePerchGoal extends MoveToBlockGoal {
        private static final int MAX_PERCH_TIME = 300;

        private final VultureEntity vulture;
        private int perchTime;

        private VulturePerchGoal(VultureEntity vulture) {
            super(vulture, 1.0D, 20, 16);
            this.vulture = vulture;
        }

        @Override
        protected boolean isValidTarget(@NotNull LevelReader level, @NotNull BlockPos pos) {
            BlockState state = level.getBlockState(pos);
            boolean perch =
                    state.is(Blocks.CACTUS) || state.is(ModBlocks.DEADWOOD_LOG.get()) || state.is(BlockTags.LOGS);
            return perch && level.getBlockState(pos.above()).isAir();
        }

        @Override
        public boolean canUse() {
            return this.vulture.canPerch() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return this.perchTime < MAX_PERCH_TIME
                    && this.vulture.canPerch()
                    && this.isValidTarget(this.vulture.level(), this.blockPos);
=======
            boolean startled = tickCount < startleUntil;
            boolean falling = !isFlying() && !onGround() && fallDistance > 3.0F;
            if (tickCount < this.nextSearchTick || (!startled && !isInWater() && !falling)) {
                return false;
            }
            this.nextSearchTick = tickCount + 10;
            this.risingFromWater = isInWater()
                    && level().noCollision(VultureEntity.this, getBoundingBox().expandTowards(0.0D, 2.25D, 0.0D));
            if (this.risingFromWater) {
                this.waterExitY = getY() + 2.25D;
                return true;
            }
            BlockPos origin = blockPosition();
            if (startled && dangerPosition != null) {
                Vec3 away = position()
                        .subtract(dangerPosition)
                        .multiply(1.0D, 0.0D, 1.0D)
                        .normalize();
                if (away.lengthSqr() > 0.0D) {
                    BlockPos destination =
                            BlockPos.containing(position().add(away.scale(8.0D)).add(0.0D, 5.0D, 0.0D));
                    this.escapePath = flightNavigation.createPath(destination, 0);
                    if (reaches(this.escapePath)) {
                        return true;
                    }
                }
            }

            for (int rise = 4; rise >= 2; rise--) {
                this.escapePath = flightNavigation.createPath(origin.above(rise), 0);
                if (reaches(this.escapePath)) {
                    return true;
                }
            }
            for (int rise = 3; rise >= 1; rise--) {
                for (int distance = 3; distance >= 2; distance--) {
                    for (Direction direction : Direction.Plane.HORIZONTAL) {
                        BlockPos target = origin.relative(direction, distance).above(rise);
                        this.escapePath = flightNavigation.createPath(target, 0);
                        if (reaches(this.escapePath)) {
                            return true;
                        }
                    }
                }
            }
            this.escapePath = flightNavigation.createPath(origin.above(1), 0);
            if (reaches(this.escapePath)) {
                return true;
            }
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                this.escapePath = flightNavigation.createPath(origin.relative(direction, 2), 0);
                if (reaches(this.escapePath)) {
                    return true;
                }
            }
            return false;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        }

        @Override
        public void start() {
<<<<<<< HEAD
            super.start();
            this.perchTime = 0;
            this.vulture.setPerched(false);
        }

        @Override
        public void stop() {
            super.stop();
            this.perchTime = 0;
            this.vulture.setPerched(false);
            if (this.vulture.onGround()) {
                this.vulture.setFlying(false);
            }
        }

        @Override
        public void tick() {
            double x = this.blockPos.getX() + 0.5D;
            double y = this.blockPos.getY() + 1.0D;
            double z = this.blockPos.getZ() + 0.5D;
            if (this.vulture.distanceToSqr(x, y, z) > 1.6D) {
                this.vulture.approach(x, y, z, 1.0D);
                this.vulture.setPerched(false);
                return;
            }
            this.vulture.setPerched(true);
            this.vulture.getNavigation().stop();
            Vec3 perch = new Vec3(x, y, z);
            if (this.vulture.position().distanceToSqr(perch) > 0.04D) {
                this.vulture.setDeltaMovement(
                        perch.subtract(this.vulture.position()).scale(0.3D));
            } else {
                this.vulture.setPos(perch.x, perch.y, perch.z);
                this.vulture.setDeltaMovement(Vec3.ZERO);
            }
            ++this.perchTime;
        }
    }

    private static final class VultureSoarGoal extends Goal {
        private final VultureEntity vulture;

        private double centerX;
        private double centerZ;
        private double altitude;
        private double radius;
        private float direction = 1.0F;
        private boolean landing;
        private int cooldown;

        private VultureSoarGoal(VultureEntity vulture) {
            this.vulture = vulture;
            this.setFlags(EnumSet.of(Flag.MOVE));
            this.cooldown = 40 + vulture.getRandom().nextInt(40);
        }

        @Override
        public boolean canUse() {
            if (this.cooldown > 0) {
                --this.cooldown;
                return false;
            }
            if (this.vulture.isPerched()
                    || this.vulture.isFlying()
                    || !this.vulture.getMainHandItem().isEmpty()) {
                this.cooldown = 40;
                return false;
            }
            LivingEntity target = this.vulture.getTarget();
            if (target != null && this.vulture.distanceToSqr(target) < 256.0D) {
                this.cooldown = 40;
                return false;
            }
            return true;
=======
            this.until = tickCount + 120;
            startleUntil = 0;
            dangerPosition = null;
            if (this.risingFromWater) {
                perch = null;
                setFlying(true);
                flightNavigation.stop();
            } else {
                startFlight(this.escapePath, 1.25D);
            }
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        }

        @Override
        public boolean canContinueToUse() {
<<<<<<< HEAD
            return !this.vulture.isPerched() && (this.vulture.isCruising() || this.landing);
        }

        @Override
        public void start() {
            this.landing = false;
            this.centerX = this.vulture.getX();
            this.centerZ = this.vulture.getZ();
            this.radius = 12.0D + this.vulture.getRandom().nextInt(6);
            this.direction = this.vulture.getRandom().nextBoolean() ? 1.0F : -1.0F;
            Vec3 ground = this.vulture.groundAt(this.centerX, this.centerZ);
            double base = ground != null ? ground.y : this.vulture.getY();
            this.altitude = base + 8.0D + this.vulture.getRandom().nextInt(4);
            this.vulture.startCruise(420 + this.vulture.getRandom().nextInt(280));
            this.vulture.getNavigation().stop();
=======
            return isFlying()
                    && tickCount < this.until
                    && (this.risingFromWater ? getY() < this.waterExitY : !flightNavigation.isDone());
        }

        @Override
        public void tick() {
            if (this.risingFromWater) {
                getMoveControl().setWantedPosition(getX(), this.waterExitY, getZ(), 1.25D);
                Vec3 velocity = getDeltaMovement();
                setDeltaMovement(velocity.x, Math.max(velocity.y, 0.14D), velocity.z);
            }
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        }

        @Override
        public void stop() {
<<<<<<< HEAD
            this.cooldown = 100 + this.vulture.getRandom().nextInt(80);
            this.landing = false;
            if (this.vulture.onGround()) {
                this.vulture.setFlying(false);
            }
        }

        @Override
        public void tick() {
            if (!this.landing && !this.vulture.isCruising()) {
                this.landing = true;
            }
            this.vulture.getNavigation().stop();
            if (this.landing) {
                Vec3 ground = this.vulture.groundAt(this.vulture.getX(), this.vulture.getZ());
                if (ground == null || this.vulture.onGround() || this.vulture.getY() <= ground.y + 1.2D) {
                    this.vulture.setFlying(false);
                    return;
                }
                float yawRad = this.vulture.getYRot() * ((float) Math.PI / 180F);
                this.vulture
                        .getMoveControl()
                        .setWantedPosition(
                                this.vulture.getX() - Mth.sin(yawRad) * 8.0D,
                                ground.y,
                                this.vulture.getZ() + Mth.cos(yawRad) * 8.0D,
                                1.0D);
                return;
            }
            Vec3 point =
                    this.vulture.circlePoint(this.centerX, this.centerZ, this.altitude, this.radius, this.direction);
            this.vulture.getMoveControl().setWantedPosition(point.x, point.y, point.z, 1.0D);
        }
    }

    private static final class VultureLandGoal extends Goal {
        private final VultureEntity vulture;

        private VultureLandGoal(VultureEntity vulture) {
            this.vulture = vulture;
=======
            flightNavigation.stop();
        }
    }

    private final class ScavengeGoal extends Goal {
        private ItemEntity food;
        private Path path;
        private BlockPos foodBlock;
        private boolean airborne;
        private int nextSearchTick;
        private int nextRepathTick;
        private int finishTick;

        private ScavengeGoal() {
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
<<<<<<< HEAD
            return this.vulture.isFlying()
                    && !this.vulture.isPerched()
                    && !this.vulture.isCruising()
                    && this.vulture.getLandCooldown() <= 0;
=======
            if (tickCount < this.nextSearchTick || !this.canScavenge()) {
                return false;
            }
            this.nextSearchTick = tickCount + 10;
            var items = level().getEntitiesOfClass(
                            ItemEntity.class, getBoundingBox().inflate(12.0D, 8.0D, 12.0D), this::isAvailableFood);
            items.sort(Comparator.comparingDouble(VultureEntity.this::distanceToSqr));
            for (ItemEntity item : items) {
                if (this.findPath(item)) {
                    this.food = item;
                    return true;
                }
            }
            return false;
        }

        private boolean findPath(ItemEntity item) {
            this.foodBlock = item.blockPosition();
            if (!isFlying() && !isPerched() && Math.abs(item.getY() - getY()) <= 1.25D) {
                this.path = groundNavigation.createPath(item, 0);
                if (reaches(this.path)) {
                    this.airborne = false;
                    return true;
                }
            }

            this.path = flightNavigation.createPath(this.foodBlock, 0);
            this.airborne = true;
            return reaches(this.path);
        }

        @Override
        public void start() {
            this.nextRepathTick = tickCount + 10;
            this.finishTick = tickCount + 160;
            this.followPath();
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        }

        @Override
        public boolean canContinueToUse() {
<<<<<<< HEAD
            return this.canUse();
=======
            return this.food != null
                    && this.isAvailableFood(this.food)
                    && this.canScavenge()
                    && tickCount < this.finishTick;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        }

        @Override
        public void tick() {
<<<<<<< HEAD
            Vec3 ground = this.vulture.groundAt(this.vulture.getX(), this.vulture.getZ());
            if (ground == null) {
                this.vulture
                        .getMoveControl()
                        .setWantedPosition(this.vulture.getX() + 6.0D, this.vulture.getY(), this.vulture.getZ(), 1.0D);
                return;
            }
            if (this.vulture.onGround() || this.vulture.getY() <= ground.y + 1.15D) {
                this.vulture.setFlying(false);
                return;
            }
            this.vulture.getNavigation().stop();
            this.vulture.getMoveControl().setWantedPosition(ground.x, ground.y, ground.z, 1.0D);
        }
    }

    private static final class VultureWalkGoal extends WaterAvoidingRandomStrollGoal {
        private final VultureEntity vulture;

        private VultureWalkGoal(VultureEntity vulture) {
            super(vulture, 1.0D);
            this.vulture = vulture;
=======
            if (tickCount >= this.nextRepathTick && !this.food.blockPosition().equals(this.foodBlock)) {
                this.nextRepathTick = tickCount + 10;
                if (this.findPath(this.food)) {
                    this.followPath();
                } else {
                    this.finishTick = tickCount;
                }
            } else if (getNavigation().isDone()) {
                if (this.airborne && isNearFeet(this.foodBlock) && fitsAt(this.foodBlock)) {
                    // The flight path ends at a block center. Close the last gap to the item itself.
                    getMoveControl().setWantedPosition(this.food.getX(), this.food.getY(), this.food.getZ(), 0.65D);
                    this.finishTick = Math.min(this.finishTick, tickCount + 15);
                } else {
                    this.finishTick = tickCount;
                }
            }
        }

        private void followPath() {
            if (this.airborne) {
                startFlight(this.path, 1.1D);
            } else {
                groundNavigation.moveTo(this.path, 1.1D);
            }
        }

        @Override
        public void stop() {
            this.food = null;
            this.path = null;
            getNavigation().stop();
        }

        private boolean canScavenge() {
            return getTarget() == null
                    && getMainHandItem().isEmpty()
                    && canPickUpLoot()
                    && ForgeEventFactory.getMobGriefingEvent(level(), VultureEntity.this);
        }

        private boolean isAvailableFood(ItemEntity item) {
            return item.isAlive() && !item.hasPickUpDelay() && SCAVENGE_FOOD.test(item.getItem());
        }
    }

    private final class PerchGoal extends MoveToBlockGoal {
        private Path path;
        private int restUntil;
        private int approachUntil;

        private PerchGoal() {
            super(VultureEntity.this, 1.0D, 10, 5);
        }

        @Override
        protected boolean isValidTarget(LevelReader reader, BlockPos pos) {
            return isPerch(pos);
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        }

        @Override
        public boolean canUse() {
<<<<<<< HEAD
            return !this.vulture.isFlying()
                    && !this.vulture.isPerched()
                    && this.vulture.getTarget() == null
                    && this.vulture.getMainHandItem().isEmpty()
                    && super.canUse();
=======
            if (tickCount < perchCooldownUntil
                    || getTarget() != null
                    || !getMainHandItem().isEmpty()
                    || !super.canUse()) {
                return false;
            }
            this.path = flightNavigation.createPath(this.blockPos.above(), 0);
            return isNearFeet(this.blockPos.above()) || reaches(this.path);
        }

        @Override
        public void start() {
            this.approachUntil = tickCount + 140;
            if (isNearFeet(this.blockPos.above())) {
                this.settle();
            } else {
                startFlight(this.path, 1.0D);
            }
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        }

        @Override
        public boolean canContinueToUse() {
<<<<<<< HEAD
            return !this.vulture.isFlying() && !this.vulture.isPerched() && super.canContinueToUse();
        }
    }

    /** Sets a full forward glide toward the point. Height only trims the path up or down. */
    private static final class VultureSoarMoveControl extends MoveControl {
        private final VultureEntity vulture;

        private VultureSoarMoveControl(VultureEntity vulture) {
            super(vulture);
            this.vulture = vulture;
=======
            return tickCount >= perchCooldownUntil
                    && getTarget() == null
                    && getMainHandItem().isEmpty()
                    && isPerch(this.blockPos)
                    && (isPerched()
                            ? tickCount < this.restUntil && isNearFeet(this.blockPos.above())
                            : tickCount < this.approachUntil
                                    && (!flightNavigation.isDone() || isNearFeet(this.blockPos.above())));
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        }

        @Override
        public void tick() {
<<<<<<< HEAD
            if (this.operation != Operation.MOVE_TO) {
                return;
            }
            this.vulture.glideToward(this.wantedX, this.wantedY, this.wantedZ);
            double dx = this.wantedX - this.vulture.getX();
            double dy = this.wantedY - this.vulture.getY();
            double dz = this.wantedZ - this.vulture.getZ();
            if (dx * dx + dy * dy + dz * dz < 4.0D) {
                this.operation = Operation.WAIT;
            }
        }
=======
            if (!isPerched() && isNearFeet(this.blockPos.above())) {
                this.settle();
            }
        }

        private void settle() {
            perch = this.blockPos.immutable();
            this.restUntil = tickCount + 100 + random.nextInt(201);
            placeFeet(perch.above());
            setFlying(false);
        }

        @Override
        public void stop() {
            perch = null;
            setNoGravity(isFlying());
            this.nextStartTick = reducedTickDelay(160);
            getNavigation().stop();
        }
    }

    private final class CircleGoal extends Goal {
        private final boolean combat;
        private LivingEntity circlingTarget;
        private BlockPos center;
        private int altitude;
        private int radius;
        private int until;
        private double angle;
        private double turn;
        private int nextTakeoff = 80 + random.nextInt(80);
        private Path path;

        private CircleGoal(boolean combat) {
            this.combat = combat;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = getTarget();
            if (tickCount < this.nextTakeoff
                    || !getMainHandItem().isEmpty()
                    || this.combat != (target != null)
                    || (!onGround() && !(this.combat && isFlying()) && !isPerched())) {
                return false;
            }
            if (target != null && (distanceToSqr(target) <= 36.0D || (!isFlying() && random.nextInt(20) != 0))) {
                return false;
            }
            if (!this.combat && (isFlying() || isPerched())) {
                return false;
            }
            this.circlingTarget = target;
            this.center = blockPosition();
            this.altitude = getBlockY() + 8 + random.nextInt(4);
            this.radius = 10 + random.nextInt(5);
            this.angle = random.nextDouble() * Math.PI * 2.0D;
            this.turn = random.nextBoolean() ? Math.PI / 4.0D : -Math.PI / 4.0D;
            this.path =
                    flightNavigation.createPath(new BlockPos(this.center.getX(), this.altitude, this.center.getZ()), 0);
            this.nextTakeoff = tickCount + 140;
            return reaches(this.path);
        }

        @Override
        public void start() {
            this.until = tickCount + (this.combat ? 360 + random.nextInt(200) : 420 + random.nextInt(280));
            startFlight(this.path, 0.9D);
        }

        @Override
        public boolean canContinueToUse() {
            return isFlying()
                    && tickCount < this.until
                    && getTarget() == this.circlingTarget
                    && getMainHandItem().isEmpty();
        }

        @Override
        public void tick() {
            if (flightNavigation.isDone()) {
                Path next = this.nextWaypoint();
                if (!reaches(next) || !flightNavigation.moveTo(next, 0.9D)) {
                    this.until = tickCount;
                }
            }
        }

        @Override
        public void stop() {
            flightNavigation.stop();
            this.nextTakeoff = tickCount + 140;
        }

        private Path nextWaypoint() {
            this.angle += this.turn;
            if (this.circlingTarget != null) {
                this.center = this.circlingTarget.blockPosition();
                this.altitude = this.center.getY() + 9;
            }
            return flightNavigation.createPath(
                    BlockPos.containing(
                            this.center.getX() + this.radius * Math.cos(this.angle),
                            this.altitude,
                            this.center.getZ() + this.radius * Math.sin(this.angle)),
                    0);
        }
    }

    private final class LandGoal extends Goal {
        private BlockPos feet;
        private Path path;
        private int finishTick;
        private int nextSearchTick;

        private LandGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (!isFlying() || tickCount < this.nextSearchTick) {
                return false;
            }
            this.nextSearchTick = tickCount + 20;
            LivingEntity target = getTarget();
            if (target != null && this.findLandingSite(target.blockPosition(), 2, 3)) {
                return true;
            }
            return this.findLandingSite(blockPosition(), 4, 24);
        }

        private boolean findLandingSite(BlockPos center, int radius, int depth) {
            int bottom = Math.max(level().getMinBuildHeight() + 1, center.getY() - depth);
            for (BlockPos column : BlockPos.spiralAround(center, radius, Direction.EAST, Direction.SOUTH)) {
                for (int y = center.getY() + 1; y >= bottom; y--) {
                    BlockPos candidate = new BlockPos(column.getX(), y, column.getZ());
                    if (!isLandingSite(candidate)) {
                        continue;
                    }
                    Path landingPath = flightNavigation.createPath(candidate, 0);
                    if (isNearFeet(candidate) || reaches(landingPath)) {
                        this.feet = candidate;
                        this.path = landingPath;
                        return true;
                    }
                }
            }
            return false;
        }

        @Override
        public void start() {
            this.finishTick = tickCount + 140;
            if (isNearFeet(this.feet)) {
                this.touchDown();
            } else {
                flightNavigation.moveTo(this.path, 0.85D);
            }
        }

        @Override
        public boolean canContinueToUse() {
            return isFlying() && tickCount < this.finishTick && (!flightNavigation.isDone() || isNearFeet(this.feet));
        }

        @Override
        public void tick() {
            if (isNearFeet(this.feet) && isLandingSite(this.feet)) {
                this.touchDown();
            }
        }

        private void touchDown() {
            placeFeet(this.feet);
            setFlying(false);
        }

        @Override
        public void stop() {
            flightNavigation.stop();
        }
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }
}
