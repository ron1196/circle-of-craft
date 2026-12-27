package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.animal.ZebraEntity;
import io.github.ron1196.circleofcraft.entity.hostile.TermiteEntity;
import io.github.ron1196.circleofcraft.entity.hostile.TermiteQueenEntity;
import io.github.ron1196.circleofcraft.entity.npc.ZiraEntity;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModSoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.BeforeBatch;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class TermiteQueenGameTests {

    private static final String EMPTY = "empty";
    private static final BlockPos CENTER = new BlockPos(2, 2, 2);

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void attributesDimensionsAndCustomSoundsRegistered(GameTestHelper helper) {
        TermiteQueenEntity queen = helper.spawn(EntityTypes.TERMITE_QUEEN.get(), CENTER);

        helper.assertTrue(queen.getMaxHealth() == 150.0F, "Expected max health 150");
        helper.assertTrue(
                Math.abs(queen.getAttributeValue(Attributes.MOVEMENT_SPEED) - 0.25) < 1e-6,
                "Expected movement speed 0.25");
        helper.assertTrue(
                Math.abs(queen.getAttributeValue(Attributes.ATTACK_DAMAGE) - 3.0) < 1e-6, "Expected attack damage 3");
        helper.assertTrue(Math.abs(queen.getAttributeValue(Attributes.ARMOR) - 4.0) < 1e-6, "Expected armor 4");
        helper.assertTrue(
                Math.abs(queen.getAttributeValue(Attributes.FOLLOW_RANGE) - 32.0) < 1e-6, "Expected follow range 32");
        helper.assertTrue(
                Math.abs(queen.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE) - 0.5) < 1e-6,
                "Expected knockback resistance 0.5");
        helper.assertTrue(queen.getMobType() == MobType.ARTHROPOD, "Expected ARTHROPOD mob type");
        helper.assertFalse(queen.canChangeDimensions(), "Queen must not change dimensions");
        helper.assertTrue(Math.abs(queen.getBbWidth() - 2.5F) < 1e-4, "Expected hitbox width 2.5");
        helper.assertTrue(Math.abs(queen.getBbHeight() - 2.0F) < 1e-4, "Expected hitbox height 2.0");
        helper.assertTrue(ModSoundEvents.TERMITE_QUEEN_SUMMON_TAP.isPresent(), "summon_tap sound must be registered");
        helper.assertTrue(
                ModSoundEvents.TERMITE_QUEEN_SUMMON_RELEASE.isPresent(), "summon_release sound must be registered");
        helper.assertTrue(ModSoundEvents.TERMITE_QUEEN_ENRAGED.isPresent(), "enraged sound must be registered");
        helper.succeed();
    }

    @BeforeBatch(batch = "tq_damage")
    public static void isolateQueenDamage(ServerLevel level) {
        GameTestIsolation.discardLeftoverEntities(level);
    }

    @BeforeBatch(batch = "tq_summon")
    public static void isolateQueenSummon(ServerLevel level) {
        GameTestIsolation.discardLeftoverEntities(level);
    }

    @BeforeBatch(batch = "tq_enraged")
    public static void isolateQueenEnraged(ServerLevel level) {
        GameTestIsolation.discardLeftoverEntities(level);
    }

    @GameTest(template = EMPTY, batch = "tq_damage", timeoutTicks = 40)
    public void termiteDamageIgnoredAndSixHpSpawnsExplodingWorker(GameTestHelper helper) {
        placeFloor(helper);
        TermiteQueenEntity queen = helper.spawn(EntityTypes.TERMITE_QUEEN.get(), CENTER);
        queen.setNoAi(true);
        TermiteEntity worker = helper.spawn(EntityTypes.TERMITE.get(), CENTER.east());
        worker.setNoAi(true);

        float hpBefore = queen.getHealth();
        boolean hurtByTermite = queen.hurt(helper.getLevel().damageSources().mobAttack(worker), 10.0F);
        helper.assertFalse(hurtByTermite, "Queen must ignore termite damage");
        helper.assertTrue(queen.getHealth() == hpBefore, "Termite hit must not reduce queen health");

        int before = queen.getNearbyTermiteCount();
        // Generic bypass-armor equivalent (magic) deals exact damage without armor reduction.
        queen.hurt(helper.getLevel().damageSources().magic(), 12.0F);
        int after = queen.getNearbyTermiteCount();
        helper.assertTrue(after == before + 2, "Expected 2 exploding workers for 12 HP lost, got " + (after - before));
        helper.succeed();
    }

    @GameTest(template = EMPTY, batch = "tq_summon", timeoutTicks = 80)
    public void combatIdleSyncsAndSummonReleasesOnSecondTap(GameTestHelper helper) {
        placeFloor(helper);
        TermiteQueenEntity queen = helper.spawn(EntityTypes.TERMITE_QUEEN.get(), CENTER);
        queen.setNoAi(true);
        queen.setOnGround(true);
        ZebraEntity target = helper.spawn(EntityTypes.ZEBRA.get(), new BlockPos(4, 2, 4));
        target.setNoAi(true);
        target.setInvulnerable(true);

        helper.assertFalse(queen.isCombatIdle(), "Queen without target should not be in combat idle");

        // Wait 5 ticks so the queen lands cleanly on the floor, then assign a live target.
        helper.runAfterDelay(5, () -> {
            queen.setTarget(target);
            helper.runAfterDelay(2, () -> {
                helper.assertTrue(queen.isCombatIdle(), "Grounded queen with live target should sync combat idle");
                helper.assertTrue(
                        countWorkersTargeting(helper, queen, target) == 0,
                        "Worker must not spawn before summon second tap (+27)");
            });
            helper.runAfterDelay(35, () -> {
                helper.assertTrue(
                        countWorkersTargeting(helper, queen, target) >= 1,
                        "Expected regular worker release after summon second tap (+27)");
                queen.setTarget(null);
                helper.runAfterDelay(2, () -> {
                    helper.assertFalse(queen.isCombatIdle(), "Clearing target should exit combat idle");
                    helper.succeed();
                });
            });
        });
    }

    @GameTest(template = EMPTY, batch = "tq_enraged", timeoutTicks = 80)
    public void enragedTriggersOnceAtThresholdAndPersistsInNbt(GameTestHelper helper) {
        placeFloor(helper);
        TermiteQueenEntity queen = helper.spawn(EntityTypes.TERMITE_QUEEN.get(), CENTER);
        queen.setNoAi(true);
        queen.setOnGround(true);
        ZebraEntity target = helper.spawn(EntityTypes.ZEBRA.get(), new BlockPos(4, 2, 4));
        target.setNoAi(true);

        helper.runAfterDelay(2, () -> {
            queen.setTarget(target);
            helper.assertFalse(queen.hasShownEnraged(), "Enraged must not trigger above 30% HP");

            // Drop directly to 45 HP (30% of 150) using armor-ignoring magic damage.
            DamageSource magic = helper.getLevel().damageSources().magic();
            queen.hurt(magic, 105.0F);
            helper.assertTrue(queen.getHealth() <= 45.0F, "Queen should be at or below 30% HP");
            helper.assertTrue(queen.hasShownEnraged(), "Enraged should trigger immediately on eligible threshold hit");
            helper.assertTrue(
                    queen.getSpawnCooldown() > 27, "Spawn cooldown should reflect Enraged delay plus summon windup");

            CompoundTag saved = new CompoundTag();
            queen.addAdditionalSaveData(saved);
            TermiteQueenEntity reloaded = helper.spawn(EntityTypes.TERMITE_QUEEN.get(), CENTER.west());
            reloaded.readAdditionalSaveData(saved);
            helper.assertTrue(reloaded.hasShownEnraged(), "QueenEnragedShown flag must persist across NBT save/load");
            helper.succeed();
        });
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void deathDismountsAndDamagesZira(GameTestHelper helper) {
        placeFloor(helper);
        TermiteQueenEntity queen = helper.spawn(EntityTypes.TERMITE_QUEEN.get(), CENTER);
        queen.setNoAi(true);
        ZiraEntity zira = helper.spawn(EntityTypes.ZIRA.get(), CENTER);
        zira.setHostile(true);
        zira.setNoAi(true);
        zira.startRiding(queen, true);
        float ziraHpBefore = zira.getHealth();

        queen.hurt(helper.getLevel().damageSources().magic(), 500.0F);
        helper.assertTrue(queen.isDeadOrDying(), "Queen should be dead after lethal damage");
        helper.assertFalse(zira.isPassenger(), "Zira must dismount when queen dies");
        helper.assertTrue(zira.getHealth() < ziraHpBefore, "Zira must take dismount magic damage when queen dies");
        helper.succeed();
    }

    private static int countWorkersTargeting(GameTestHelper helper, TermiteQueenEntity queen, ZebraEntity target) {
        return helper.getLevel()
                .getEntitiesOfClass(
                        TermiteEntity.class, queen.getBoundingBox().inflate(12.0), t -> t.getTarget() == target)
                .size();
    }

    private static void placeFloor(GameTestHelper helper) {
        for (int x = 0; x < 5; x++) {
            for (int z = 0; z < 5; z++) {
                helper.setBlock(new BlockPos(x, 1, z), Blocks.STONE);
            }
        }
    }
}
