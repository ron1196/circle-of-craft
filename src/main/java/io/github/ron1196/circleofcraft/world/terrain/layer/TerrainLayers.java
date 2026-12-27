package io.github.ron1196.circleofcraft.world.terrain.layer;

import io.github.ron1196.circleofcraft.world.terrain.TerrainBiomes;
import io.github.ron1196.circleofcraft.world.terrain.TerrainLayout;

public final class TerrainLayers {

    private static final int[] PRIDE_BIOMES = {
        TerrainBiomes.SAVANNAH,
        TerrainBiomes.RAINFOREST,
        TerrainBiomes.MOUNTAINS,
        TerrainBiomes.ARID_SAVANNAH,
        TerrainBiomes.DESERT,
        TerrainBiomes.GRASSLAND_SAVANNAH,
        TerrainBiomes.WOODED_SAVANNAH,
        TerrainBiomes.BANANA_FOREST
    };

    private TerrainLayers() {}

    public static Layer create(TerrainLayout layout, long seed, boolean withGraveyards) {
        Layer layer =
                switch (layout) {
                    case PRIDE_LANDS -> prideLands(withGraveyards);
                    case OUTLANDS -> outlands();
                    case UPENDI -> new BiomePickLayer(1L, new int[] {TerrainBiomes.UPENDI});
                };
        layer.initWorldGenSeed(seed + 1994L);
        return layer;
    }

    private static Layer prideLands(boolean withGraveyards) {
        return landWithRivers(new BiomePickLayer(200L, PRIDE_BIOMES), TerrainBiomes.RIVER, withGraveyards);
    }

    private static Layer outlands() {
        return landWithRivers(
                new BiomePickLayer(200L, new int[] {TerrainBiomes.OUTLANDS}), TerrainBiomes.OUTLANDS_RIVER, false);
    }

    private static Layer landWithRivers(Layer scattered, int riverId, boolean withGraveyards) {
        int scale = 4;
        Layer layer = scattered;
        layer = new FuzzyZoomLayer(2000L, layer);
        layer = new ZoomLayer(2001L, layer);
        layer = new ZoomLayer(2002L, layer);
        layer = new ZoomLayer(2003L, layer);

        Layer rivers = ZoomLayer.magnify(1000L, layer, 0);
        rivers = new RiverInitLayer(100L, rivers);
        rivers = ZoomLayer.magnify(1000L, rivers, scale + 2);
        rivers = new RiverLayer(1L, rivers, riverId);
        rivers = new SmoothLayer(1000L, rivers);

        Layer biomes = ZoomLayer.magnify(1000L, layer, 0);
        biomes = new BiomePickLayer(200L, biomes, scatteredBiomes(scattered));
        if (withGraveyards) {
            biomes = new GraveyardLayer(300L, biomes);
        }
        biomes = ZoomLayer.magnify(1000L, biomes, 2);
        layer = new HillsLayer(1000L, biomes);
        layer = ZoomLayer.magnify(1000L, layer, scale);
        layer = new SmoothLayer(1000L, layer);
        return new RiverMixLayer(100L, layer, rivers);
    }

    private static int[] scatteredBiomes(Layer scattered) {
        if (scattered instanceof BiomePickLayer pick) {
            return pick.biomes();
        }
        throw new IllegalStateException("Terrain scatter layer is not a biome pick");
    }
}
