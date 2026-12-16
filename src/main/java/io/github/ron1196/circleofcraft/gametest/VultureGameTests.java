package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.hostile.VultureEntity;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class VultureGameTests {

    @GameTest(template = "empty", timeoutTicks = 260)
    public void vultureWalksToMeatAndEatsOnePiece(GameTestHelper helper) {
        for (int x = 0; x < 5; x++) {
            for (int z = 0; z < 5; z++) {
                helper.setBlock(x, 1, z, Blocks.STONE);
            }
        }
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

    @GameTest(template = "empty")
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
}
