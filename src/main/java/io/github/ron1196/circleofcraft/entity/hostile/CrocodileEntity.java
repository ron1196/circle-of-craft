package io.github.ron1196.circleofcraft.entity.hostile;

import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class CrocodileEntity extends Monster {

    /** Length of the bite lunge, in ticks. Damage is unchanged and lands when the hit connects. */
    public static final int LUNGE_LENGTH = 23;

    private static final EntityDataAccessor<Integer> DATA_LUNGE_START =
            SynchedEntityData.defineId(CrocodileEntity.class, EntityDataSerializers.INT);

    public float swimProgress;
    public float prevSwimProgress;

    private int lastSyncedLunge = -1;
    private int clientLungeStart = -1;

    public CrocodileEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.setMaxUpStep(1.0F);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_LUNGE_START, -1);
    }

    public int getLungeStart() {
        return this.entityData.get(DATA_LUNGE_START);
    }

    /** Client playback time for the lunge. Negative when the crocodile is not biting. */
    public float lungeTime(float partial) {
        if (this.clientLungeStart < 0) {
            return -1.0F;
        }
        return this.tickCount - this.clientLungeStart + partial;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0, false));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        this.prevSwimProgress = this.swimProgress;
        if (this.isInWater()) {
            if (this.swimProgress < 10.0F) {
                this.swimProgress++;
            }
        } else if (this.swimProgress > 0.0F) {
            this.swimProgress--;
        }
        if (this.level().isClientSide) {
            int synced = this.getLungeStart();
            if (synced != this.lastSyncedLunge) {
                this.lastSyncedLunge = synced;
                this.clientLungeStart = synced < 0 ? -1 : this.tickCount;
            }
        } else if (this.getLungeStart() >= 0 && this.tickCount - this.getLungeStart() >= LUNGE_LENGTH) {
            this.entityData.set(DATA_LUNGE_START, -1);
        }
    }

    @Override
    public boolean doHurtTarget(@NotNull Entity target) {
        this.playSound(ModSoundEvents.CROCODILE_BITE.get(), this.getSoundVolume(), this.getVoicePitch());
        if (this.isInWater()) {
            // Deal double damage when in water
            float baseDamage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
            if (target.hurt(this.damageSources().mobAttack(this), baseDamage * 2.0F)) {
                this.entityData.set(DATA_LUNGE_START, this.tickCount);
            }
            return true;
        }
        if (super.doHurtTarget(target)) {
            this.entityData.set(DATA_LUNGE_START, this.tickCount);
            return true;
        }
        return false;
    }

    @Override
    protected @NotNull SoundEvent getAmbientSound() {
        return ModSoundEvents.CROCODILE_AMBIENT.get();
    }

    @Override
    protected @NotNull SoundEvent getHurtSound(@NotNull DamageSource source) {
        return ModSoundEvents.CROCODILE_HURT.get();
    }

    @Override
    protected @NotNull SoundEvent getDeathSound() {
        return ModSoundEvents.CROCODILE_HURT.get();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 18.0)
                .add(Attributes.ATTACK_DAMAGE, 2.0)
                .add(Attributes.MOVEMENT_SPEED, 0.3);
    }
}
