package io.github.ron1196.circleofcraft.entity.animal;

<<<<<<< HEAD
import io.github.ron1196.circleofcraft.entity.HerdAnimations;
import io.github.ron1196.circleofcraft.entity.ai.AmbientAvoidGoal;
import io.github.ron1196.circleofcraft.entity.ai.AmbientPanicGoal;
=======
import io.github.ron1196.circleofcraft.entity.ai.AmbientAvoidGoal;
import io.github.ron1196.circleofcraft.entity.ai.AmbientPanicGoal;
import io.github.ron1196.circleofcraft.quest.CharacterSpeech;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import javax.annotation.Nullable;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
<<<<<<< HEAD
=======
import net.minecraft.world.entity.animal.Animal;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class WildebeestEntity extends ModAnimal {

    public static final float BABY_SCALE = 0.5F;
    public static final float SHADOW_RADIUS = 0.7F;

<<<<<<< HEAD
    private final HerdAnimations animations = new HerdAnimations();

    public WildebeestEntity(EntityType<? extends net.minecraft.world.entity.animal.Animal> type, Level level) {
        super(type, level);
    }

    public HerdAnimations animations() {
        return this.animations;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.animations.clientTickBlended(this);
        }
    }

=======
    public WildebeestEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }

>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new AmbientPanicGoal(this));
<<<<<<< HEAD
        this.goalSelector.addGoal(2, new AmbientAvoidGoal(this));
=======
        this.goalSelector.addGoal(1, new AmbientAvoidGoal(this));
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        addTemptGoal(3, 1.0, Items.WHEAT, ModItems.CORN.get());
    }

    public static AttributeSupplier.Builder createAttributes() {
        return ModAnimal.createLKAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 12.0)
                .add(Attributes.MOVEMENT_SPEED, 0.22);
    }

    @Override
<<<<<<< HEAD
=======
    protected CharacterSpeech getCharacterSpeech() {
        return CharacterSpeech.WILDEBEEST;
    }

    @Override
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    public boolean isFood(@NotNull ItemStack stack) {
        return stack.is(Items.WHEAT) || stack.is(ModItems.CORN.get());
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(@NotNull ServerLevel level, @NotNull AgeableMob mate) {
        return EntityTypes.WILDEBEEST.get().create(level);
    }
}
