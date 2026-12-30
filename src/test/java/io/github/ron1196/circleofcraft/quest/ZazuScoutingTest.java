package io.github.ron1196.circleofcraft.quest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.ron1196.circleofcraft.data.WorldData;
import net.minecraft.core.BlockPos;
import org.junit.jupiter.api.Test;

class ZazuScoutingTest {

    @Test
    void remainingTrioFormatsAllBitmaskCombinations() {
        assertEquals("Shenzi, Banzai, and Ed", ZazuScouting.formatRemainingTrio(0));
        assertEquals("Banzai and Ed", ZazuScouting.formatRemainingTrio(WorldData.TRIO_SHENZI_BIT));
        assertEquals("Shenzi and Ed", ZazuScouting.formatRemainingTrio(WorldData.TRIO_BANZAI_BIT));
        assertEquals("Shenzi and Banzai", ZazuScouting.formatRemainingTrio(WorldData.TRIO_ED_BIT));
        assertEquals("Ed", ZazuScouting.formatRemainingTrio(WorldData.TRIO_SHENZI_BIT | WorldData.TRIO_BANZAI_BIT));
        assertEquals("Banzai", ZazuScouting.formatRemainingTrio(WorldData.TRIO_SHENZI_BIT | WorldData.TRIO_ED_BIT));
        assertEquals("Shenzi", ZazuScouting.formatRemainingTrio(WorldData.TRIO_BANZAI_BIT | WorldData.TRIO_ED_BIT));
        assertEquals("none", ZazuScouting.formatRemainingTrio(WorldData.TRIO_ALL_BITS));
    }

    @Test
    void countDefeatedTrioIgnoresOutOfRangeBits() {
        assertEquals(0, ZazuScouting.countDefeatedTrio(0));
        assertEquals(1, ZazuScouting.countDefeatedTrio(WorldData.TRIO_SHENZI_BIT));
        assertEquals(2, ZazuScouting.countDefeatedTrio(WorldData.TRIO_BANZAI_BIT | WorldData.TRIO_ED_BIT));
        assertEquals(3, ZazuScouting.countDefeatedTrio(WorldData.TRIO_ALL_BITS | (1 << 7)));
    }

    @Test
    void graveyardWarningIncludesDirectionAndDistance() {
        BlockPos from = new BlockPos(384, 96, 0);
        BlockPos southGraveyard = new BlockPos(384, 70, 500);
        String msg = ZazuScouting.formatGraveyardWarning(from, southGraveyard, false);
        assertTrue(msg.contains("to the south"), msg);
        assertTrue(msg.contains("500"), msg);
        assertTrue(msg.contains("Shenzi, Banzai, and Ed"), msg);

        String closeMsg = ZazuScouting.formatGraveyardWarning(from, new BlockPos(390, 70, 10), false);
        assertTrue(closeMsg.contains("practically on top"), closeMsg);
    }

    @Test
    void generalBearingFormatsNearbyAndDistantLandmarks() {
        BlockPos from = new BlockPos(0, 70, 0);
        String far = ZazuScouting.formatBearing("Pride Rock stands proud", from, new BlockPos(384, 99, 0), false);
        assertTrue(far.contains("to the east"), far);
        assertTrue(far.contains("384"), far);

        String close = ZazuScouting.formatBearing("Pride Rock stands proud", from, new BlockPos(10, 70, 10), false);
        assertEquals("Pride Rock stands proud right here!", close);
    }
}
