package io.github.ron1196.circleofcraft.entity.animal;

import io.github.ron1196.circleofcraft.entity.ai.AmbientAvoidGoal;
import io.github.ron1196.circleofcraft.entity.ai.AmbientPanicGoal;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;

public class DikDikEntity extends ModAnimal {

    public static final float BABY_SCALE = 0.55F; // already small animals, fawns are large relative
    public static final float SHADOW_RADIUS = 0.3F;

    public static final byte ANIM_NONE = 0;
    public static final byte ANIM_TAIL = 1;
    public static final byte ANIM_EARS = 2;
    public static final byte ANIM_EAT = 3;

    private static final EntityDataAccessor<Integer> DATA_VARIANT =
            SynchedEntityData.defineId(DikDikEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_MALE =
            SynchedEntityData.defineId(DikDikEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Byte> DATA_ANIM =
            SynchedEntityData.defineId(DikDikEntity.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Integer> DATA_ANIM_START =
            SynchedEntityData.defineId(DikDikEntity.class, EntityDataSerializers.INT);

    public DikDikEntity(EntityType<? extends net.minecraft.world.entity.animal.Animal> type, Level level) {
        super(type, level);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_VARIANT, 0);
        this.entityData.define(DATA_MALE, false);
        this.entityData.define(DATA_ANIM, ANIM_NONE);
        this.entityData.define(DATA_ANIM_START, 0);
    }

    public boolean isMale() {
        return this.entityData.get(DATA_MALE);
    }

    public void setMale(boolean male) {
        this.entityData.set(DATA_MALE, male);
    }

    public byte getAnim() {
        return this.entityData.get(DATA_ANIM);
    }

    public int getAnimStart() {
        return this.entityData.get(DATA_ANIM_START);
    }

    public int getVariant() {
        return this.entityData.get(DATA_VARIANT);
    }

    public void setVariant(int variant) {
        this.entityData.set(DATA_VARIANT, variant);
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(
            @NotNull ServerLevelAccessor level,
            @NotNull DifficultyInstance difficulty,
            @NotNull MobSpawnType spawnType,
            @Nullable SpawnGroupData groupData,
            @Nullable CompoundTag tag) {
        setVariant(this.random.nextInt(3));
        setMale(this.random.nextBoolean());
        return super.finalizeSpawn(level, difficulty, spawnType, groupData, tag);
    }

    @Override
    public boolean isFood(@NotNull ItemStack stack) {
        return stack.is(Items.WHEAT) || stack.is(ModItems.CORN.get());
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new AmbientPanicGoal(this));
        this.goalSelector.addGoal(2, new AmbientAvoidGoal(this));
        addTemptGoal(3, 1.0, Items.WHEAT, ModItems.CORN.get());
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ModAnimal.createLKAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 8.0)
                .add(Attributes.MOVEMENT_SPEED, 0.28);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob mate) {
        DikDikEntity fawn = EntityTypes.DIKDIK.get().create(level);
        if (fawn != null) {
            // Breeding skips finalizeSpawn, where the variant is normally rolled.
            DikDikEntity parent = this.random.nextBoolean() && mate instanceof DikDikEntity other ? other : this;
            fawn.setVariant(parent.getVariant());
            fawn.setMale(this.random.nextBoolean());
        }
        return fawn;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            return;
        }
        byte anim = getAnim();
        if (anim != ANIM_NONE && this.tickCount - getAnimStart() >= animLength(anim)) {
            this.entityData.set(DATA_ANIM, ANIM_NONE);
            anim = ANIM_NONE;
        }
        boolean settled = getDeltaMovement().horizontalDistanceSqr() < 1.0E-4D && getLastHurtByMob() == null;
        if (anim == ANIM_NONE && settled && this.random.nextInt(70) == 0) {
            byte next;
            if (this.level().getBlockState(this.blockPosition().below()).is(Blocks.GRASS_BLOCK)
                    && this.random.nextInt(3) == 0) {
                next = ANIM_EAT;
            } else {
                next = this.random.nextBoolean() ? ANIM_EARS : ANIM_TAIL;
            }
            this.entityData.set(DATA_ANIM, next);
            this.entityData.set(DATA_ANIM_START, this.tickCount);
        }
    }

    private static int animLength(byte anim) {
        return switch (anim) {
            case ANIM_TAIL -> 14;
            case ANIM_EARS -> 19;
            case ANIM_EAT -> 30;
            default -> 0;
        };
    }

    /** Plays a celebratory ear/tail wiggle during Pride Rock ceremonies. */
    public void playCeremonyCheer() {
        this.entityData.set(DATA_ANIM, this.random.nextBoolean() ? ANIM_EARS : ANIM_TAIL);
        this.entityData.set(DATA_ANIM_START, this.tickCount);
    }

    @Override
    public void addAdditionalSaveData(@NotNull CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Variant", getVariant());
        tag.putBoolean("Male", isMale());
    }

    @Override
    public void readAdditionalSaveData(@NotNull CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setVariant(tag.getInt("Variant"));
        setMale(tag.contains("Male") ? tag.getBoolean("Male") : this.random.nextBoolean());
    }
}
