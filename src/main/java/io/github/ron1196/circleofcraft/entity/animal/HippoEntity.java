package io.github.ron1196.circleofcraft.entity.animal;

import io.github.ron1196.circleofcraft.entity.ai.AmbientAvoidGoal;
import io.github.ron1196.circleofcraft.quest.CharacterSpeech;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.AmphibiousPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.NotNull;

public class HippoEntity extends ModAnimal {

    public static final float BABY_SCALE = 0.5F;
    public static final float SHADOW_RADIUS = 1.0F;

    public final AnimationState landIdle = new AnimationState();
    public final AnimationState swimIdle = new AnimationState();
    public final AnimationState bite = new AnimationState();
    private int biteEndTick;

    public HippoEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
        this.moveControl = new SmoothSwimmingMoveControl(this, 45, 10, 1.0F, 1.0F, true);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        // Swimming navigation already controls vertical movement.
        this.goalSelector.removeAllGoals(goal -> goal instanceof FloatGoal);
        this.goalSelector.addGoal(1, new AmbientAvoidGoal(this) {
            @Override
            public boolean canUse() {
                return HippoEntity.this.isBaby() && super.canUse();
            }
        });
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.15, false));
        this.goalSelector.addGoal(5, new RandomSwimmingGoal(this, 1.0, 40));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        addTemptGoal(3, 1.0, Items.MELON_SLICE);
    }

    @Override
    protected @NotNull PathNavigation createNavigation(@NotNull Level level) {
        return new AmphibiousPathNavigation(this, level);
    }

    @Override
    public boolean canAttack(@NotNull LivingEntity target) {
        return !isBaby() && super.canAttack(target);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            boolean stationary = this.walkAnimation.speed() < 0.05F;
            this.landIdle.animateWhen(stationary && !isInWater(), this.tickCount);
            this.swimIdle.animateWhen(stationary && isInWater(), this.tickCount);
            if (this.swinging && this.swingTime == 1) {
                this.bite.start(this.tickCount);
                this.biteEndTick = this.tickCount + 20;
            } else if (this.tickCount >= this.biteEndTick) {
                this.bite.stop();
            }
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ModAnimal.createLKAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 36.0)
                .add(Attributes.MOVEMENT_SPEED, 0.16)
                .add(Attributes.ATTACK_DAMAGE, 6.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.4);
    }

    public static boolean checkHippoSpawnRules(
            EntityType<? extends Animal> type,
            ServerLevelAccessor level,
            MobSpawnType reason,
            BlockPos pos,
            RandomSource random) {
        if (level.getFluidState(pos).is(FluidTags.WATER)) {
            return level.getFluidState(pos.above()).is(FluidTags.WATER) && level.getRawBrightness(pos, 0) > 8;
        }
        return Animal.checkAnimalSpawnRules(type, level, reason, pos, random);
    }

    @Override
    public boolean checkSpawnObstruction(@NotNull LevelReader level) {
        return level.isUnobstructed(this);
    }

    @Override
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    public boolean isFood(@NotNull ItemStack stack) {
        return stack.is(Items.MELON_SLICE);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob mate) {
        return EntityTypes.HIPPO.get().create(level);
    }

    /** Opens jaws in a bellowing cheer during Pride Rock ceremonies. */
    public void playCeremonyCheer() {
        this.swing(InteractionHand.MAIN_HAND);
    }

    @Override
    protected CharacterSpeech getCharacterSpeech() {
        return CharacterSpeech.HIPPO;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.POLAR_BEAR_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource source) {
        return SoundEvents.POLAR_BEAR_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.POLAR_BEAR_DEATH;
    }
}
