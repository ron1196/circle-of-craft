package io.github.ron1196.circleofcraft.entity.animal;

import io.github.ron1196.circleofcraft.quest.CharacterSpeech;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import javax.annotation.Nullable;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class ToucanEntity extends ModAnimal {

    public static final float BABY_SCALE = 0.4F;
    public static final float SHADOW_RADIUS = 0.25F;

    private static final EntityDataAccessor<Integer> DATA_PECK =
            SynchedEntityData.defineId(ToucanEntity.class, EntityDataSerializers.INT);

    public float flyProgress;
    public float prevFlyProgress;
    public float peckProgress;
    public float prevPeckProgress;

    public ToucanEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(@NotNull SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_PECK, 0);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.5));
        addTemptGoal(
                3, 1.0, Items.WHEAT_SEEDS, ModItems.CORN_KERNELS.get(), ModItems.MANGO.get(), ModItems.BANANA.get());
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ModAnimal.createLKAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 8.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    @Override
    public void tick() {
        super.tick();
        this.prevFlyProgress = this.flyProgress;
        this.prevPeckProgress = this.peckProgress;
        boolean airborne = !this.onGround() && !this.isInWater();
        if (airborne) {
            if (this.flyProgress < 5.0F) {
                this.flyProgress++;
            }
            Vec3 movement = this.getDeltaMovement();
            if (movement.y < 0.0D) {
                this.setDeltaMovement(movement.multiply(1.0D, 0.6D, 1.0D));
            }
        } else if (this.flyProgress > 0.0F) {
            this.flyProgress--;
        }
        int peck = this.entityData.get(DATA_PECK);
        if (peck > 0) {
            if (this.peckProgress < 5.0F) {
                this.peckProgress++;
            }
        } else if (this.peckProgress > 0.0F) {
            this.peckProgress--;
        }
        if (!this.level().isClientSide) {
            if (peck > 0) {
                this.entityData.set(DATA_PECK, peck - 1);
            } else if (this.onGround()
                    && this.getDeltaMovement().horizontalDistanceSqr() < 0.01D
                    && this.random.nextInt(90) == 0) {
                this.entityData.set(DATA_PECK, 7);
            }
        }
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, @NotNull DamageSource source) {
        return false;
    }

    @Override
    protected @NotNull SoundEvent getAmbientSound() {
        return SoundEvents.PARROT_AMBIENT;
    }

    @Override
    protected @NotNull SoundEvent getHurtSound(@NotNull DamageSource source) {
        return SoundEvents.PARROT_HURT;
    }

    @Override
    protected @NotNull SoundEvent getDeathSound() {
        return SoundEvents.PARROT_DEATH;
    }

    @Override
    protected CharacterSpeech getCharacterSpeech() {
        return CharacterSpeech.TOUCAN;
    }

    @Override
    public boolean isFood(@NotNull ItemStack stack) {
        return stack.is(Items.WHEAT_SEEDS)
                || stack.is(ModItems.CORN_KERNELS.get())
                || stack.is(ModItems.MANGO.get())
                || stack.is(ModItems.BANANA.get());
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob mate) {
        return EntityTypes.TOUCAN.get().create(level);
    }
}
