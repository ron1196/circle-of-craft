package io.github.ron1196.circleofcraft.world.terrain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.ron1196.circleofcraft.world.terrain.layer.GraveyardLayer;
import io.github.ron1196.circleofcraft.world.terrain.layer.Layer;
import io.github.ron1196.circleofcraft.world.terrain.layer.TerrainLayers;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

class TerrainShapeTest {

    @Test
    void prideRockMatchesAcrossChunkAndSingleBiomeQueries() {
        int center = PrideRock.CENTER_X / 4;
        int[] region = new int[96 * 64];
        Arrays.fill(region, TerrainBiomes.RIVER);
        PrideRock.overlay(region, center - 64, -32, 96, 64);
        assertEquals(TerrainBiomes.PRIDE_ROCK, region[32 * 96 + 64]);
        assertEquals(TerrainBiomes.RIVER, region[32 * 96]);
        for (int i = 0; i < region.length; i++) {
            int[] single = {TerrainBiomes.RIVER};
            PrideRock.overlay(single, center - 64 + i % 96, -32 + i / 96, 1, 1);
            assertEquals(region[i], single[0]);
        }
    }

    @Test
    void foothillsExtendWestWithoutMovingTheEasternBoundary() {
        int[] strip = new int[97];
        Arrays.fill(strip, TerrainBiomes.SAVANNAH);
        PrideRock.overlay(strip, PrideRock.CENTER_X / 4 - 48, 0, strip.length, 1);
        assertEquals(TerrainBiomes.PRIDE_ROCK, strip[8]); // 160 blocks west
        assertEquals(TerrainBiomes.SAVANNAH, strip[88]); // 160 blocks east
        // The spine rises gradually from the west and drops away ahead of the cliff.
        int toe = PrideRock.backSlope(-145, -7, 0);
        int middle = PrideRock.backSlope(-80, -7, 0);
        int shoulder = PrideRock.backSlope(-42, -7, 0);
        assertTrue(PrideRock.backSlope(-180, -7, 0) <= 0);
        assertTrue(toe > 3 && toe < middle && middle < shoulder);
        assertTrue(PrideRock.backSlope(-12, -27, 0) + 68 < PrideRock.boulderTop(-12, -27));
    }

    @Test
    void bouldersFlankThePierAndLeaveTheArchOpen() {
        assertTrue(PrideRock.boulderTop(47, -9) > TerrainNoise.SEA_LEVEL + 8);
        assertTrue(PrideRock.boulderTop(44, 11) > TerrainNoise.SEA_LEVEL + 8);
        for (int x = 17; x <= 27; x++) {
            assertEquals(0, PrideRock.boulderTop(x, 0));
        }
    }

    @Test
    void plainBlendsAtTheRimWithoutFrequentOneBlockLedges() {
        assertEquals(64, PrideRock.plainHeight(112, 0, 64, 0));
        int changes = 0;
        for (int z = -50; z <= 50; z++) {
            for (int x = 10; x <= 55; x++) {
                int y = PrideRock.plainHeight(x, z, 64, 1);
                if (y != PrideRock.plainHeight(x - 1, z, 64, 1)) {
                    changes++;
                }
            }
        }
        assertTrue(changes < 100);
    }

    @Test
    void northPlateTiltsAcrossItsFaceAndDropsAtTheEdge() {
        int high = PrideRock.boulderTop(-22, -25);
        int low = PrideRock.boulderTop(-6, -25);
        assertTrue(high >= low + 5);
        assertTrue(PrideRock.boulderTop(-14, -30) > PrideRock.boulderTop(-14, -34) + 4);
    }

    @Test
    void prideRockHasABroadCrownAndAnOpenArch() {
        for (int x = -4; x <= 4; x++) {
            assertTrue(PrideRock.summit(x, 86, -1));
        }
        assertTrue(PrideRock.pier(43, 0, 0));
        assertTrue(PrideRock.pier(28, 19, 0));
        for (int h = 0; h < 16; h++) {
            assertFalse(PrideRock.pier(20, h, 0));
        }
    }

    @Test
    void prideRockOverhangStaysConnectedToTheCliff() {
        for (int h = 1; h <= 88; h++) {
            for (int z = -22; z <= 22; z++) {
                for (int x = 1; x <= 10; x++) {
                    if (PrideRock.summit(x, h, z)) {
                        assertTrue(PrideRock.summit(x - 1, h, z));
                    }
                }
            }
        }
    }

