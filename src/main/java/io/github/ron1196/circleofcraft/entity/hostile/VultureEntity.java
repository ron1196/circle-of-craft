package io.github.ron1196.circleofcraft.entity.hostile;

import io.github.ron1196.circleofcraft.registry.ModBlocks;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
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
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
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
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class VultureEntity extends Monster {
    private static final Ingredient SCAVENGE_FOOD = Ingredient.of(
            Items.ROTTEN_FLESH, Items.BEEF, Items.CHICKEN, Items.PORKCHOP, Items.MUTTON, Items.RABBIT, Items.COD);
    private static final int EAT_TICKS = 160;
    private static final String SCAVENGING_INITIALIZED = "ScavengingInitialized";

    private final PathNavigation groundNavigation;
    private final FlyingPathNavigation flightNavigation;
    private final MoveControl groundControl;
    private final FlyingMoveControl flightControl;
    private int heldFoodTicks;
    private boolean flying;
    private BlockPos perch;

    public VultureEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.setCanPickUpLoot(true);
        this.groundNavigation = this.getNavigation();
        this.groundControl = this.getMoveControl();
        this.flightNavigation = new FlyingPathNavigation(this, level);
        this.flightControl = new FlyingMoveControl(this, 40, true);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, false) {
            @Override
            public boolean canUse() {
                return !isFlying() && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return !isFlying() && super.canContinueToUse();
            }
        });
        this.goalSelector.addGoal(2, new ScavengeGoal());
        this.goalSelector.addGoal(3, new PerchGoal());
        this.goalSelector.addGoal(4, new CircleGoal());
        this.goalSelector.addGoal(5, new LandGoal());
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 1.0) {
            @Override
            public boolean canUse() {
                return !isFlying() && super.canUse();
            }

            @Override
            public boolean canContinueToUse() {
                return !isFlying() && super.canContinueToUse();
            }
        });
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(
                1,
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
    }

    @Override
    public void aiStep() {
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
        }
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean(SCAVENGING_INITIALIZED, true);
        tag.putBoolean("Flying", this.isFlying());
        tag.putBoolean("Perched", this.isPerched());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.perch = null;
        // Recheck a saved perch with the current world blocks before settling again.
        this.setFlying(tag.getBoolean("Flying") || tag.getBoolean("Perched"));
        if (!tag.getBoolean(SCAVENGING_INITIALIZED)) {
            this.setCanPickUpLoot(true);
        }
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, @NotNull DamageSource source) {
        return super.causeFallDamage(fallDistance, multiplier * 0.5F, source);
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

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 16.0)
                .add(Attributes.ATTACK_DAMAGE, 3.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FLYING_SPEED, 0.25);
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
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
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
        }

        @Override
        public boolean canContinueToUse() {
            return this.food != null
                    && this.isAvailableFood(this.food)
                    && this.canScavenge()
                    && tickCount < this.finishTick;
        }

        @Override
        public void tick() {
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
        }

        @Override
        public boolean canUse() {
            if (getTarget() != null || !getMainHandItem().isEmpty() || !super.canUse()) {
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
        }

        @Override
        public boolean canContinueToUse() {
            return getTarget() == null
                    && getMainHandItem().isEmpty()
                    && isPerch(this.blockPos)
                    && (isPerched()
                            ? tickCount < this.restUntil && isNearFeet(this.blockPos.above())
                            : tickCount < this.approachUntil
                                    && (!flightNavigation.isDone() || isNearFeet(this.blockPos.above())));
        }

        @Override
        public void tick() {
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
        private BlockPos center;
        private int altitude;
        private int radius;
        private int until;
        private double angle;
        private double turn;
        private int nextTakeoff = 80 + random.nextInt(80);
        private Path path;

        private CircleGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (tickCount < this.nextTakeoff
                    || !onGround()
                    || isFlying()
                    || isPerched()
                    || getTarget() != null
                    || !getMainHandItem().isEmpty()) {
                return false;
            }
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
            this.until = tickCount + 420 + random.nextInt(280);
            startFlight(this.path, 0.9D);
        }

        @Override
        public boolean canContinueToUse() {
            return isFlying()
                    && tickCount < this.until
                    && getTarget() == null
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
            for (BlockPos column : BlockPos.spiralAround(blockPosition(), 4, Direction.EAST, Direction.SOUTH)) {
                int bottom = Math.max(level().getMinBuildHeight() + 1, getBlockY() - 24);
                for (int y = getBlockY() + 1; y >= bottom; y--) {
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
    }
}
