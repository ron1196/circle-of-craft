package io.github.ron1196.circleofcraft.world.terrain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

class PrideRockLandmarkTest {

    @Test
    void rafikiWalksTheSouthStairsAndTurnsAtTheDenInBothDirections() {
        assertEquals(PrideRockLandmark.SOUTH_PATH_MID, BlockPos.containing(PrideRockLandmark.rafikiRoute(0)));
        assertEquals(new BlockPos(387, 87, 22), BlockPos.containing(PrideRockLandmark.rafikiRoute(21)));
        assertEquals(new BlockPos(387, 87, 0), BlockPos.containing(PrideRockLandmark.rafikiRoute(43)));
        int length = PrideRockLandmark.RAFIKI_ROUTE_LENGTH;
        assertEquals(PrideRockLandmark.CEREMONY_RAFIKI_POS, BlockPos.containing(PrideRockLandmark.rafikiRoute(length)));
        Vec3 previous = PrideRockLandmark.rafikiRoute(0);
        for (int i = 1; i <= length * 10; i++) {
            Vec3 point = PrideRockLandmark.rafikiRoute(i / 10.0D);
            assertEquals(0.1D, point.subtract(previous).horizontalDistance(), 1.0E-6D);
            assertTrue(point.y >= previous.y && point.y - previous.y <= 0.25D);
            assertEquals(i / 10.0D, PrideRockLandmark.rafikiProgress(point), 1.0E-6D);
            Vec3 back = PrideRockLandmark.rafikiRoute(PrideRockLandmark.rafikiProgress(point) - 0.1D);
            assertEquals(0.0D, back.distanceTo(previous), 1.0E-6D);
            previous = point;
        }
    }

    @Test
    void denLandmarksHaveWalkableHeadroom() {
        for (BlockPos pos : new BlockPos[] {PrideRockLandmark.DEN_HEART, PrideRockLandmark.ROYAL_SHELF}) {
            assertDenSpotWalkable(pos);
        }
        assertTrue(PrideRockLandmark.PRIDE_LOUNGE_SPOTS.size() >= 9);
        for (BlockPos pos : PrideRockLandmark.PRIDE_LOUNGE_SPOTS) {
            int localX = pos.getX() - PrideRockLandmark.CENTER_X;
            if (localX < 0) {
                assertDenSpotWalkable(pos);
            } else {
                assertEquals(PrideRock.ledgeTop(localX, pos.getZ()) + 1, pos.getY());
            }
        }
    }

    private static void assertDenSpotWalkable(BlockPos pos) {
        int localX = pos.getX() - PrideRockLandmark.CENTER_X;
        int z = pos.getZ();
        int floor = PrideRockDen.shelf(localX, z);
        int clearance = PrideRockDen.clearance(localX, z);
        assertEquals(PrideRockLandmark.DEN_FLOOR_Y + floor + 1, pos.getY());
        assertTrue(clearance - floor >= 3, "Den spot " + pos + " lacked headroom");
    }

    @Test
    void promontoryLandmarksAlignWithLedgeTop() {
        for (BlockPos pos : new BlockPos[] {
            PrideRockLandmark.DEN_MOUTH,
            PrideRockLandmark.PROMONTORY_PERCH,
            PrideRockLandmark.PROMONTORY_OVERLOOK,
            PrideRockLandmark.PROMONTORY_TIP,
            PrideRockLandmark.CEREMONY_RAFIKI_POS,
            PrideRockLandmark.CEREMONY_SIMBA_POS,
            PrideRockLandmark.CEREMONY_MUFASA_POS,
            PrideRockLandmark.CEREMONY_SARABI_POS
        }) {
            int localX = pos.getX() - PrideRockLandmark.CENTER_X;
            assertEquals(PrideRock.ledgeTop(localX, pos.getZ()) + 1, pos.getY());
        }
        assertTrue(PrideRockLandmark.PROMONTORY_TIP.getY() > PrideRockLandmark.DEN_MOUTH.getY());
        assertTrue(PrideRockLandmark.CEREMONY_SPECTATOR_SPOTS.size() >= 36);
        for (BlockPos spot : PrideRockLandmark.CEREMONY_SPECTATOR_SPOTS) {
            assertTrue(
                    spot.getX() >= PrideRockLandmark.CENTER_X + 67,
                    "Spectator spot " + spot + " should stand clear east of Pride Rock's pier and boulders");
        }
    }

