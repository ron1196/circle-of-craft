package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.hostile.VultureEntity;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.BeforeBatch;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class VultureGameTests {

    @BeforeBatch(batch = "vulture_ground_food")
    public static void isolateGroundFood(ServerLevel level) {
        GameTestIsolation.discardLeftoverEntities(level);
    }

    @BeforeBatch(batch = "vulture_ledge_food")
    public static void isolateLedgeFood(ServerLevel level) {
        GameTestIsolation.discardLeftoverEntities(level);
    }

    @BeforeBatch(batch = "vulture_perch")
    public static void isolatePerch(ServerLevel level) {
        GameTestIsolation.discardLeftoverEntities(level);
    }

    @GameTest(batch = "vulture_ground_food", template = "empty", timeoutTicks = 260)
    public void vultureWalksToMeatAndEatsOnePiece(GameTestHelper helper) {
        buildFloor(helper);
        VultureEntity vulture = helper.spawn(EntityTypes.VULTURE.get(), new BlockPos(0, 2, 2));
        vulture.setHealth(10.0F);
        ItemEntity meat = helper.spawnItem(Items.BEEF, new BlockPos(4, 2, 2));
        meat.setItem(new ItemStack(Items.BEEF, 3));

        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(
                        vulture.getMainHandItem().is(Items.BEEF), "The vulture should walk to the dropped beef"))
                .thenExecute(() -> {
                    helper.assertTrue(vulture.getMainHandItem().getCount() == 1, "The vulture should take one piece");
                    helper.assertTrue(
                            meat.isAlive() && meat.getItem().getCount() == 2, "Two pieces should stay on the ground");
                    meat.discard();
                })
                .thenWaitUntil(
                        () -> helper.assertTrue(vulture.getHealth() == 12.0F, "Eating should restore two health"))
                .thenExecute(
                        () -> helper.assertTrue(vulture.getMainHandItem().isEmpty(), "Eating should use up the piece"))
                .thenSucceed();
    }

    @GameTest(batch = "vultures", template = "empty")
    public void oldVulturesGainScavengingWithoutResettingNewSaves(GameTestHelper helper) {
        VultureEntity vulture = helper.spawn(EntityTypes.VULTURE.get(), new BlockPos(2, 2, 2));
        CompoundTag oldData = new CompoundTag();
        oldData.putBoolean("CanPickUpLoot", false);

        vulture.readAdditionalSaveData(oldData);
        helper.assertTrue(vulture.canPickUpLoot(), "Old vultures should gain scavenging");

        vulture.setCanPickUpLoot(false);
        CompoundTag newData = new CompoundTag();
        vulture.addAdditionalSaveData(newData);
        vulture.setCanPickUpLoot(true);
        vulture.readAdditionalSaveData(newData);
        helper.assertTrue(!vulture.canPickUpLoot(), "A current save should keep its pickup setting");
        helper.succeed();
    }

    @GameTest(batch = "vulture_ledge_food", template = "empty", timeoutTicks = 360)
    public void vultureFliesToRaisedFoodAndLandsBeforeEating(GameTestHelper helper) {
        buildFloor(helper);
        helper.setBlock(4, 2, 2, Blocks.STONE);
        helper.setBlock(4, 3, 2, Blocks.STONE);
        VultureEntity vulture = helper.spawn(EntityTypes.VULTURE.get(), new BlockPos(0, 2, 2));
        vulture.setHealth(10.0F);
        Vec3 drop = helper.absoluteVec(new Vec3(4.5, 4.1, 2.5));
        ItemEntity meat =
                new ItemEntity(helper.getLevel(), drop.x, drop.y, drop.z, new ItemStack(Items.CHICKEN, 2), 0, 0, 0);
        meat.setNoPickUpDelay();
        helper.getLevel().addFreshEntity(meat);

        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(vulture.isFlying(), "The ledge should require takeoff"))
                .thenWaitUntil(() -> helper.assertTrue(
                        vulture.getMainHandItem().is(Items.CHICKEN), "The vulture should reach the original food"))
                .thenExecute(() -> {
                    helper.assertTrue(
                            meat.isAlive() && meat.getItem().getCount() == 1, "One piece should stay on the ledge");
                    meat.discard();
                })
                .thenWaitUntil(() -> helper.assertTrue(
                        !vulture.isFlying() && vulture.onGround(), "The vulture should land with its food"))
                .thenWaitUntil(
                        () -> helper.assertTrue(vulture.getHealth() == 12.0F, "The vulture should eat after landing"))
                .thenSucceed();
    }

    @GameTest(batch = "vulture_perch", template = "empty", timeoutTicks = 320)
    public void vulturePerchesAndLandsWhenThePerchIsRemoved(GameTestHelper helper) {
        buildFloor(helper);
        BlockPos support = new BlockPos(4, 3, 2);
        helper.setBlock(support.below(), Blocks.STONE);
        helper.setBlock(support, Blocks.OAK_LOG);
        VultureEntity vulture = helper.spawn(EntityTypes.VULTURE.get(), new BlockPos(0, 2, 2));

        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(
                        vulture.isPerched() && vulture.blockPosition().equals(helper.absolutePos(support.above())),
                        "The vulture should settle on the log"))
                .thenExecute(() -> helper.setBlock(support, Blocks.AIR))
                .thenWaitUntil(() -> helper.assertTrue(
                        !vulture.isPerched() && !vulture.isFlying() && vulture.onGround(),
                        "Removing the perch should let the vulture return to the ground"))
                .thenSucceed();
    }

    @GameTest(batch = "vulture_retaliation", template = "empty", timeoutTicks = 90)
    public void vultureTakesFlightAndRetaliatesWhenHit(GameTestHelper helper) {
        buildFloor(helper);
        VultureEntity vulture = helper.spawn(EntityTypes.VULTURE.get(), new BlockPos(1, 2, 2));
        Zombie attacker = helper.spawn(net.minecraft.world.entity.EntityType.ZOMBIE, new BlockPos(3, 2, 2));
        attacker.setNoAi(true);
        helper.startSequence()
                .thenWaitUntil(
                        () -> helper.assertTrue(vulture.tickCount >= 2, "Wait for the vulture to enter the world"))
                .thenExecute(() -> helper.assertTrue(
                        vulture.hurt(helper.getLevel().damageSources().mobAttack(attacker), 1.0F),
                        "The zombie should damage the vulture"))
                .thenWaitUntil(() -> helper.assertTrue(vulture.isFlying(), "The vulture should take off after the hit"))
                .thenWaitUntil(() ->
                        helper.assertTrue(vulture.getTarget() == attacker, "The vulture should target the attacker"))
                .thenExecute(() -> {
                    vulture.discard();
                    attacker.discard();
                })
                .thenSucceed();
    }

    @GameTest(batch = "vultures", template = "empty", timeoutTicks = 120)
    public void vultureCanFlyOutOfWater(GameTestHelper helper) {
        buildFloor(helper);
        for (int x = 1; x <= 3; x++) {
            for (int z = 1; z <= 3; z++) {
                helper.setBlock(x, 2, z, Blocks.STONE);
            }
        }
        helper.setBlock(2, 2, 2, Blocks.WATER);
        VultureEntity vulture = helper.spawn(EntityTypes.VULTURE.get(), new BlockPos(2, 2, 2));
        helper.startSequence()
                .thenWaitUntil(() -> helper.assertTrue(
                        vulture.isFlying()
                                && !vulture.isInWater()
                                && vulture.getY()
                                        > helper.absolutePos(new BlockPos(2, 3, 2))
                                                .getY(),
                        "The vulture should fly clear of the water. Relative position: "
                                + helper.relativePos(vulture.blockPosition()) + ", flying=" + vulture.isFlying()
                                + ", inWater=" + vulture.isInWater()))
                .thenSucceed();
    }

    @GameTest(batch = "vultures", template = "empty")
    public void vultureResistsCactusFallsAndHunger(GameTestHelper helper) {
        VultureEntity vulture = helper.spawn(EntityTypes.VULTURE.get(), new BlockPos(2, 2, 2));
        helper.assertTrue(
                !vulture.hurt(helper.getLevel().damageSources().cactus(), 2.0F), "Cactus should do no damage");
        helper.assertTrue(
                !vulture.causeFallDamage(
                        20.0F, 1.0F, helper.getLevel().damageSources().fall()),
                "Falling should do no damage");
        helper.assertTrue(
                !vulture.addEffect(new MobEffectInstance(MobEffects.HUNGER, 40)),
                "Hunger should not apply to vultures");
        helper.succeed();
    }

    private static void buildFloor(GameTestHelper helper) {
        for (int x = 0; x < 5; x++) {
            for (int z = 0; z < 5; z++) {
                helper.setBlock(x, 1, z, Blocks.STONE);
            }
        }
    }
}
