package io.github.ron1196.circleofcraft.world.terrain;

import com.mojang.serialization.MapCodec;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.carver.CaveCarverConfiguration;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TerrainTypes {

    public static final DeferredRegister<MapCodec<? extends BiomeSource>> BIOME_SOURCES =
            DeferredRegister.create(Registries.BIOME_SOURCE, CircleOfCraftMod.MOD_ID);

    public static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(Registries.CHUNK_GENERATOR, CircleOfCraftMod.MOD_ID);

    public static final DeferredHolder<MapCodec<? extends BiomeSource>, MapCodec<? extends BiomeSource>>
            TERRAIN_BIOMES = BIOME_SOURCES.register("terrain", () -> TerrainBiomeSource.CODEC);

    public static final DeferredHolder<MapCodec<? extends ChunkGenerator>, MapCodec<? extends ChunkGenerator>>
            TERRAIN_CHUNK = CHUNK_GENERATORS.register("terrain", () -> TerrainChunkGenerator.CODEC);

    public static final DeferredRegister<WorldCarver<?>> CARVERS =
            DeferredRegister.create(Registries.CARVER, CircleOfCraftMod.MOD_ID);

    public static final DeferredHolder<WorldCarver<?>, WorldCarver<?>> CAVES =
            CARVERS.register("caves", () -> new LandCaveCarver(CaveCarverConfiguration.CODEC));

    private TerrainTypes() {}
}
