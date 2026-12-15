package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.animal.HippoEntity;
import io.github.ron1196.circleofcraft.entity.animal.ZebraEntity;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class HippoGameTests {

    @GameTest(template = "empty", timeoutTicks = 60)
    public void adultHippoRetaliatesAfterBeingHit(GameTestHelper helper) {
        for (int x = 0; x < 5; x++) {
            for (int z = 0; z < 5; z++) {
                helper.setBlock(x, 1, z, Blocks.STONE);
            }
        }
        HippoEntity hippo = helper.spawn(EntityTypes.HIPPO.get(), new BlockPos(2, 2, 2));
        ZebraEntity attacker = helper.spawn(EntityTypes.ZEBRA.get(), new BlockPos(4, 2, 2));
        attacker.setNoAi(true);

        var sequence = helper.startSequence();
        sequence.thenExecuteAfter(10, () -> {
            helper.assertTrue(hippo.getTarget() == null, "A hippo should be neutral before being attacked");
            hippo.hurt(helper.getLevel().damageSources().mobAttack(attacker), 1.0F);
        });
        sequence.thenWaitUntil(
                () -> helper.assertTrue(hippo.getTarget() == attacker, "An adult hippo should target its attacker"));
        sequence.thenSucceed();
    }

    @GameTest(template = "empty", timeoutTicks = 40)
    public void hippoCanBreatheInWater(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 2, 2);
        for (int x = 0; x < 5; x++) {
            for (int z = 0; z < 5; z++) {
                helper.setBlock(x, 1, z, Blocks.STONE);
                helper.setBlock(x, 2, z, Blocks.WATER);
                helper.setBlock(x, 3, z, Blocks.WATER);
            }
        }
        HippoEntity hippo = helper.spawn(EntityTypes.HIPPO.get(), pos);
        hippo.setNoAi(true);
        hippo.setAirSupply(1);

        helper.runAfterDelay(15, () -> {
            helper.assertTrue(hippo.isUnderWater(), "The hippo should still be submerged");
            helper.assertTrue(hippo.getAirSupply() >= 1, "A submerged hippo should not lose air");
            helper.succeed();
        });
    }
}
