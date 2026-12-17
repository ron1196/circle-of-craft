package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.animal.FlamingoEntity;
import io.github.ron1196.circleofcraft.entity.animal.GemsbokEntity;
import io.github.ron1196.circleofcraft.entity.hostile.HyenaEntity;
import io.github.ron1196.circleofcraft.entity.hostile.SkeletalHyenaEntity;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import java.lang.reflect.Method;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class MobVisualsAndSoundsGameTests {

    private static final String EMPTY = "empty";
    private static final BlockPos CENTER = new BlockPos(2, 2, 2);

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void flamingoStandingPoseFlagRoundTrips(GameTestHelper helper) {
        FlamingoEntity flamingo = helper.spawn(EntityTypes.FLAMINGO.get(), CENTER);
        helper.assertFalse(flamingo.isStanding(), "Flamingo should not start in one-leg stand pose");
        flamingo.setStanding(true);
        helper.assertTrue(flamingo.isStanding(), "Flamingo should enter one-leg stand pose");
        flamingo.setStanding(false);
        helper.assertFalse(flamingo.isStanding(), "Flamingo should exit one-leg stand pose");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void gemsbokStartsWithIdleHerdAnimation(GameTestHelper helper) {
        GemsbokEntity gemsbok = helper.spawn(EntityTypes.GEMSBOK.get(), CENTER);
        helper.assertTrue(gemsbok.animations().idleWeight == 1.0F, "Gemsbok should start at full idle weight");
        helper.assertTrue(gemsbok.animations().walkWeight == 0.0F, "Gemsbok should start with zero walk weight");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void hyenaAndSkeletalHyenaUseExpectedVanillaSounds(GameTestHelper helper) {
        HyenaEntity hyena = helper.spawn(EntityTypes.HYENA.get(), CENTER);
        SkeletalHyenaEntity skeletal = helper.spawn(EntityTypes.SKELETAL_HYENA.get(), CENTER.east());
        DamageSource generic = helper.getLevel().damageSources().generic();

        helper.assertTrue(
                invokeSound(hyena, "getAmbientSound") == SoundEvents.WOLF_GROWL,
                "Hyena ambient sound should be WOLF_GROWL");
        helper.assertTrue(
                invokeSound(hyena, "getHurtSound", generic) == SoundEvents.WOLF_HURT,
                "Hyena hurt sound should be WOLF_HURT");
        helper.assertTrue(
                invokeSound(hyena, "getDeathSound") == SoundEvents.WOLF_DEATH,
                "Hyena death sound should be WOLF_DEATH");

        helper.assertTrue(
                invokeSound(skeletal, "getAmbientSound") == SoundEvents.WOLF_GROWL,
                "Skeletal hyena ambient sound should be WOLF_GROWL");
        helper.assertTrue(
                invokeSound(skeletal, "getHurtSound", generic) == SoundEvents.SKELETON_HURT,
                "Skeletal hyena hurt sound should be SKELETON_HURT");
        helper.assertTrue(
                invokeSound(skeletal, "getDeathSound") == SoundEvents.SKELETON_DEATH,
                "Skeletal hyena death sound should be SKELETON_DEATH");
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
