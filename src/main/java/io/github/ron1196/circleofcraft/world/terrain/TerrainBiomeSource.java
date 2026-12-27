package io.github.ron1196.circleofcraft.world.terrain;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.ron1196.circleofcraft.world.terrain.layer.Layer;
import io.github.ron1196.circleofcraft.world.terrain.layer.TerrainLayers;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;

/** Land-and-river biome map. Low terrain is a river, never an ocean basin. */
public class TerrainBiomeSource extends BiomeSource {

    public static final MapCodec<TerrainBiomeSource> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Codec.STRING.fieldOf("layout").forGetter(source -> source.layout.id),
                    Biome.CODEC.listOf().fieldOf("biomes").forGetter(source -> source.biomes))
            .apply(instance, instance.stable(TerrainBiomeSource::new)));

    private final TerrainLayout layout;
    private final List<Holder<Biome>> biomes;
    private final Holder<Biome>[] byId;
    private final Holder<Biome> fallback;
    private Layer layer;
    private long layerSeed = Long.MIN_VALUE;

    public TerrainBiomeSource(String layoutId, List<Holder<Biome>> biomes) {
        this.layout = TerrainLayout.byId(layoutId);
        this.biomes = List.copyOf(biomes);
        @SuppressWarnings("unchecked")
        Holder<Biome>[] table = new Holder[TerrainBiomes.COUNT];
        this.byId = table;
        for (Holder<Biome> biome : this.biomes) {
            int id = biome.unwrapKey()
                    .map(key -> TerrainBiomes.idForPath(key.location().getPath()))
                    .orElse(-1);
            if (id >= 0) {
                this.byId[id] = biome;
            }
        }
        for (int required : TerrainBiomes.requiredIds(this.layout)) {
            if (this.byId[required] == null) {
                throw new IllegalStateException("Terrain layout " + layoutId + " is missing biome id " + required);
            }
        }
        this.fallback = this.biomes.get(0);
    }

    public TerrainLayout layout() {
        return this.layout;
    }

    public int[] sampleIds(int x, int z, int width, int height) {
        int[] ids = layer().sample(x, z, width, height);
        // Older saved dimension definitions may lack the optional biome.
        if (layout == TerrainLayout.PRIDE_LANDS && byId[TerrainBiomes.PRIDE_ROCK] != null) {
            PrideRock.overlay(ids, x, z, width, height);
        }
        return ids;
    }

    @Override
    protected MapCodec<? extends BiomeSource> codec() {
        return CODEC;
    }

    @Override
    protected Stream<Holder<Biome>> collectPossibleBiomes() {
        return this.biomes.stream();
    }

    @Override
    public Holder<Biome> getNoiseBiome(int x, int y, int z, Climate.Sampler sampler) {
        int[] id = sampleIds(x, z, 1, 1);
        Holder<Biome> biome = this.byId[id[0]];
        return biome == null ? this.fallback : biome;
    }

    public int biomeId(Holder<Biome> biome) {
        return biome.unwrapKey()
                .map(key -> TerrainBiomes.idForPath(key.location().getPath()))
                .orElse(TerrainBiomes.SAVANNAH);
    }

    private Layer layer() {
        long seed = WorldSeed.get();
        Layer current = this.layer;
        if (current != null && this.layerSeed == seed) {
            return current;
        }
        synchronized (this) {
            if (this.layer == null || this.layerSeed != seed) {
                this.layer =
                        TerrainLayers.create(this.layout, seed, this.byId[TerrainBiomes.ELEPHANT_GRAVEYARD] != null);
                this.layerSeed = seed;
            }
            return this.layer;
        }
    }
}
