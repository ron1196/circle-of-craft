package io.github.ron1196.circleofcraft.gametest;

import com.google.common.collect.Lists;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.SarabiMotion.Clip;
import io.github.ron1196.circleofcraft.entity.hostile.HyenaEntity;
import io.github.ron1196.circleofcraft.entity.npc.SarabiEntity;
import io.github.ron1196.circleofcraft.entity.npc.ScarEntity;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.BeforeBatch;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class SarabiGameTests {

    private static final String EMPTY = "empty";
    private static final String BATCH_PEACEFUL = "sarabi_peaceful";
    private static final String BATCH_DEFIANCE = "sarabi_defiance";
    private static final String BATCH_MELEE = "sarabi_melee";
    private static final BlockPos CENTER = new BlockPos(2, 2, 2);

    @BeforeBatch(batch = BATCH_PEACEFUL)
    public static void clearPeacefulBatch(ServerLevel level) {
        discardLeftoverEntities(level);
    }

    @BeforeBatch(batch = BATCH_DEFIANCE)
    public static void clearDefianceBatch(ServerLevel level) {
        discardLeftoverEntities(level);
    }

    @BeforeBatch(batch = BATCH_MELEE)
    public static void clearMeleeBatch(ServerLevel level) {
        discardLeftoverEntities(level);
    }

    @GameTest(template = EMPTY, batch = BATCH_PEACEFUL, timeoutTicks = 40)
    public void spawnsWithExpectedAttributesAndIdleClip(GameTestHelper helper) {
        SarabiEntity sarabi = helper.spawn(EntityTypes.SARABI.get(), CENTER);
        helper.assertTrue(
                Math.abs(sarabi.getAttributeValue(Attributes.MAX_HEALTH) - 85.0D) < 1e-6,
                "Sarabi max health should be 85");
        helper.assertTrue(
                Math.abs(sarabi.getAttributeValue(Attributes.ATTACK_DAMAGE) - 8.0D) < 1e-6,
                "Sarabi attack damage should be 8");
        helper.assertTrue(sarabi.sarabiClip() == Clip.IDLE, "Sarabi should spawn in IDLE clip");
        helper.assertTrue(
                "circleofcraft:textures/entity/sarabi.png".equals(sarabi.sarabiEyeTexture()),
                "Sarabi should start with open eyes");
        helper.succeed();
    }

    @GameTest(template = EMPTY, batch = BATCH_PEACEFUL, timeoutTicks = 100)
    public void seatedRestTransitionChain(GameTestHelper helper) {
        placeFloor(helper);
        SarabiEntity sarabi = helper.spawn(EntityTypes.SARABI.get(), CENTER);
        sarabi.playClip(Clip.STAND_TO_SIT);
        helper.assertTrue(sarabi.sarabiClip() == Clip.STAND_TO_SIT, "Should start STAND_TO_SIT");
        helper.assertTrue(sarabi.isMovementLocked(), "Movement should be locked while sitting down");

        helper.runAfterDelay(Clip.STAND_TO_SIT.ticks + 2, () -> {
            helper.assertTrue(sarabi.sarabiClip() == Clip.SIT, "Should transition to SIT after STAND_TO_SIT");
            helper.assertTrue(sarabi.isMovementLocked(), "Movement should stay locked while seated");
            sarabi.playClip(Clip.SIT_TO_STAND);
            helper.runAfterDelay(Clip.SIT_TO_STAND.ticks + 2, () -> {
                helper.assertTrue(sarabi.sarabiClip() == Clip.IDLE, "Should return to IDLE after SIT_TO_STAND");
                helper.assertFalse(sarabi.isMovementLocked(), "Movement should unlock after standing up");
                helper.succeed();
            });
        });
    }

    @GameTest(template = EMPTY, batch = BATCH_PEACEFUL, timeoutTicks = 180)
    public void sleepSequenceTransitionsAndEyeTexture(GameTestHelper helper) {
        placeFloor(helper);
        SarabiEntity sarabi = helper.spawn(EntityTypes.SARABI.get(), CENTER);
        sarabi.playClip(Clip.LIE_DOWN);

        helper.runAfterDelay(Clip.LIE_DOWN.ticks + 2, () -> {
            helper.assertTrue(sarabi.sarabiClip() == Clip.LIE, "Should enter LIE after LIE_DOWN");
            sarabi.playClip(Clip.DOZE);

            helper.runAfterDelay(Clip.DOZE.ticks + 2, () -> {
                helper.assertTrue(sarabi.sarabiClip() == Clip.SLEEP, "Should enter SLEEP after DOZE");
                helper.assertTrue(
                        "circleofcraft:textures/entity/sarabi_closed.png".equals(sarabi.sarabiEyeTexture()),
                        "Eyes should be closed during SLEEP");
                sarabi.playClip(Clip.WAKE);

                helper.runAfterDelay(Clip.WAKE.ticks + 2, () -> {
                    helper.assertTrue(sarabi.sarabiClip() == Clip.LIE, "WAKE should return to LIE");
                    helper.assertTrue(
                            "circleofcraft:textures/entity/sarabi.png".equals(sarabi.sarabiEyeTexture()),
                            "Eyes should be open after WAKE");
                    sarabi.playClip(Clip.RISE);

                    helper.runAfterDelay(Clip.RISE.ticks + 2, () -> {
                        helper.assertTrue(sarabi.sarabiClip() == Clip.IDLE, "RISE should return to IDLE");
                        helper.succeed();
                    });
                });
            });
        });
    }

    private static void discardLeftoverEntities(ServerLevel level) {
        for (Entity entity : Lists.newArrayList(level.getAllEntities())) {
            if (!(entity instanceof Player)) {
                entity.discard();
            }
        }
    }

    private static void placeFloor(GameTestHelper helper) {
        for (int x = 0; x < 5; x++) {
            for (int z = 0; z < 5; z++) {
                helper.setBlock(new BlockPos(x, 1, z), Blocks.STONE);
            }
        }
    }

    @GameTest(template = EMPTY, batch = BATCH_DEFIANCE, timeoutTicks = 60)
    public void defianceTriggeredAgainstScar(GameTestHelper helper) {
        placeFloor(helper);
        SarabiEntity sarabi = helper.spawn(EntityTypes.SARABI.get(), CENTER);
        ScarEntity scar = helper.spawn(EntityTypes.SCAR.get(), CENTER.east(2));
        sarabi.setOnGround(true);
        sarabi.setTarget(scar);

        helper.succeedWhen(() -> helper.assertTrue(
                sarabi.sarabiClip() == Clip.DEFIANCE,
                "Sarabi should display DEFIANCE when confronting Scar, got " + sarabi.sarabiClip()));
    }

    @GameTest(template = EMPTY, batch = BATCH_MELEE, timeoutTicks = 140)
    public void meleeContactDealsDamageToHostileTarget(GameTestHelper helper) {
        placeFloor(helper);
        SarabiEntity sarabi = helper.spawn(EntityTypes.SARABI.get(), CENTER);
        HyenaEntity hyena = helper.spawn(EntityTypes.HYENA.get(), CENTER.east());
        float initialHealth = hyena.getHealth();
        sarabi.setTarget(hyena);

        helper.succeedWhen(() -> helper.assertTrue(
                hyena.getHealth() < initialHealth || !hyena.isAlive(),
                "Sarabi should strike adjacent hostile hyena on contact tick"));
    }

    @GameTest(template = EMPTY, batch = BATCH_PEACEFUL, timeoutTicks = 60)
    public void deathHoldsPoseForClipDuration(GameTestHelper helper) {
        SarabiEntity sarabi = helper.spawn(EntityTypes.SARABI.get(), CENTER);
        sarabi.hurt(helper.getLevel().damageSources().genericKill(), 1000.0F);
        helper.assertTrue(sarabi.isDeadOrDying(), "Sarabi should be dead");
        helper.assertTrue(sarabi.sarabiClip() == Clip.DEATH, "Sarabi should play DEATH clip");

        helper.runAfterDelay(20, () -> {
            helper.assertFalse(sarabi.isRemoved(), "Sarabi should hold death pose through tick 20");
            helper.runAfterDelay(20, () -> {
                helper.assertTrue(sarabi.isRemoved(), "Sarabi should be removed after 34-tick death clip");
                helper.succeed();
            });
        });
    }

    @GameTest(template = EMPTY, batch = BATCH_PEACEFUL, timeoutTicks = 40)
    public void postureRoundTripsThroughNbt(GameTestHelper helper) {
        SarabiEntity sarabi = helper.spawn(EntityTypes.SARABI.get(), CENTER);
        CompoundTag saved = new CompoundTag();
        saved.putString("Posture", "SLEEPING");
        sarabi.readAdditionalSaveData(saved);
        helper.assertTrue(sarabi.sarabiClip() == Clip.SLEEP, "Loading SLEEPING posture should select SLEEP clip");

        CompoundTag out = new CompoundTag();
        sarabi.addAdditionalSaveData(out);
        helper.assertTrue("SLEEPING".equals(out.getString("Posture")), "Saved NBT should preserve SLEEPING posture");
        helper.succeed();
    }
}
