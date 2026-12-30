package io.github.ron1196.circleofcraft.event;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.animal.*;
import io.github.ron1196.circleofcraft.entity.hostile.*;
import io.github.ron1196.circleofcraft.entity.npc.*;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.world.terrain.PrideRockLandmark;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

@EventBusSubscriber(modid = CircleOfCraftMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class CommonEvents {

    private static final int WATER_SEARCH_RADIUS = 6;
    private static final int FLAMINGO_WATER_SEARCH_RADIUS = 8;
    private static final int DIKDIK_MIN_LIGHT = 8;
    private static final int VULTURE_MIN_Y = 60;
    public static final ResourceKey<Biome> ELEPHANT_GRAVEYARD =
            ResourceKey.create(Registries.BIOME, CircleOfCraftMod.id("elephant_graveyard"));
    public static final ResourceKey<Biome> PRIDE_ROCK =
            ResourceKey.create(Registries.BIOME, CircleOfCraftMod.id("pride_rock"));

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        registerAnimalAttributes(event);
        registerHostileAttributes(event);
        registerNpcAttributes(event);
    }

    private static void registerAnimalAttributes(EntityAttributeCreationEvent event) {
        event.put(EntityTypes.LION.get(), LionEntity.createAttributes().build());
        event.put(EntityTypes.ZEBRA.get(), ZebraEntity.createAttributes().build());
        event.put(EntityTypes.GIRAFFE.get(), GiraffeEntity.createAttributes().build());
        event.put(EntityTypes.RHINO.get(), RhinoEntity.createAttributes().build());
        event.put(EntityTypes.GEMSBOK.get(), GemsbokEntity.createAttributes().build());
        event.put(
                EntityTypes.WILDEBEEST.get(),
                WildebeestEntity.createAttributes().build());
        event.put(EntityTypes.HIPPO.get(), HippoEntity.createAttributes().build());
        event.put(EntityTypes.OSTRICH.get(), OstrichEntity.createAttributes().build());
        event.put(EntityTypes.ELEPHANT.get(), ElephantEntity.createAttributes().build());
        event.put(EntityTypes.DIKDIK.get(), DikDikEntity.createAttributes().build());
        event.put(EntityTypes.FLAMINGO.get(), FlamingoEntity.createAttributes().build());
        event.put(EntityTypes.ZAZU.get(), ZazuEntity.createAttributes().build());
        event.put(EntityTypes.MEERKAT.get(), MeerkatEntity.createAttributes().build());
        event.put(EntityTypes.TOUCAN.get(), ToucanEntity.createAttributes().build());
        event.put(EntityTypes.WARTHOG.get(), WarthogEntity.createAttributes().build());
        event.put(EntityTypes.BUG.get(), BugEntity.createAttributes().build());
    }

    private static void registerHostileAttributes(EntityAttributeCreationEvent event) {
        event.put(EntityTypes.HYENA.get(), HyenaEntity.createAttributes().build());
        event.put(EntityTypes.SHENZI.get(), HyenaEntity.createTrioAttributes().build());
        event.put(EntityTypes.BANZAI.get(), HyenaEntity.createTrioAttributes().build());
        event.put(EntityTypes.ED.get(), HyenaEntity.createTrioAttributes().build());
        event.put(
                EntityTypes.SKELETAL_HYENA.get(),
                SkeletalHyenaEntity.createAttributes().build());
        event.put(
                EntityTypes.SKELETAL_HYENA_HEAD.get(),
                SkeletalHyenaHeadEntity.createAttributes().build());
        event.put(
                EntityTypes.OUTLANDER.get(), OutlanderEntity.createAttributes().build());
        event.put(EntityTypes.VULTURE.get(), VultureEntity.createAttributes().build());
        event.put(
                EntityTypes.CROCODILE.get(), CrocodileEntity.createAttributes().build());
        event.put(EntityTypes.TERMITE.get(), TermiteEntity.createAttributes().build());
        event.put(
                EntityTypes.TERMITE_QUEEN.get(),
                TermiteQueenEntity.createAttributes().build());
    }

    private static void registerNpcAttributes(EntityAttributeCreationEvent event) {
        event.put(EntityTypes.RAFIKI.get(), RafikiEntity.createAttributes().build());
        event.put(EntityTypes.SIMBA.get(), SimbaEntity.createAttributes().build());
        event.put(EntityTypes.MUFASA.get(), MufasaEntity.createAttributes().build());
        event.put(EntityTypes.SARABI.get(), SarabiEntity.createAttributes().build());
        event.put(EntityTypes.TIMON.get(), TimonEntity.createAttributes().build());
        event.put(EntityTypes.PUMBAA.get(), PumbaaEntity.createAttributes().build());
        event.put(EntityTypes.SCAR.get(), ScarEntity.createAttributes().build());
        event.put(EntityTypes.ZIRA.get(), ZiraEntity.createAttributes().build());
        event.put(
                EntityTypes.TICKET_LION.get(),
                TicketLionEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        registerPassiveSpawns(event);
        registerHostileSpawns(event);
    }

    private static void registerPassiveSpawns(RegisterSpawnPlacementsEvent event) {
        // Standard ground animals
        var groundAnimals = List.of(
                EntityTypes.LION,
                EntityTypes.ZEBRA,
                EntityTypes.GIRAFFE,
                EntityTypes.RHINO,
                EntityTypes.GEMSBOK,
                EntityTypes.WILDEBEEST,
                EntityTypes.OSTRICH,
                EntityTypes.ELEPHANT,
                EntityTypes.ZAZU,
                EntityTypes.MEERKAT,
                EntityTypes.TOUCAN,
                EntityTypes.WARTHOG);

        for (var type : groundAnimals) {
            event.register(
                    type.get(),
                    SpawnPlacementTypes.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    Animal::checkAnimalSpawnRules,
                    RegisterSpawnPlacementsEvent.Operation.AND);
        }

        // Hippos can spawn in sunlit water and on grass along the banks.
        event.register(
                EntityTypes.HIPPO.get(),
                SpawnPlacementTypes.NO_RESTRICTIONS,
                Heightmap.Types.OCEAN_FLOOR,
                HippoEntity::checkHippoSpawnRules,
                RegisterSpawnPlacementsEvent.Operation.AND);

        // DikDik — grass/sand only, light > 8 (old mod: cave creature list)
        event.register(
                EntityTypes.DIKDIK.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, level, spawnType, pos, random) ->
                        Animal.checkAnimalSpawnRules(type, level, spawnType, pos, random)
                                && level.getRawBrightness(pos, 0) > DIKDIK_MIN_LIGHT
                                && isGrassOrSand(level, pos.below()),
                RegisterSpawnPlacementsEvent.Operation.AND);

        // Flamingo — Upendi only, needs water nearby (old mod: water check in 17x17x17)
        event.register(
                EntityTypes.FLAMINGO.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, level, spawnType, pos, random) ->
                        Animal.checkAnimalSpawnRules(type, level, spawnType, pos, random)
                                && hasWaterNearby(level, pos, FLAMINGO_WATER_SEARCH_RADIUS),
                RegisterSpawnPlacementsEvent.Operation.AND);

        // Bug is not a natural spawn (only from BugTrap)
    }

    private static void registerHostileSpawns(RegisterSpawnPlacementsEvent event) {
        var prideLandsHostiles = List.of(EntityTypes.HYENA, EntityTypes.SKELETAL_HYENA);

        for (var type : prideLandsHostiles) {
            event.register(
                    type.get(),
                    SpawnPlacementTypes.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    CommonEvents::checkHyenaSpawnRules,
                    RegisterSpawnPlacementsEvent.Operation.AND);
        }

        // Crocodile — must be near water
        event.register(
                EntityTypes.CROCODILE.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, level, spawnType, pos, random) ->
                        Monster.checkMonsterSpawnRules(type, level, spawnType, pos, random)
                                && hasWaterNearby(level, pos, WATER_SEARCH_RADIUS),
                RegisterSpawnPlacementsEvent.Operation.AND);

        // Outlands ground hostiles
        var outlandsHostiles = List.of(EntityTypes.OUTLANDER);

        for (var type : outlandsHostiles) {
            event.register(
                    type.get(),
                    SpawnPlacementTypes.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    Monster::checkMonsterSpawnRules,
                    RegisterSpawnPlacementsEvent.Operation.AND);
        }

        // Vulture — Outlands, prefers high altitude (Y >= 60)
        event.register(
                EntityTypes.VULTURE.get(),
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                (type, level, spawnType, pos, random) ->
                        Monster.checkMonsterSpawnRules(type, level, spawnType, pos, random)
                                && (pos.getY() >= VULTURE_MIN_Y || random.nextInt(3) == 0),
                RegisterSpawnPlacementsEvent.Operation.AND);
    }

    /**
     * Hyenas own the Elephant Graveyard (daylight is no protection there), while Pride Rock's
     * royal den and promontory terrace are a safe sanctuary against natural monster spawns.
     */
    public static boolean checkHyenaSpawnRules(
            EntityType<? extends Monster> type,
            ServerLevelAccessor level,
            MobSpawnType spawnType,
            BlockPos pos,
            RandomSource random) {
        if (spawnType == MobSpawnType.NATURAL
                && level.getBiome(pos).is(PRIDE_ROCK)
                && PrideRockLandmark.isInsideSanctuary(pos.getX(), pos.getY(), pos.getZ())) {
            return false;
        }
        return level.getBiome(pos).is(ELEPHANT_GRAVEYARD)
                ? Monster.checkAnyLightMonsterSpawnRules(type, level, spawnType, pos, random)
                : Monster.checkMonsterSpawnRules(type, level, spawnType, pos, random);
    }

    private static boolean hasWaterNearby(ServerLevelAccessor level, BlockPos pos, int radius) {
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                // During worldgen `level` is a WorldGenRegion; reading a fluid in a chunk outside
                // the region throws. Skip columns whose chunk isn't available.
                if (!level.hasChunk((pos.getX() + dx) >> 4, (pos.getZ() + dz) >> 4)) {
                    continue;
                }
                for (int dy = -radius; dy <= radius; dy++) {
                    cursor.set(pos.getX() + dx, pos.getY() + dy, pos.getZ() + dz);
                    if (level.getFluidState(cursor).is(net.minecraft.tags.FluidTags.WATER)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static boolean isGrassOrSand(LevelReader level, BlockPos pos) {
        return level.getBlockState(pos).is(BlockTags.DIRT)
                || level.getBlockState(pos).is(BlockTags.SAND);
    }
}
