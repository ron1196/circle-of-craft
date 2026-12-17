package io.github.ron1196.circleofcraft.world.terrain;

import com.mojang.serialization.Codec;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.carver.CaveCarverConfiguration;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class TerrainTypes {

    public static final DeferredRegister<Codec<? extends BiomeSource>> BIOME_SOURCES =
            DeferredRegister.create(Registries.BIOME_SOURCE, CircleOfCraftMod.MOD_ID);

    public static final DeferredRegister<Codec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(Registries.CHUNK_GENERATOR, CircleOfCraftMod.MOD_ID);

<<<<<<< HEAD
    public static final RegistryObject<Codec<? extends BiomeSource>> CLASSIC_BIOMES =
            BIOME_SOURCES.register("classic", () -> ClassicBiomeSource.CODEC);

    public static final RegistryObject<Codec<? extends ChunkGenerator>> CLASSIC_CHUNK =
            CHUNK_GENERATORS.register("classic", () -> ClassicChunkGenerator.CODEC);
=======
    public static final RegistryObject<Codec<? extends BiomeSource>> TERRAIN_BIOMES =
            BIOME_SOURCES.register("terrain", () -> TerrainBiomeSource.CODEC);

    public static final RegistryObject<Codec<? extends ChunkGenerator>> TERRAIN_CHUNK =
            CHUNK_GENERATORS.register("terrain", () -> TerrainChunkGenerator.CODEC);
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a

    public static final DeferredRegister<WorldCarver<?>> CARVERS =
            DeferredRegister.create(ForgeRegistries.WORLD_CARVERS, CircleOfCraftMod.MOD_ID);

    public static final RegistryObject<WorldCarver<?>> CAVES =
            CARVERS.register("caves", () -> new LandCaveCarver(CaveCarverConfiguration.CODEC));

    private TerrainTypes() {}
}
