package io.github.ron1196.circleofcraft.entity.animal;

import io.github.ron1196.circleofcraft.quest.CharacterSpeech;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import javax.annotation.Nullable;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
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
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;

public class RhinoEntity extends ModAnimal {

    public static final float BABY_SCALE = 0.35F;
    public static final float SHADOW_RADIUS = 0.9F;

    public static final byte ANIM_NONE = 0;
    public static final byte ANIM_EARS = 1;
    public static final byte ANIM_EAT = 2;
    public static final byte ANIM_FLING = 3;
    public static final byte ANIM_SLASH = 4;

    private static final EntityDataAccessor<Byte> DATA_ANIM =
            SynchedEntityData.defineId(RhinoEntity.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Integer> DATA_ANIM_START =
            SynchedEntityData.defineId(RhinoEntity.class, EntityDataSerializers.INT);

    private byte lastSyncedAnim = ANIM_NONE;
    private int lastSyncedStart = Integer.MIN_VALUE;
    private int clientAnimStart = -1;

    public RhinoEntity(EntityType<? extends net.minecraft.world.entity.animal.Animal> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData(@NotNull SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_ANIM, ANIM_NONE);
        builder.define(DATA_ANIM_START, 0);
    }

    public byte getAnim() {
        return this.entityData.get(DATA_ANIM);
    }

    public int getAnimStart() {
        return this.entityData.get(DATA_ANIM_START);
    }

    /** Client playback time for the current clip. Negative when no clip is playing. */
    public float animTime(float partial) {
        if (this.getAnim() == ANIM_NONE || this.clientAnimStart < 0) {
            return -1.0F;
        }
        return this.tickCount - this.clientAnimStart + partial;
    }

    public static int animLength(byte anim) {
        return switch (anim) {
            case ANIM_EARS -> 19;
            case ANIM_EAT -> 35;
            case ANIM_FLING -> 15;
            case ANIM_SLASH -> 30;
            default -> 0;
        };
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        addTemptGoal(3, 1.0, Items.WHEAT, ModItems.CORN.get());
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2, false));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            byte anim = this.getAnim();
            int start = this.getAnimStart();
            if (anim != this.lastSyncedAnim || start != this.lastSyncedStart) {
                this.lastSyncedAnim = anim;
                this.lastSyncedStart = start;
                this.clientAnimStart = anim == ANIM_NONE ? -1 : this.tickCount;
            }
            return;
        }
        byte anim = this.getAnim();
        if (anim != ANIM_NONE && this.tickCount - this.getAnimStart() >= animLength(anim)) {
            this.entityData.set(DATA_ANIM, ANIM_NONE);
            anim = ANIM_NONE;
        }
        LivingEntity target = this.getTarget();
        boolean angry = target != null && target.isAlive();
        if (this.isAggressive() != angry) {
            this.setAggressive(angry);
        }
        if (anim == ANIM_NONE && !angry) {
            boolean grazing = this.getDeltaMovement().lengthSqr() < 0.03D
                    && this.random.nextInt(500) == 0
                    && this.level().getBlockState(this.blockPosition().below()).is(Blocks.GRASS_BLOCK);
            if (grazing) {
                this.startAnim(ANIM_EAT);
            } else if (this.random.nextInt(200) == 0) {
                this.startAnim(ANIM_EARS);
            }
        }
    }

    @Override
    public boolean doHurtTarget(@NotNull Entity target) {
        boolean hit = super.doHurtTarget(target);
        if (hit) {
            this.startAnim(this.random.nextBoolean() ? ANIM_SLASH : ANIM_FLING);
        }
        return hit;
    }

    /** Plays a celebratory horn-toss or ear-shake clip during Pride Rock ceremonies. */
    public void playCeremonyCheer() {
        this.startAnim(this.random.nextBoolean() ? ANIM_FLING : ANIM_EARS);
    }

    private void startAnim(byte anim) {
        this.entityData.set(DATA_ANIM, anim);
        this.entityData.set(DATA_ANIM_START, this.tickCount);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ModAnimal.createLKAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 30.0)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.ATTACK_DAMAGE, 5.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5)
                .add(Attributes.ATTACK_KNOCKBACK, 2.0);
    }

    @Override
    protected @NotNull SoundEvent getAmbientSound() {
        return ModSoundEvents.RHINO_AMBIENT.get();
    }

    @Override
    protected @NotNull SoundEvent getHurtSound(@NotNull DamageSource source) {
        return ModSoundEvents.RHINO_HURT.get();
    }

    @Override
    protected @NotNull SoundEvent getDeathSound() {
        return ModSoundEvents.RHINO_DEATH.get();
    }

    @Override
    protected CharacterSpeech getCharacterSpeech() {
        return CharacterSpeech.RHINO;
    }

    @Override
    public boolean isFood(@NotNull ItemStack stack) {
        return stack.is(Items.WHEAT) || stack.is(ModItems.CORN.get());
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob mate) {
        return EntityTypes.RHINO.get().create(level);
    }

    @Override
    protected ItemStack getQuestReward() {
        return new ItemStack(Items.IRON_INGOT, 3 + QUEST_RANDOM.nextInt(3));
    }
}
