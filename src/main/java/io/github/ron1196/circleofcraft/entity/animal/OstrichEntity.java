package io.github.ron1196.circleofcraft.entity.animal;

import io.github.ron1196.circleofcraft.entity.HerdAnimations;
import io.github.ron1196.circleofcraft.entity.ai.AmbientAvoidGoal;
import io.github.ron1196.circleofcraft.entity.ai.AmbientPanicGoal;
import io.github.ron1196.circleofcraft.registry.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class OstrichEntity extends ModAnimal {

    public static final float BABY_SCALE = 0.5F;
    public static final float SHADOW_RADIUS = 0.5F;

    private static final byte FLAP_EVENT = 67;
    private static final int FLAP_DURATION = 22;

    public final AnimationState idle = new AnimationState();
    public final AnimationState flap = new AnimationState();
    private int flapEndTick = -1;

    public OstrichEntity(EntityType<? extends Animal> type, Level level) {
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

    /** Plays the wing-flapping cheer clip (used during Pride Rock ceremonies). */
    public void flapWings() {
        this.level().broadcastEntityEvent(this, FLAP_EVENT);
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == FLAP_EVENT) {
            this.flap.start(this.tickCount);
            this.flapEndTick = this.tickCount + FLAP_DURATION;
        } else {
            super.handleEntityEvent(event);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            if (this.flapEndTick >= 0 && this.tickCount >= this.flapEndTick) {
                this.flap.stop();
                this.flapEndTick = -1;
            }
            boolean moving = HerdAnimations.isMovingClient(this);
            this.idle.animateWhen(!moving && !this.flap.isStarted(), this.tickCount);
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
    public OstrichEntity getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob mate) {
        return getType().create(level) instanceof OstrichEntity chick ? chick : null;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.CHICKEN_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource source) {
        return SoundEvents.CHICKEN_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.CHICKEN_DEATH;
    }
}
