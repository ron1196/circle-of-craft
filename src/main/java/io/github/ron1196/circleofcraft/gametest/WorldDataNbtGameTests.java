package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.data.WorldData;
import net.minecraft.core.HolderLookup;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

/**
 * Locks the on-disk NBT shape of {@link WorldData} so save files written by previous mod versions
 * keep loading identically. Lives under gametest/ because constructing {@code WorldData} triggers
 * {@code QuestlineRegistry} static init, which pulls in {@code ModItems} — Forge registries
 * are only available in the Game Test runtime, not in plain JUnit.
 */
@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class WorldDataNbtGameTests {

    private static final String EMPTY = "empty";

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void freshWorldDataRoundTripsAsZeros(GameTestHelper helper) {
        WorldData reloaded = roundTrip(new WorldData(), helper);
        expect(helper, 0, reloaded.getZiraTreeTalkCount(), "ZiraTreeTalkCount");
        expect(helper, 0, reloaded.getPumbaaTalkCount(), "PumbaaTalkCount");
        expect(helper, 0, reloaded.getTimonRafikiTalkCount(), "TimonRafikiTalkCount");
        expect(helper, 0, reloaded.getRafikiCeremonyTick(), "RafikiCeremonyTick");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void ziraTreeTalkCountRoundTrips(GameTestHelper helper) {
        WorldData data = new WorldData();
        data.incrementZiraTreeTalkCount();
        data.incrementZiraTreeTalkCount();
        data.incrementZiraTreeTalkCount();
        expect(helper, 3, roundTrip(data, helper).getZiraTreeTalkCount(), "ZiraTreeTalkCount");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void pumbaaTalkCountRoundTrips(GameTestHelper helper) {
        WorldData data = new WorldData();
        data.incrementPumbaaTalkCount();
        data.incrementPumbaaTalkCount();
        expect(helper, 2, roundTrip(data, helper).getPumbaaTalkCount(), "PumbaaTalkCount");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void timonRafikiTalkCountRoundTrips(GameTestHelper helper) {
        WorldData data = new WorldData();
        data.incrementTimonRafikiTalkCount();
        data.incrementTimonRafikiTalkCount();
        data.incrementTimonRafikiTalkCount();
        data.incrementTimonRafikiTalkCount();
        expect(helper, 4, roundTrip(data, helper).getTimonRafikiTalkCount(), "TimonRafikiTalkCount");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void rafikiCeremonyTickRoundTrips(GameTestHelper helper) {
        WorldData data = new WorldData();
        data.setRafikiCeremonyTick(120);
        expect(helper, 120, roundTrip(data, helper).getRafikiCeremonyTick(), "RafikiCeremonyTick");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void resetMethodsClearFields(GameTestHelper helper) {
        WorldData data = new WorldData();
        data.incrementZiraTreeTalkCount();
        data.incrementPumbaaTalkCount();
        data.incrementTimonRafikiTalkCount();
        data.resetZiraTreeTalkCount();
        data.resetPumbaaTalkCount();
        data.resetTimonRafikiTalkCount();

        WorldData reloaded = roundTrip(data, helper);
        expect(helper, 0, reloaded.getZiraTreeTalkCount(), "ZiraTreeTalkCount after reset");
        expect(helper, 0, reloaded.getPumbaaTalkCount(), "PumbaaTalkCount after reset");
        expect(helper, 0, reloaded.getTimonRafikiTalkCount(), "TimonRafikiTalkCount after reset");
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void legacySaveWithoutCounterTagsDefaultsToZero(GameTestHelper helper) {
        // Saves from before the talk-count fields existed have no corresponding tags. Loading must
        // default to zero rather than crashing — guards forward compatibility.
        WorldData loaded = WorldData.load(new CompoundTag(), helper.getLevel().registryAccess());
        expect(helper, 0, loaded.getZiraTreeTalkCount(), "ZiraTreeTalkCount on legacy save");
        expect(helper, 0, loaded.getPumbaaTalkCount(), "PumbaaTalkCount on legacy save");
        expect(helper, 0, loaded.getTimonRafikiTalkCount(), "TimonRafikiTalkCount on legacy save");
        expect(helper, 0, loaded.getRafikiCeremonyTick(), "RafikiCeremonyTick on legacy save");
        if (loaded.hasQuestBookPillar()) {
            helper.fail("QuestBookPillar should default to false on a legacy save");
        }
        expect(helper, 0, loaded.getDefeatedHyenaTrioMask(), "DefeatedHyenaTrioMask on legacy save");
        if (loaded.isPrideRockRaidSpawned()) {
            helper.fail("PrideRockRaidSpawned should default to false on a legacy save");
        }
        expect(helper, 0, loaded.getPrideRockRaidWave(), "PrideRockRaidWave on legacy save");
        if (loaded.areFoothillScoutsSpawned()) {
            helper.fail("FoothillScoutsSpawned should default to false on a legacy save");
        }
        if (loaded.isPrideRockDenFurnished()) {
            helper.fail("PrideRockDenFurnished should default to false on a legacy save");
        }
        if (loaded.isNightChallengeActive()) {
            helper.fail("NightChallengeActive should default to false on a legacy save");
        }
        if (loaded.getLastDawnRoarDay() != -1L) {
            helper.fail("LastDawnRoarDay should default to -1 on a legacy save");
        }
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void prideRockWorldFieldsRoundTrip(GameTestHelper helper) {
        WorldData data = new WorldData();
        data.recordHyenaTrioKill(WorldData.TRIO_SHENZI_BIT);
        data.recordHyenaTrioKill(WorldData.TRIO_ED_BIT);
        data.setPrideRockRaidWave(2);
        data.setFoothillScoutsSpawned(true);
        data.markPrideRockDenFurnished();
        data.setNightChallengeActive(true);
        data.setLastDawnRoarDay(7L);

        WorldData reloaded = roundTrip(data, helper);
        expect(
                helper,
                WorldData.TRIO_SHENZI_BIT | WorldData.TRIO_ED_BIT,
                reloaded.getDefeatedHyenaTrioMask(),
                "DefeatedHyenaTrioMask");
        if (reloaded.isHyenaTrioDefeated()) {
            helper.fail("Trio should not be complete until Banzai is also defeated");
        }
        if (!reloaded.isPrideRockRaidSpawned()) {
            helper.fail("PrideRockRaidSpawned should be true when wave > 0");
        }
        expect(helper, 2, reloaded.getPrideRockRaidWave(), "PrideRockRaidWave");
        if (!reloaded.areFoothillScoutsSpawned()) {
            helper.fail("FoothillScoutsSpawned should survive a save");
        }
        if (!reloaded.isPrideRockDenFurnished()) {
            helper.fail("PrideRockDenFurnished should survive a save");
        }
        if (!reloaded.isNightChallengeActive()) {
            helper.fail("NightChallengeActive should survive a save");
        }
        if (reloaded.getLastDawnRoarDay() != 7L) {
            helper.fail("LastDawnRoarDay expected 7 but was " + reloaded.getLastDawnRoarDay());
        }
        reloaded.recordHyenaTrioKill(WorldData.TRIO_BANZAI_BIT);
        if (!reloaded.isHyenaTrioDefeated()) {
            helper.fail("Trio should be complete once all three bits are recorded");
        }
        helper.succeed();
    }

    @GameTest(template = EMPTY, timeoutTicks = 40)
    public void allFieldsRoundTripSimultaneously(GameTestHelper helper) {
        WorldData data = new WorldData();
        for (int i = 0; i < 5; i++) data.incrementZiraTreeTalkCount();
        for (int i = 0; i < 7; i++) data.incrementPumbaaTalkCount();
        for (int i = 0; i < 2; i++) data.incrementTimonRafikiTalkCount();
        data.setRafikiCeremonyTick(99);
        data.markQuestBookPillar();

        WorldData reloaded = roundTrip(data, helper);
        expect(helper, 5, reloaded.getZiraTreeTalkCount(), "ZiraTreeTalkCount");
        expect(helper, 7, reloaded.getPumbaaTalkCount(), "PumbaaTalkCount");
        expect(helper, 2, reloaded.getTimonRafikiTalkCount(), "TimonRafikiTalkCount");
        expect(helper, 99, reloaded.getRafikiCeremonyTick(), "RafikiCeremonyTick");
        if (!reloaded.hasQuestBookPillar()) {
            helper.fail("QuestBookPillar should survive a save");
        }
        helper.succeed();
    }

    private static WorldData roundTrip(WorldData data, GameTestHelper helper) {
        HolderLookup.Provider lookup = helper.getLevel().registryAccess();
        CompoundTag tag = new CompoundTag();
        data.save(tag, lookup);
        return WorldData.load(tag, lookup);
    }

    private static void expect(GameTestHelper helper, int expected, int actual, String field) {
        if (expected != actual) {
            helper.fail(field + " expected " + expected + " but was " + actual);
        }
    }
}
