package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.RugEntity;
import io.github.ron1196.circleofcraft.entity.animal.LionEntity;
import io.github.ron1196.circleofcraft.entity.animal.OstrichEntity;
import io.github.ron1196.circleofcraft.entity.animal.WarthogEntity;
import io.github.ron1196.circleofcraft.entity.animal.ZebraEntity;
import io.github.ron1196.circleofcraft.entity.hostile.OutlanderEntity;
import io.github.ron1196.circleofcraft.entity.hostile.VultureEntity;
import io.github.ron1196.circleofcraft.entity.npc.PumbaaEntity;
import io.github.ron1196.circleofcraft.entity.npc.ScarEntity;
import io.github.ron1196.circleofcraft.entity.npc.SimbaEntity;
import io.github.ron1196.circleofcraft.entity.npc.TicketLionEntity;
import io.github.ron1196.circleofcraft.entity.npc.ZiraEntity;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class GroupAAndWildlifeGameTests {

    private static final String EMPTY = "empty";
    private static final BlockPos CENTER = new BlockPos(2, 2, 2);

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void warthogSpawnsBreedsAndPreservesPumbaa(GameTestHelper helper) {
        WarthogEntity warthog = helper.spawn(EntityTypes.WARTHOG.get(), CENTER);
        WarthogEntity mate = helper.spawn(EntityTypes.WARTHOG.get(), CENTER.east());
        PumbaaEntity pumbaa = helper.spawn(EntityTypes.PUMBAA.get(), CENTER.west());

        helper.assertTrue(warthog.isFood(new ItemStack(ModItems.BUG.get())), "Warthog should accept bugs");
        helper.assertTrue(warthog.isFood(new ItemStack(Items.CARROT)), "Warthog should accept carrots");
        AgeableMob baby = warthog.getBreedOffspring(helper.getLevel(), mate);
        helper.assertTrue(baby instanceof WarthogEntity, "Warthog breeding should produce a Warthog");
        helper.assertTrue(pumbaa.isAlive(), "Existing Pumbaa NPC should remain intact");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void lionOutlanderAndTicketLionHaveLionAnimations(GameTestHelper helper) {
        LionEntity lion = helper.spawn(EntityTypes.LION.get(), CENTER);
        OutlanderEntity outlander = helper.spawn(EntityTypes.OUTLANDER.get(), CENTER.east());
        TicketLionEntity ticketLion = helper.spawn(EntityTypes.TICKET_LION.get(), CENTER.west());

        helper.assertFalse(lion.lionResting(), "Lion should not start resting");
        lion.setLionResting(true);
        helper.assertTrue(lion.lionResting(), "Lion resting flag should sync");
        helper.assertTrue(outlander.lionAnimations() != null, "Outlander should have LionAnimations");
        helper.assertTrue(ticketLion.lionAnimations() != null, "Ticket Lion should have LionAnimations");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void zebraOstrichAndVultureExposeVisualState(GameTestHelper helper) {
        ZebraEntity zebra = helper.spawn(EntityTypes.ZEBRA.get(), CENTER);
        OstrichEntity ostrich = helper.spawn(EntityTypes.OSTRICH.get(), CENTER.east());
        VultureEntity vulture = helper.spawn(EntityTypes.VULTURE.get(), CENTER.west());

        helper.assertTrue(zebra.animations() != null, "Zebra should have HerdAnimations");
        helper.assertTrue(ostrich.isAlive(), "Ostrich should spawn cleanly now that it is enabled");
        helper.assertTrue(vulture.getFlyAmount() == 0.0F, "Grounded vulture should start at zero flyAmount");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void namedCharacterModelsAndRugsRemainIntact(GameTestHelper helper) {
        SimbaEntity simba = helper.spawn(EntityTypes.SIMBA.get(), CENTER);
        ScarEntity scar = helper.spawn(EntityTypes.SCAR.get(), CENTER.east());
        ZiraEntity zira = helper.spawn(EntityTypes.ZIRA.get(), CENTER.west());
        RugEntity rug = helper.spawn(EntityTypes.RUG.get(), CENTER.north());

        helper.assertTrue(simba.isAlive(), "Simba should remain intact");
        helper.assertTrue(scar.isAlive(), "Scar should remain intact");
        helper.assertTrue(zira.isAlive(), "Zira should remain intact");
        helper.assertTrue(rug.isAlive(), "Scar/Zira rugs should remain intact");
        helper.succeed();
    }
}
