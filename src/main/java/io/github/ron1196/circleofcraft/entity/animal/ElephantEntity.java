package io.github.ron1196.circleofcraft.entity.animal;

import io.github.ron1196.circleofcraft.entity.ai.AmbientAvoidGoal;
import io.github.ron1196.circleofcraft.quest.CharacterSpeech;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class ElephantEntity extends ModAnimal {

    public static final float BABY_SCALE = 0.45F;
    public static final float SHADOW_RADIUS = 1.4F;

    private static final byte TRUMPET_EVENT = 66;
    private static final int TRUMPET_DURATION = 40;

    private int nextTrumpetTick;
    private int trumpetStartedAt = -TRUMPET_DURATION;

    public ElephantEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
        nextTrumpetTick = 80 + this.random.nextInt(160);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        addTemptGoal(3, 1.0, Items.WHEAT, ModItems.CORN.get());
        this.goalSelector.addGoal(1, new AmbientAvoidGoal(this) {
            @Override
            public boolean canUse() {
                return ElephantEntity.this.isBaby() && super.canUse();
            }
        });
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.1, false));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()
                && this.isAlive()
                && this.tickCount >= this.nextTrumpetTick
                && this.getNavigation().isDone()
                && this.getTarget() == null) {
            raiseTrunk();
            this.playSound(ModSoundEvents.ELEPHANT_TRUMPET.get(), this.getSoundVolume(), this.getVoicePitch());
        }
    }

    /** Animate the trunk separately so the ceremony can mix its own chorus. */
    public void raiseTrunk() {
        level().broadcastEntityEvent(this, TRUMPET_EVENT);
        nextTrumpetTick = tickCount + 200 + random.nextInt(160);
    }

    @Override
    public void handleEntityEvent(byte event) {
        if (event == TRUMPET_EVENT) {
            this.trumpetStartedAt = this.tickCount;
        } else {
            super.handleEntityEvent(event);
        }
    }

    public float getTrumpetProgress(float ageInTicks) {
        float elapsed = ageInTicks - this.trumpetStartedAt;
        return elapsed >= 0.0F && elapsed < TRUMPET_DURATION ? elapsed / TRUMPET_DURATION : 0.0F;
    }

    @Override
    public boolean canAttack(@NotNull LivingEntity target) {
        return !isBaby() && super.canAttack(target);
    }

    @Override
    protected CharacterSpeech getCharacterSpeech() {
        return CharacterSpeech.ELEPHANT;
    }

    @Override
    protected boolean canAddPassenger(@NotNull Entity passenger) {
        return false;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ModAnimal.createLKAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 40.0)
                .add(Attributes.MOVEMENT_SPEED, 0.16)
                .add(Attributes.ATTACK_DAMAGE, 7.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6);
    }

    @Override
    public boolean isFood(@NotNull ItemStack stack) {
        return stack.is(Items.WHEAT) || stack.is(ModItems.CORN.get());
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob mate) {
        return EntityTypes.ELEPHANT.get().create(level);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return ModSoundEvents.ELEPHANT_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource source) {
        return ModSoundEvents.ELEPHANT_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return ModSoundEvents.ELEPHANT_DEATH.get();
    }

    @Override
    protected void playStepSound(@NotNull BlockPos pos, @NotNull BlockState state) {
        if (this.isBaby()) {
            super.playStepSound(pos, state);
        } else {
            this.playSound(ModSoundEvents.ELEPHANT_STEP.get(), 0.2F, 1.0F);
        }
    }
}
