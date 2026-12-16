package io.github.ron1196.circleofcraft.gametest;

import com.mojang.authlib.GameProfile;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.data.PlayerData;
import io.github.ron1196.circleofcraft.item.QuestBookItem;
import io.github.ron1196.circleofcraft.menu.QuestBookMenu;
import io.github.ron1196.circleofcraft.registry.ModItems;
import java.util.UUID;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/**
 * Pins down the {@link QuestBookMenu} container shape and shift-click behaviour. Tracked in
 * issue #65. Uses a fake player from {@link GameTestHelper#makeMockSurvivalPlayer()} since
 * {@link net.minecraft.world.entity.player.Inventory} requires a {@code Player} which requires a
 * {@code Level}.
 */
@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class QuestBookMenuGameTests {

    private static final String EMPTY = "empty";

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void menuHasExactly37Slots(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        QuestBookMenu menu = new QuestBookMenu(1, player.getInventory());

        if (menu.slots.size() != 37) {
            helper.fail("expected 37 slots, got " + menu.slots.size());
        }
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void slotZeroIsInfoSlotAtExpectedPosition(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        QuestBookMenu menu = new QuestBookMenu(1, player.getInventory());

        Slot slot0 = menu.slots.get(0);
        if (slot0.x != QuestBookMenu.INFO_SLOT_X || slot0.y != QuestBookMenu.INFO_SLOT_Y) {
            helper.fail("slot 0 at (" + slot0.x + "," + slot0.y + "), expected (" + QuestBookMenu.INFO_SLOT_X + ","
                    + QuestBookMenu.INFO_SLOT_Y + ")");
        }
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void mainInventoryRowsMapToPlayerSlots9Through35(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        QuestBookMenu menu = new QuestBookMenu(1, player.getInventory());

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                int menuIdx = 1 + row * 9 + col;
                Slot slot = menu.slots.get(menuIdx);
                int expectedInvIdx = 9 + row * 9 + col;
                if (slot.getContainerSlot() != expectedInvIdx) {
                    helper.fail("menu slot " + menuIdx + " points to inv " + slot.getContainerSlot() + ", expected "
                            + expectedInvIdx);
                    return;
                }
            }
        }
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void hotbarRowMapsToPlayerSlots0Through8(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        QuestBookMenu menu = new QuestBookMenu(1, player.getInventory());

        for (int col = 0; col < 9; col++) {
            int menuIdx = 28 + col;
            Slot slot = menu.slots.get(menuIdx);
            if (slot.getContainerSlot() != col) {
                helper.fail("hotbar menu slot " + menuIdx + " points to inv " + slot.getContainerSlot() + ", expected "
                        + col);
                return;
            }
            if (slot.y != QuestBookMenu.HOTBAR_Y) {
                helper.fail("hotbar slot " + menuIdx + " y=" + slot.y + ", expected " + QuestBookMenu.HOTBAR_Y);
                return;
            }
        }
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void shiftClickFromHotbarMovesItemIntoInfoSlot(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        player.getInventory().setItem(0, new ItemStack(Items.STICK));

        QuestBookMenu menu = new QuestBookMenu(1, player.getInventory());
        menu.quickMoveStack(player, 28);

        ItemStack info = menu.getInspectedStack();
        if (info.isEmpty() || !info.is(Items.STICK)) {
            helper.fail("info slot did not receive the stick after shift-click; got " + info);
        }
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void shiftClickFromInfoSlotMovesItemBackToInventory(GameTestHelper helper) {
        Player player = helper.makeMockPlayer(GameType.SURVIVAL);
        QuestBookMenu menu = new QuestBookMenu(1, player.getInventory());
        menu.slots.get(0).set(new ItemStack(Items.APPLE));

        menu.quickMoveStack(player, 0);

        if (!menu.getInspectedStack().isEmpty()) {
            helper.fail("info slot still has " + menu.getInspectedStack() + " after shift-click out");
        }
        if (!player.getInventory().contains(new ItemStack(Items.APPLE))) {
            helper.fail("player inventory does not contain the apple after shift-click out");
        }
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void acquiringBookKeepsFirstCopyClaimedAfterStoringIt(GameTestHelper helper) {
        FakePlayer player = new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "book_reader"));
        player.getInventory().setItem(0, new ItemStack(ModItems.QUEST_BOOK.get()));
        player.getInventory().tick();
        player.getInventory().setItem(0, ItemStack.EMPTY);

        QuestBookItem.giveFirstCopy(player);
        if (!PlayerData.get(player).hasReceivedQuestBook()
                || player.getInventory().countItem(ModItems.QUEST_BOOK.get()) != 0) {
            helper.fail("A player who stored their first book must not receive another free copy");
        }
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void rafikiProvidesOnlyOneFirstBook(GameTestHelper helper) {
        FakePlayer alreadyHasBook = new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "book_owner"));
        alreadyHasBook.getInventory().setItem(0, new ItemStack(ModItems.QUEST_BOOK.get()));
        QuestBookItem.giveFirstCopy(alreadyHasBook);
        if (alreadyHasBook.getInventory().countItem(ModItems.QUEST_BOOK.get()) != 1) {
            helper.fail("Rafiki must recognize a book already in inventory before its inventory tick");
        }

        FakePlayer missedChest = new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "book_seeker"));
        QuestBookItem.giveFirstCopy(missedChest);
        QuestBookItem.giveFirstCopy(missedChest);
        if (missedChest.getInventory().countItem(ModItems.QUEST_BOOK.get()) != 1) {
            helper.fail("Rafiki must give one book to a player who missed the chest");
        }
        helper.succeed();
    }
}
