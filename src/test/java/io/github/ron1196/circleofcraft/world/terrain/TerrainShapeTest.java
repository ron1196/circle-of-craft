package io.github.ron1196.circleofcraft.world.terrain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.ron1196.circleofcraft.world.terrain.layer.Layer;
import io.github.ron1196.circleofcraft.world.terrain.layer.TerrainLayers;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

class TerrainShapeTest {

    @Test
    void prideLandsRiversStayNarrow() {
        Layer layer = TerrainLayers.create(TerrainLayout.PRIDE_LANDS, 12345L);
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
<<<<<<< HEAD
        assertEquals(ids[0], TerrainLayers.create(TerrainLayout.PRIDE_LANDS, 12345L).sample(0, 0, 1, 1)[0]);
=======
        assertEquals(
                ids[0], TerrainLayers.create(TerrainLayout.PRIDE_LANDS, 12345L).sample(0, 0, 1, 1)[0]);
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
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

<<<<<<< HEAD
=======
    @Test
    void prideLandsIncludesDesertAndOutlandsIncludesMountains() {
        Layer pride = TerrainLayers.create(TerrainLayout.PRIDE_LANDS, 98765L);
        int[] prideIds = pride.sample(-128, -128, 256, 256);
        boolean sawDesert = false;
        for (int id : prideIds) {
            if (id == TerrainBiomes.DESERT) {
                sawDesert = true;
                break;
            }
        }
        assertTrue(sawDesert, "Pride Lands layer should emit pride_desert");

        Layer outlands = TerrainLayers.create(TerrainLayout.OUTLANDS, 111L);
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

>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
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