    @Test
    void prideRockLedgeRisesInWalkableStepsAndTapers() {
        for (int x = 1; x <= PrideRock.TIP; x++) {
            int step = PrideRock.ledgeTop(x) - PrideRock.ledgeTop(x - 1);
            assertTrue(step == 0 || step == 1);
            assertTrue(PrideRock.ledgeDepth(x) <= PrideRock.ledgeDepth(x - 1));
        }
        assertEquals(2, PrideRock.ledgeDepth(PrideRock.TIP));
    }

    @Test
    void ledgeBreaksAreObliqueButTheCenterPathStaysWalkable() {
        assertTrue(PrideRock.ledgeDepth(10) >= 11);
        assertTrue(PrideRock.ledgeTop(20, 5) > PrideRock.ledgeTop(20, -5));
        for (int z = -1; z <= 1; z++) {
            for (int x = 1; x <= PrideRock.TIP; x++) {
                assertTrue(Math.abs(PrideRock.ledgeTop(x, z) - PrideRock.ledgeTop(x - 1, z)) <= 1);
            }
        }
    }

    @Test
    void denLandingIsLevelFromPillarToPillar() {
        int landing = PrideRock.ledgeTop(4);
        for (int x = 4; x <= 9; x++) {
            for (int z = -6; z <= 8; z++) {
                assertEquals(landing, PrideRock.ledgeTop(x, z));
            }
        }
    }

    @Test
    void supportHasBroadTerracesOnItsExposedBack() {
        for (int x = 49; x <= 53; x++) {
            assertTrue(PrideRock.pier(x, 7, 0));
            assertFalse(PrideRock.pier(x, 8, 0));
        }
        for (int x = 41; x <= 45; x++) {
            assertTrue(PrideRock.pier(x, 14, 0));
            assertFalse(PrideRock.pier(x, 15, 0));
        }
    }

    @Test
    void denOpensUnderAnOffsetSlabAndWidensInside() {
        assertTrue(PrideRockDen.clearance(0, 4) > PrideRockDen.clearance(0, -4));
        assertTrue(PrideRockDen.clearance(-15, -11) >= 5);
        assertTrue(PrideRockDen.clearance(-15, 9) >= 5);
        assertEquals(0, PrideRockDen.clearance(-32, 0));
        assertEquals(0, PrideRockDen.clearance(-12, -17));
    }

    @Test
    void denHasAWalkableApproachToTheRaisedShelf() {
        int previous = PrideRock.ledgeTop(5) - PrideRock.ledgeTop(0);
        for (int x = 4; x >= -25; x--) {
            int floor = PrideRockDen.shelf(x, 0);
            if (x >= 0) {
                assertEquals(PrideRock.ledgeTop(x) - PrideRock.ledgeTop(0), floor);
            }
            assertTrue(Math.abs(floor - previous) <= 1);
            assertTrue(PrideRockDen.clearance(x, 0) - floor >= 3);
            previous = floor;
        }
        assertEquals(0, PrideRockDen.shelf(-12, 0));
        assertEquals(2, PrideRockDen.shelf(-23, 0));
    }

    @Test
    void northShelfIsAccessibleFromTheRear() {
        int previous = PrideRockDen.shelf(-23, 0);
        for (int z = -1; z >= -7; z--) {
            int floor = PrideRockDen.shelf(-23, z);
            assertTrue(Math.abs(floor - previous) <= 1);
            assertTrue(PrideRockDen.clearance(-23, z) - floor >= 3);
            previous = floor;
        }
        assertEquals(4, previous);
        assertEquals(4, PrideRockDen.shelf(-18, -8));
    }

    @Test
    void prideLandsRiversStayNarrow() {
        Layer layer = TerrainLayers.create(TerrainLayout.PRIDE_LANDS, 12345L, true);
        int[] ids = layer.sample(0, 0, 256, 256);
        int rivers = 0;
        boolean sawLand = false;
        for (int id : ids) {
            assertTrue(id > 0, "land map emitted an ocean cell");
            if (id == TerrainBiomes.RIVER) {
                rivers++;
            } else {
                sawLand = true;
            }
        }
        assertTrue(sawLand);
        double fraction = rivers / (double) ids.length;
        assertTrue(fraction > 0.005 && fraction < 0.15, "river fraction was " + fraction);
        assertEquals(
                ids[0], TerrainLayers.create(TerrainLayout.PRIDE_LANDS, 12345L, true).sample(0, 0, 1, 1)[0]);
    }

    @Test
    void savannahStaysAboveSeaLevel() {
        TerrainNoise noise = new TerrainNoise(99L);
        int above = 0;
        int samples = 64;
        for (int i = 0; i < samples; i++) {
            int y = noise.surfaceY(i * 32, i * 17, TerrainShapeTest::savannah, false);
            if (y >= TerrainNoise.SEA_LEVEL) {
                above++;
            }
        }
        assertTrue(above >= samples * 0.7, "only " + above + " of " + samples + " savannah columns cleared sea level");
    }

