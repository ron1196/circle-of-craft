package io.github.ron1196.circleofcraft.entity.animal;

import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import java.util.EnumSet;
import javax.annotation.Nullable;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class FlamingoEntity extends ModAnimal {

    public static final float BABY_SCALE = 0.3F; // chicks are small fluffy things
    public static final float SHADOW_RADIUS = 0.3F;
    private static final int POSE_TICKS = 70;

    private static final EntityDataAccessor<Boolean> DATA_STANDING =
            SynchedEntityData.defineId(FlamingoEntity.class, EntityDataSerializers.BOOLEAN);

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState standAnimationState = new AnimationState();
    private int idleAnimationTimeout;

    public FlamingoEntity(EntityType<? extends net.minecraft.world.entity.animal.Animal> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_STANDING, false);
    }

    public boolean isStanding() {
        return this.entityData.get(DATA_STANDING);
    }

    public void setStanding(boolean standing) {
        this.entityData.set(DATA_STANDING, standing);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.5));
        addTemptGoal(3, 1.0, Items.COD, Items.SALMON);
        this.goalSelector.addGoal(5, new OneLegPoseGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.standAnimationState.animateWhen(this.isStanding(), this.tickCount);
            if (this.idleAnimationTimeout <= 0) {
                this.idleAnimationTimeout = this.random.nextInt(40) + 80;
                this.idleAnimationState.start(this.tickCount);
            } else {
                this.idleAnimationTimeout--;
            }
        }
    }

    /**
     * Holds still on one leg for the pose clip. Panic and tempting still interrupt it.
     */
    private static class OneLegPoseGoal extends Goal {
        private final FlamingoEntity flamingo;
        private int ticks;

        private OneLegPoseGoal(FlamingoEntity flamingo) {
            this.flamingo = flamingo;
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP));
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public boolean canUse() {
            return this.flamingo.onGround()
                    && !this.flamingo.isInWater()
                    && this.flamingo.getDeltaMovement().horizontalDistanceSqr() < 0.01D
                    && this.flamingo.getRandom().nextInt(200) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return this.ticks < POSE_TICKS && this.flamingo.onGround() && !this.flamingo.isInWater();
        }

        @Override
        public void start() {
            this.ticks = 0;
            this.flamingo.setStanding(true);
            this.flamingo.getNavigation().stop();
        }

        @Override
        public void tick() {
            this.ticks++;
            this.flamingo.getNavigation().stop();
        }

        @Override
        public void stop() {
            this.ticks = 0;
            this.flamingo.setStanding(false);
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ModAnimal.createLKAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 10.0)
                .add(Attributes.MOVEMENT_SPEED, 0.2);
    }

    @Override
    protected @NotNull SoundEvent getAmbientSound() {
        return ModSoundEvents.FLAMINGO_AMBIENT.get();
    }

    @Override
    protected @NotNull SoundEvent getHurtSound(@NotNull DamageSource source) {
        return ModSoundEvents.FLAMINGO_HURT.get();
    }

    @Override
    protected @NotNull SoundEvent getDeathSound() {
        return ModSoundEvents.FLAMINGO_DEATH.get();
    }

    @Override
    public boolean isFood(@NotNull ItemStack stack) {
        return stack.is(Items.COD) || stack.is(Items.SALMON);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob mate) {
        return EntityTypes.FLAMINGO.get().create(level);
    }

    @Override
    protected ItemStack getQuestReward() {
        return new ItemStack(Items.PINK_DYE, 3 + QUEST_RANDOM.nextInt(4));
    }
}
