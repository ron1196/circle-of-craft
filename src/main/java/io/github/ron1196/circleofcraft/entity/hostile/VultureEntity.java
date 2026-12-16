package io.github.ron1196.circleofcraft.entity.hostile;

import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import java.util.Comparator;
import java.util.EnumSet;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.NotNull;

public class VultureEntity extends Monster {
    private static final Ingredient SCAVENGE_FOOD = Ingredient.of(
            Items.ROTTEN_FLESH, Items.BEEF, Items.CHICKEN, Items.PORKCHOP, Items.MUTTON, Items.RABBIT, Items.COD);
    private static final int EAT_TICKS = 160;
    private static final String SCAVENGING_INITIALIZED = "ScavengingInitialized";

    private int heldFoodTicks;

    public VultureEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.setCanPickUpLoot(true);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2, false));
        this.goalSelector.addGoal(2, new ScavengeGoal());
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(
                1,
                new NearestAttackableTargetGoal<>(
                        this, Player.class, true, player -> !SCAVENGE_FOOD.test(this.getMainHandItem())));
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
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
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
                .add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    private final class ScavengeGoal extends Goal {
        private ItemEntity food;
        private Path path;
        private int nextSearchTick;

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
                            ItemEntity.class, getBoundingBox().inflate(12.0D, 3.0D, 12.0D), this::isAvailableFood);
            items.sort(Comparator.comparingDouble(VultureEntity.this::distanceToSqr));
            for (ItemEntity item : items) {
                Path candidate = getNavigation().createPath(item, 0);
                if (candidate != null && candidate.canReach()) {
                    this.food = item;
                    this.path = candidate;
                    return true;
                }
            }
            return false;
        }

        @Override
        public boolean canContinueToUse() {
            return this.food != null
                    && this.isAvailableFood(this.food)
                    && !getNavigation().isDone()
                    && this.canScavenge();
        }

        @Override
        public void start() {
            getNavigation().moveTo(this.path, 1.1D);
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
}