    @Test
    void riversDropBelowSeaLevel() {
        TerrainNoise noise = new TerrainNoise(99L);
        int below = 0;
        int samples = 32;
        for (int i = 0; i < samples; i++) {
            int y = noise.surfaceY(i * 24, -i * 13, TerrainShapeTest::river, false);
            if (y < TerrainNoise.SEA_LEVEL) {
                below++;
            }
        }
        assertTrue(below >= samples * 0.7, "only " + below + " of " + samples + " river columns were below sea level");
    }

    @Test
    void prideLandsIncludesDesertAndOutlandsIncludesMountains() {
        Layer pride = TerrainLayers.create(TerrainLayout.PRIDE_LANDS, 98765L, true);
        int[] prideIds = pride.sample(-128, -128, 256, 256);
        boolean sawDesert = false;
        for (int id : prideIds) {
            if (id == TerrainBiomes.DESERT) {
                sawDesert = true;
                break;
            }
        }
        assertTrue(sawDesert, "Pride Lands layer should emit pride_desert");

        Layer outlands = TerrainLayers.create(TerrainLayout.OUTLANDS, 111L, true);
        int[] outlandIds = outlands.sample(-128, -128, 256, 256);
        boolean sawOutlandsMountains = false;
        for (int id : outlandIds) {
            if (id == TerrainBiomes.OUTLANDS_MOUNTAINS) {
                sawOutlandsMountains = true;
                break;
            }
        }
        assertTrue(sawOutlandsMountains, "Outlands layer should emit outlands_mountains");
    }

    @Test
    void graveyardOnlyReplacesDryCells() {
        int[] source = new int[64 * 64];
        for (int i = 0; i < source.length; i++) {
            source[i] = 1 + i % TerrainBiomes.BANANA_FOREST;
        }
        Layer layer = new GraveyardLayer(300L, new FixedLayer(source));
        layer.initWorldGenSeed(7L);
        int[] ids = layer.sample(0, 0, 64, 64);
        int graves = 0;
        for (int i = 0; i < ids.length; i++) {
            if (ids[i] == TerrainBiomes.ELEPHANT_GRAVEYARD) {
                graves++;
                assertTrue(
                        source[i] == TerrainBiomes.ARID_SAVANNAH || source[i] == TerrainBiomes.DESERT,
                        "graveyard replaced biome " + source[i]);
            } else {
                assertEquals(source[i], ids[i]);
            }
        }
        assertTrue(graves > 0);
    }

    @Test
    void graveyardIsRareInPrideLandsAndAbsentFromOutlands() {
        double pride = graveyardFraction(TerrainLayout.PRIDE_LANDS);
        assertTrue(pride > 0.01 && pride < 0.1, "graveyard fraction was " + pride);
        assertEquals(0.0, graveyardFraction(TerrainLayout.OUTLANDS));
    }

    @Test
    void graveyardStaysMostlyDry() {
        TerrainNoise noise = new TerrainNoise(99L);
        int above = 0;
        int samples = 64;
        for (int i = 0; i < samples; i++) {
            int y = noise.surfaceY(i * 32, i * 17, TerrainShapeTest::graveyard, false);
            if (y >= TerrainNoise.SEA_LEVEL) {
                above++;
            }
        }
        assertTrue(above >= samples * 0.8, "only " + above + " of " + samples + " graveyard columns were dry");
    }

    private static double graveyardFraction(TerrainLayout layout) {
        int[] ids = TerrainLayers.create(layout, 12345L, true).sample(-1024, -1024, 2048, 2048);
        return Arrays.stream(ids).filter(id -> id == TerrainBiomes.ELEPHANT_GRAVEYARD).count() / (double) ids.length;
    }

    private static final class FixedLayer extends Layer {
        private final int[] ids;

        FixedLayer(int[] ids) {
            super(1L);
            this.ids = ids;
        }

        @Override
        public int[] getInts(int x, int z, int width, int height) {
            return this.ids;
        }
    }

    private static int[] graveyard(int x, int z, int width, int height) {
        int[] ids = new int[width * height];
        Arrays.fill(ids, TerrainBiomes.ELEPHANT_GRAVEYARD);
        return ids;
    }

    private static int[] savannah(int x, int z, int width, int height) {
        int[] ids = new int[width * height];
        Arrays.fill(ids, TerrainBiomes.SAVANNAH);
        return ids;
    }

    private static int[] river(int x, int z, int width, int height) {
        int[] ids = new int[width * height];
        Arrays.fill(ids, TerrainBiomes.RIVER);
        return ids;
    }
}
