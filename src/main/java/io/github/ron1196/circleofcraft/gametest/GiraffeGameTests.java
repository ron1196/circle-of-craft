package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.animal.GiraffeEntity;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class GiraffeGameTests {

    @GameTest(template = "empty", timeoutTicks = 40)
    public void riderSitsOnTheSaddle(GameTestHelper helper) {
        GiraffeEntity giraffe = helper.spawn(EntityTypes.GIRAFFE.get(), new BlockPos(2, 2, 2));
        Player rider = helper.makeMockPlayer(GameType.SURVIVAL);
        rider.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(ModItems.GIRAFFE_SADDLE.get()));
        giraffe.mobInteract(rider, InteractionHand.MAIN_HAND);
        giraffe.mobInteract(rider, InteractionHand.MAIN_HAND);
        if (rider.getVehicle() != giraffe) {
            helper.fail("Using the saddle and interacting again should let the player ride the giraffe");
        }

        giraffe.positionRider(rider);
        double hipsAboveGround = rider.getY() - giraffe.getY() + 0.75D;
        if (Math.abs(hipsAboveGround - 2.6875D) > 1.0D / 32.0D) {
            helper.fail("The rider's hips should meet the saddle, got height " + hipsAboveGround);
        }
        rider.stopRiding();
        helper.succeed();
    }
}
