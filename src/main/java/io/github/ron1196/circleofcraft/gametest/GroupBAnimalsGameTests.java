package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.animal.BugEntity;
import io.github.ron1196.circleofcraft.entity.animal.DikDikEntity;
import io.github.ron1196.circleofcraft.entity.animal.MeerkatEntity;
import io.github.ron1196.circleofcraft.entity.animal.RhinoEntity;
import io.github.ron1196.circleofcraft.entity.animal.ToucanEntity;
import io.github.ron1196.circleofcraft.entity.animal.ZazuEntity;
import io.github.ron1196.circleofcraft.entity.hostile.CrocodileEntity;
import io.github.ron1196.circleofcraft.entity.hostile.TermiteEntity;
import io.github.ron1196.circleofcraft.entity.hostile.TermiteQueenEntity;
import io.github.ron1196.circleofcraft.entity.npc.TimonEntity;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import java.lang.reflect.Method;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class GroupBAnimalsGameTests {

    private static final String EMPTY = "empty";
    private static final BlockPos CENTER = new BlockPos(2, 2, 2);

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void meerkatSpawnsBreedsAndPreservesTimon(GameTestHelper helper) {
        MeerkatEntity meerkat = helper.spawn(EntityTypes.MEERKAT.get(), CENTER);
        MeerkatEntity mate = helper.spawn(EntityTypes.MEERKAT.get(), CENTER.east());
        TimonEntity timon = helper.spawn(EntityTypes.TIMON.get(), CENTER.west());

        helper.assertTrue(meerkat.isFood(new ItemStack(ModItems.BUG.get())), "Meerkat should accept bugs as food");
        helper.assertFalse(meerkat.isFood(new ItemStack(Items.WHEAT)), "Meerkat should not accept wheat");
        AgeableMob baby = meerkat.getBreedOffspring(helper.getLevel(), mate);
        helper.assertTrue(baby instanceof MeerkatEntity, "Meerkat breeding should produce a Meerkat");
        helper.assertTrue(timon.isAlive(), "Existing Timon NPC should remain intact");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void toucanSpawnsFluttersBreedsAndPreservesZazu(GameTestHelper helper) {
        ToucanEntity toucan = helper.spawn(EntityTypes.TOUCAN.get(), CENTER.above(3));
        ToucanEntity mate = helper.spawn(EntityTypes.TOUCAN.get(), CENTER.east());
        ZazuEntity zazu = helper.spawn(EntityTypes.ZAZU.get(), CENTER.west());

        helper.assertTrue(toucan.isFood(new ItemStack(ModItems.MANGO.get())), "Toucan should accept mangoes");
        helper.assertTrue(toucan.isFood(new ItemStack(ModItems.BANANA.get())), "Toucan should accept bananas");
        helper.assertTrue(toucan.isFood(new ItemStack(Items.WHEAT_SEEDS)), "Toucan should accept wheat seeds");
        helper.assertFalse(
                toucan.causeFallDamage(
                        10.0F, 1.0F, helper.getLevel().damageSources().fall()),
                "Toucan should not take fall damage");
        AgeableMob baby = toucan.getBreedOffspring(helper.getLevel(), mate);
        helper.assertTrue(baby instanceof ToucanEntity, "Toucan breeding should produce a Toucan");
        helper.assertTrue(zazu.isAlive(), "Existing Zazu entity should remain intact");
        helper.succeedWhen(() -> helper.assertTrue(toucan.flyProgress > 0.0F, "Airborne toucan should raise wings"));
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void dikDikPersistsMaleFlagAndBreeds(GameTestHelper helper) {
        DikDikEntity dikdik = helper.spawn(EntityTypes.DIKDIK.get(), CENTER);
        dikdik.setVariant(2);
        dikdik.setMale(true);

        CompoundTag saved = new CompoundTag();
        dikdik.addAdditionalSaveData(saved);
        DikDikEntity loaded = helper.spawn(EntityTypes.DIKDIK.get(), CENTER.east());
        loaded.readAdditionalSaveData(saved);

        helper.assertTrue(loaded.getVariant() == 2, "Dik-dik variant should persist in NBT");
        helper.assertTrue(loaded.isMale(), "Dik-dik male flag should persist in NBT");
        helper.assertTrue(dikdik.getAnim() == DikDikEntity.ANIM_NONE, "Dik-dik should start with no active idle clip");
        AgeableMob fawn = dikdik.getBreedOffspring(helper.getLevel(), loaded);
        helper.assertTrue(fawn instanceof DikDikEntity, "Dik-dik breeding should produce a Dik-dik");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void crocodileTriggersLungeAndKeepsOriginalSounds(GameTestHelper helper) {
        CrocodileEntity croc = helper.spawn(EntityTypes.CROCODILE.get(), CENTER);
        DikDikEntity dummy = helper.spawn(EntityTypes.DIKDIK.get(), CENTER.east());
        dummy.setNoAi(true);
        DamageSource generic = helper.getLevel().damageSources().generic();

        helper.assertTrue(
                invokeSound(croc, "getAmbientSound") == ModSoundEvents.CROCODILE_AMBIENT.get(),
                "Crocodile should keep original ambient sound");
        helper.assertTrue(
                invokeSound(croc, "getHurtSound", generic) == ModSoundEvents.CROCODILE_SNAP.get(),
                "Crocodile should keep original snap hurt sound");
        helper.assertTrue(
                invokeSound(croc, "getDeathSound") == ModSoundEvents.CROCODILE_DEATH.get(),
                "Crocodile should keep original death sound");
        helper.assertTrue(croc.doHurtTarget(dummy), "Crocodile melee hit should succeed");
        helper.assertTrue(croc.getLungeStart() >= 0, "Crocodile hit should record lunge start tick");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void rhinoTriggersAttackClipAndKeepsOriginalSounds(GameTestHelper helper) {
        RhinoEntity rhino = helper.spawn(EntityTypes.RHINO.get(), CENTER);
        DikDikEntity dummy = helper.spawn(EntityTypes.DIKDIK.get(), CENTER.east());
        dummy.setNoAi(true);
        DamageSource generic = helper.getLevel().damageSources().generic();

        helper.assertTrue(
                invokeSound(rhino, "getAmbientSound") == ModSoundEvents.RHINO_AMBIENT.get(),
                "Rhino should keep original ambient sound");
        helper.assertTrue(
                invokeSound(rhino, "getHurtSound", generic) == ModSoundEvents.RHINO_HURT.get(),
                "Rhino should keep original hurt sound");
        helper.assertTrue(
                invokeSound(rhino, "getDeathSound") == ModSoundEvents.RHINO_DEATH.get(),
                "Rhino should keep original death sound");
        helper.assertTrue(rhino.doHurtTarget(dummy), "Rhino melee hit should succeed");
        byte anim = rhino.getAnim();
        helper.assertTrue(
                anim == RhinoEntity.ANIM_SLASH || anim == RhinoEntity.ANIM_FLING,
                "Rhino hit should trigger slash or fling animation");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void insectsAndTermiteQueenSpawnCleanly(GameTestHelper helper) {
        helper.setBlock(CENTER.below(), Blocks.STONE);
        BugEntity bug = helper.spawn(EntityTypes.BUG.get(), CENTER);
        TermiteEntity termite = helper.spawn(EntityTypes.TERMITE.get(), CENTER.east());
        TermiteQueenEntity queen = helper.spawn(EntityTypes.TERMITE_QUEEN.get(), CENTER.west());

        helper.assertTrue(bug.isAlive(), "Bug should spawn cleanly");
        helper.assertTrue(termite.isAlive(), "Termite should spawn cleanly");
        helper.assertTrue(queen.isAlive(), "Termite Queen boss should remain intact");
        helper.succeed();
    }

    private static SoundEvent invokeSound(Object entity, String name, DamageSource... source) {
        try {
            Method method = source.length == 0
                    ? entity.getClass().getDeclaredMethod(name)
                    : entity.getClass().getDeclaredMethod(name, DamageSource.class);
            method.setAccessible(true);
            return (SoundEvent) (source.length == 0 ? method.invoke(entity) : method.invoke(entity, source[0]));
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Failed to read " + name + " on " + entity.getClass().getSimpleName(), e);
        }
    }
}
