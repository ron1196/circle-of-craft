package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.animal.ElephantEntity;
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
public class ElephantGameTests {

    @GameTest(template = "empty", timeoutTicks = 60)
    public void adultElephantRetaliatesAfterBeingHit(GameTestHelper helper) {
        for (int x = 0; x < 5; x++) {
            for (int z = 0; z < 5; z++) {
                helper.setBlock(x, 1, z, Blocks.STONE);
            }
        }
        ElephantEntity elephant = helper.spawn(EntityTypes.ELEPHANT.get(), new BlockPos(2, 2, 2));
        ZebraEntity attacker = helper.spawn(EntityTypes.ZEBRA.get(), new BlockPos(4, 2, 2));
        attacker.setNoAi(true);

        helper.startSequence()
                .thenExecuteAfter(10, () -> {
                    helper.assertTrue(
                            elephant.getTarget() == null, "An elephant should be neutral before being attacked");
                    elephant.hurt(helper.getLevel().damageSources().mobAttack(attacker), 1.0F);
                })
                .thenWaitUntil(() -> helper.assertTrue(
                        elephant.getTarget() == attacker, "An adult elephant should target its attacker"))
                .thenSucceed();
    }

    @GameTest(template = "empty")
    public void onlyAdultsCanFight(GameTestHelper helper) {
        ElephantEntity elephant = helper.spawn(EntityTypes.ELEPHANT.get(), new BlockPos(2, 2, 2));
        ZebraEntity zebra = helper.spawn(EntityTypes.ZEBRA.get(), new BlockPos(4, 2, 2));
        elephant.setBaby(true);
        helper.assertTrue(!elephant.canAttack(zebra), "Calves should not fight");
        elephant.setBaby(false);
        helper.assertTrue(elephant.canAttack(zebra), "An adult should be able to fight");
        helper.succeed();
    }
}
