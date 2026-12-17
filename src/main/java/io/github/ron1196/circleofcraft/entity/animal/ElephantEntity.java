package io.github.ron1196.circleofcraft.entity.animal;

<<<<<<< HEAD
=======
import io.github.ron1196.circleofcraft.entity.ai.AmbientAvoidGoal;
import io.github.ron1196.circleofcraft.quest.CharacterSpeech;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
<<<<<<< HEAD
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
=======
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
<<<<<<< HEAD
=======
import net.minecraft.world.entity.animal.Animal;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class ElephantEntity extends ModAnimal {

    public static final float BABY_SCALE = 0.45F;
    public static final float SHADOW_RADIUS = 1.4F;

<<<<<<< HEAD
    public ElephantEntity(EntityType<? extends net.minecraft.world.entity.animal.Animal> type, Level level) {
        super(type, level);
=======
    private static final byte TRUMPET_EVENT = 66;
    private static final int TRUMPET_DURATION = 40;

    private int nextTrumpetTick;
    private int trumpetStartedAt = -TRUMPET_DURATION;

    public ElephantEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
        nextTrumpetTick = 80 + this.random.nextInt(160);
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        addTemptGoal(3, 1.0, Items.WHEAT, ModItems.CORN.get());
<<<<<<< HEAD
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.1, false));
=======
        this.goalSelector.addGoal(1, new AmbientAvoidGoal(this) {
            @Override
            public boolean canUse() {
                return ElephantEntity.this.isBaby() && super.canUse();
            }
        });
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.1, false));
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()
<<<<<<< HEAD
                && this.tickCount > 0
                && this.tickCount % 200 == 0
                && this.getDeltaMovement().horizontalDistanceSqr() < 0.01D) {
            this.playSound(ModSoundEvents.ELEPHANT_TRUMPET.get(), this.getSoundVolume(), this.getVoicePitch());
=======
                && this.isAlive()
                && this.tickCount >= this.nextTrumpetTick
                && this.getNavigation().isDone()
                && this.getTarget() == null) {
            this.level().broadcastEntityEvent(this, TRUMPET_EVENT);
            this.playSound(ModSoundEvents.ELEPHANT_TRUMPET.get(), this.getSoundVolume(), this.getVoicePitch());
            this.nextTrumpetTick = this.tickCount + 200 + this.random.nextInt(160);
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        }
    }

    @Override
<<<<<<< HEAD
=======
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
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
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
<<<<<<< HEAD
    protected SoundEvent getHurtSound(@NotNull net.minecraft.world.damagesource.DamageSource source) {
=======
    protected SoundEvent getHurtSound(@NotNull DamageSource source) {
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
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
