package io.github.ron1196.circleofcraft.entity.animal;

import io.github.ron1196.circleofcraft.quest.CharacterSpeech;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import javax.annotation.Nullable;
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
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class WarthogEntity extends ModAnimal {

    public static final float BABY_SCALE = 0.5F;
    public static final float SHADOW_RADIUS = 0.6F;

    private final AnimationState idleAnimation = new AnimationState();
    private final AnimationState walkAnimation = new AnimationState();
    private final AnimationState runAnimation = new AnimationState();
    private final AnimationState attackAnimation = new AnimationState();

    public WarthogEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }

    public AnimationState idleAnimation() {
        return this.idleAnimation;
    }

    public AnimationState walkAnimation() {
        return this.walkAnimation;
    }

    public AnimationState runAnimation() {
        return this.runAnimation;
    }

    public AnimationState attackAnimation() {
        return this.attackAnimation;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        addTemptGoal(3, 1.0, ModItems.BUG.get(), ModItems.CORN.get(), Items.CARROT, Items.POTATO);
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.25, false));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ModAnimal.createLKAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 14.0)
                .add(Attributes.MOVEMENT_SPEED, 0.24)
                .add(Attributes.ATTACK_DAMAGE, 3.0);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            float walkSpeed = super.walkAnimation.speed();
            double velSq = this.getDeltaMovement().horizontalDistanceSqr();
            boolean moving = walkSpeed > 0.03F || velSq > 1.0E-5D;
            boolean running = moving && (this.isSprinting() || walkSpeed > 0.72F || velSq > 0.025D);
            this.idleAnimation.animateWhen(!moving, this.tickCount);
            this.walkAnimation.animateWhen(moving && !running, this.tickCount);
            this.runAnimation.animateWhen(running, this.tickCount);
            this.attackAnimation.animateWhen(this.swinging, this.tickCount);
        }
    }

    @Override
    public boolean doHurtTarget(@NotNull Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit) {
            this.swing(this.getUsedItemHand());
        }
        return hit;
    }

    @Override
    protected @NotNull SoundEvent getAmbientSound() {
        return SoundEvents.PIG_AMBIENT;
    }

    @Override
    protected @NotNull SoundEvent getHurtSound(@NotNull DamageSource source) {
        return SoundEvents.PIG_HURT;
    }

    @Override
    protected @NotNull SoundEvent getDeathSound() {
        return SoundEvents.PIG_DEATH;
    }

    @Override
    protected CharacterSpeech getCharacterSpeech() {
        return CharacterSpeech.WARTHOG;
    }

    @Override
    public boolean isFood(@NotNull ItemStack stack) {
        return stack.is(ModItems.BUG.get())
                || stack.is(ModItems.CORN.get())
                || stack.is(Items.CARROT)
                || stack.is(Items.POTATO);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob mate) {
        return EntityTypes.WARTHOG.get().create(level);
    }
}
