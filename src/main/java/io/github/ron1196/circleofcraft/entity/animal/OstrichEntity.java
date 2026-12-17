package io.github.ron1196.circleofcraft.entity.animal;

import io.github.ron1196.circleofcraft.entity.ai.AmbientAvoidGoal;
import io.github.ron1196.circleofcraft.entity.ai.AmbientPanicGoal;
<<<<<<< HEAD
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import javax.annotation.Nullable;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
=======
import io.github.ron1196.circleofcraft.registry.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
<<<<<<< HEAD
=======
import net.minecraft.world.entity.animal.Animal;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
<<<<<<< HEAD
=======
import org.jetbrains.annotations.Nullable;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a

public class OstrichEntity extends ModAnimal {

    public static final float BABY_SCALE = 0.5F;
    public static final float SHADOW_RADIUS = 0.5F;

    public final AnimationState idle = new AnimationState();

<<<<<<< HEAD
    public OstrichEntity(EntityType<? extends net.minecraft.world.entity.animal.Animal> type, Level level) {
=======
    public OstrichEntity(EntityType<? extends Animal> type, Level level) {
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new AmbientPanicGoal(this));
        this.goalSelector.addGoal(2, new AmbientAvoidGoal(this));
        addTemptGoal(3, 1.1, Items.WHEAT_SEEDS, Items.WHEAT, ModItems.CORN.get());
    }

    @Override
    protected boolean canAddPassenger(@NotNull Entity passenger) {
        return false;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            boolean moving = this.getDeltaMovement().horizontalDistanceSqr() > 2.5E-7;
            this.idle.animateWhen(!moving, this.tickCount);
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ModAnimal.createLKAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 12.0)
                .add(Attributes.MOVEMENT_SPEED, 0.32);
    }

    @Override
    public boolean isFood(@NotNull ItemStack stack) {
        return stack.is(Items.WHEAT_SEEDS) || stack.is(Items.WHEAT) || stack.is(ModItems.CORN.get());
    }

    @Nullable
    @Override
<<<<<<< HEAD
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob mate) {
        return EntityTypes.OSTRICH.get().create(level);
=======
    public OstrichEntity getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob mate) {
        return getType().create(level) instanceof OstrichEntity chick ? chick : null;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.CHICKEN_AMBIENT;
    }

    @Override
<<<<<<< HEAD
    protected SoundEvent getHurtSound(@NotNull net.minecraft.world.damagesource.DamageSource source) {
=======
    protected SoundEvent getHurtSound(@NotNull DamageSource source) {
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        return SoundEvents.CHICKEN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.CHICKEN_DEATH;
    }
}