    @Test
    void sanctuaryCoversDenAndPromontoryButNotSouthTrailFoot() {
        assertTrue(PrideRockLandmark.isInsideSanctuary(
                PrideRockLandmark.DEN_HEART.getX(),
                PrideRockLandmark.DEN_HEART.getY(),
                PrideRockLandmark.DEN_HEART.getZ()));
        assertTrue(PrideRockLandmark.isInsideSanctuary(
                PrideRockLandmark.ROYAL_SHELF.getX(),
                PrideRockLandmark.ROYAL_SHELF.getY(),
                PrideRockLandmark.ROYAL_SHELF.getZ()));
        assertTrue(PrideRockLandmark.isInsideSanctuary(
                PrideRockLandmark.PROMONTORY_TIP.getX(),
                PrideRockLandmark.PROMONTORY_TIP.getY(),
                PrideRockLandmark.PROMONTORY_TIP.getZ()));

        assertFalse(PrideRockLandmark.isInsideSanctuary(
                PrideRockLandmark.SOUTH_PATH_FOOT.getX(),
                PrideRockLandmark.SOUTH_PATH_FOOT.getY(),
                PrideRockLandmark.SOUTH_PATH_FOOT.getZ()));
        assertFalse(PrideRockLandmark.isInsideSanctuary(0, 70, 0));
    }

    @Test
    void promontoryTipZoneRecognizesTipAndRejectsDenAndGround() {
        BlockPos tip = PrideRockLandmark.PROMONTORY_TIP;
        assertTrue(PrideRockLandmark.isOnPromontoryTip(tip.getX() + 0.5D, tip.getY(), tip.getZ() + 0.5D));

        BlockPos den = PrideRockLandmark.DEN_HEART;
        assertFalse(PrideRockLandmark.isOnPromontoryTip(den.getX() + 0.5D, den.getY(), den.getZ() + 0.5D));
        assertFalse(PrideRockLandmark.isOnPromontoryTip(tip.getX() + 0.5D, 69.0D, tip.getZ() + 0.5D));
    }

    @Test
    void dawnAndNightWindowsWrapCleanlyAcrossDays() {
        assertTrue(PrideRockLandmark.isDawnTime(0L));
        assertTrue(PrideRockLandmark.isDawnTime(23500L));
        assertTrue(PrideRockLandmark.isDawnTime(48000L + 1000L));
        assertFalse(PrideRockLandmark.isDawnTime(6000L));
        assertFalse(PrideRockLandmark.isDawnTime(18000L));

        assertTrue(PrideRockLandmark.isNightTime(13000L));
        assertTrue(PrideRockLandmark.isNightTime(18000L));
        assertTrue(PrideRockLandmark.isNightTime(22999L));
        assertFalse(PrideRockLandmark.isNightTime(23000L));
        assertFalse(PrideRockLandmark.isNightTime(6000L));

        assertEquals(0L, PrideRockLandmark.dayNumber(500L));
        assertEquals(1L, PrideRockLandmark.dayNumber(24000L));
        assertEquals(3L, PrideRockLandmark.dayNumber(72500L));
    }

    @Test
    void mufasaPostFollowsScheduleAndQuestOverrides() {
        assertEquals(PrideRockLandmark.PROMONTORY_OVERLOOK, PrideRockLandmark.mufasaPost(1000L, false, false));
        assertEquals(PrideRockLandmark.ROYAL_SHELF, PrideRockLandmark.mufasaPost(18000L, false, false));
        assertEquals(PrideRockLandmark.SOUTH_PATH_TOP, PrideRockLandmark.mufasaPost(18000L, true, false));
        assertEquals(PrideRockLandmark.PROMONTORY_OVERLOOK, PrideRockLandmark.mufasaPost(18000L, false, true));
    }
}
