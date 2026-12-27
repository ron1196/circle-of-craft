package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.animal.LionEntity;
import io.github.ron1196.circleofcraft.entity.animal.WildebeestEntity;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.BeforeBatch;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class WildebeestGameTests {

    @BeforeBatch(batch = "lion_hunting")
    public static void isolateLionHunting(ServerLevel level) {
        GameTestIsolation.discardLeftoverEntities(level);
    }

    @GameTest(batch = "lion_hunting", template = "empty", timeoutTicks = 40)
    public void wildLionTargetsWildebeest(GameTestHelper helper) {
        for (int x = 0; x < 5; x++) {
            helper.setBlock(x, 1, 2, Blocks.STONE);
        }
        LionEntity lion = helper.spawn(EntityTypes.LION.get(), new BlockPos(1, 2, 2));
        WildebeestEntity wildebeest = helper.spawn(EntityTypes.WILDEBEEST.get(), new BlockPos(3, 2, 2));
        wildebeest.setNoAi(true);

        helper.succeedWhen(
                () -> helper.assertTrue(lion.getTarget() == wildebeest, "Wild lion should select the wildebeest"));
    }

    @GameTest(template = "empty", timeoutTicks = 20)
    public void adultWildebeestDropsBeef(GameTestHelper helper) {
        BlockPos pos = new BlockPos(2, 2, 2);
        helper.setBlock(pos.below(), Blocks.STONE);
        WildebeestEntity wildebeest = helper.spawn(EntityTypes.WILDEBEEST.get(), pos);
        wildebeest.hurt(helper.getLevel().damageSources().generic(), 100.0F);

        helper.succeedWhen(() -> helper.assertItemEntityPresent(Items.BEEF, pos, 2.0D));
    }
}
