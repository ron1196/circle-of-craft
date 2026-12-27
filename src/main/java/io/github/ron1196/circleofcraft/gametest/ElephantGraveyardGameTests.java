package io.github.ron1196.circleofcraft.gametest;

import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.entity.hostile.HyenaEntity;
import io.github.ron1196.circleofcraft.event.CommonEvents;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.registry.Features;
import io.github.ron1196.circleofcraft.registry.ModBlockTags;
import io.github.ron1196.circleofcraft.world.dimension.Dimensions;
import io.github.ron1196.circleofcraft.world.feature.ElephantSkeletonFeature;
import io.github.ron1196.circleofcraft.world.feature.GiantRibcageFeature;
import io.github.ron1196.circleofcraft.world.terrain.TerrainBiomeSource;
import io.github.ron1196.circleofcraft.world.terrain.TerrainBiomes;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(CircleOfCraftMod.MOD_ID)
@PrefixGameTestTemplate(false)
public class ElephantGraveyardGameTests {

    // The landmarks are wider than the test arena, so they are built well away from the other tests.
    private static final int GIANT_RIBCAGE_OFFSET = 2000;
    private static final int SKELETON_OFFSET = 3000;
    private static final int SKULL_OFFSET = 4000;
    private static final int PLATFORM_Y = 200;

    @GameTest(batch = "elephant_graveyard", template = "empty")
    public void giantRibcageHasGuardedVault(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos ground = flatGround(helper, GIANT_RIBCAGE_OFFSET).below();
        Features.GIANT_RIBCAGE.get().place(context(level, ground, 1L));

        BlockPos vault = ground.below(GiantRibcageFeature.PIT_DEPTH);
        helper.assertTrue(count(level, vault, 2, Blocks.CHEST) == 2, "The vault should hold two chests");
        helper.assertTrue(count(level, vault, 2, Blocks.SPAWNER) == 1, "The vault should hold one spawner");
        BlockPos spawner = BlockPos.betweenClosedStream(vault.offset(-2, 0, -2), vault.offset(2, 3, 2))
                .filter(pos -> level.getBlockState(pos).is(Blocks.SPAWNER))
                .map(BlockPos::immutable)
                .findFirst()
                .orElseThrow();
        helper.assertTrue(
                level.getBlockEntity(spawner)
                                .saveWithoutMetadata(level.registryAccess())
                                .getShort("MaxNearbyEntities")
                        == 3,
                "The vault's spawner should stop at three hyenas");

        AABB area = new AABB(ground).inflate(16);
        for (var type : List.of(EntityTypes.SHENZI, EntityTypes.BANZAI, EntityTypes.ED)) {
            List<HyenaEntity> guards = level.getEntities(type.get(), area, guard -> true);
            helper.assertTrue(guards.size() == 1, "Expected one " + type.getId() + " but found " + guards.size());
            HyenaEntity guard = guards.get(0);
            helper.assertTrue(guard.isPersistenceRequired(), type.getId() + " should not despawn");
            helper.assertTrue(
                    guard.getAttributeValue(Attributes.MAX_HEALTH) == 40.0, type.getId() + " should be tougher");
            guard.discard();
        }
        helper.succeed();
    }

    @GameTest(batch = "elephant_graveyard", template = "empty")
    public void giantSkullIsAnEnterableDen(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos ground = flatGround(helper, SKULL_OFFSET).below();
        Features.GIANT_ELEPHANT_SKULL.get().place(context(level, ground, 1L));

        helper.assertTrue(count(level, ground, 9, Blocks.CHEST) == 2, "The den should hold two chests");
        List<HyenaEntity> residents =
                level.getEntities(EntityTypes.HYENA.get(), new AABB(ground).inflate(12), hyena -> true);
        helper.assertTrue(residents.size() == 2, "Expected two hyenas in the den but found " + residents.size());
        residents.forEach(HyenaEntity::discard);
        long entrances = Direction.Plane.HORIZONTAL.stream()
                .filter(side -> IntStream.rangeClosed(0, 14)
                        .allMatch(step -> level.isEmptyBlock(ground.above().relative(side, step))
                                && level.isEmptyBlock(ground.above(2).relative(side, step))))
                .count();
        helper.assertTrue(entrances == 1, "The skull should have one walkable entrance but had " + entrances);
        helper.succeed();
    }

    @GameTest(batch = "elephant_graveyard", template = "empty")
    public void skeletonIsMostlyBoneWithTwoTusks(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        BlockPos origin = flatGround(helper, SKELETON_OFFSET);
        helper.assertTrue(
                Features.ELEPHANT_SKELETON.get().place(context(level, origin, 3L)),
                "A skeleton should fit on flat ground");
        helper.assertTrue(count(level, origin, 15, Blocks.BONE_BLOCK) > 100, "The skeleton should be made of bone");
        helper.assertTrue(count(level, origin, 15, Blocks.SMOOTH_QUARTZ) >= 10, "The skull should have tusks");
        helper.succeed();
    }

    @GameTest(batch = "elephant_graveyard", template = "empty")
    public void worldsSavedWithoutTheGraveyardLoadAndNeverGenerateIt(GameTestHelper helper) {
        var biomes = helper.getLevel().registryAccess().registryOrThrow(Registries.BIOME);
        List<Holder<Biome>> savedBiomes = biomes.holders()
                .filter(biome -> biome.key().location().getNamespace().equals(CircleOfCraftMod.MOD_ID))
                .filter(biome -> !biome.is(CommonEvents.ELEPHANT_GRAVEYARD))
                .<Holder<Biome>>map(biome -> biome)
                .toList();
        int[] ids = new TerrainBiomeSource("pride_lands", savedBiomes).sampleIds(-1024, -1024, 2048, 2048);
        helper.assertTrue(
                Arrays.stream(ids).noneMatch(id -> id == TerrainBiomes.ELEPHANT_GRAVEYARD),
                "A world without the graveyard biome should not get its ground");
        helper.succeed();
    }

    @GameTest(batch = "elephant_graveyard", template = "empty")
    public void graveyardChestsRollLoot(GameTestHelper helper) {
        for (ResourceKey<LootTable> id : List.of(GiantRibcageFeature.LOOT_TABLE, ElephantSkeletonFeature.LOOT_TABLE)) {
            LootParams params = new LootParams.Builder(helper.getLevel())
                    .withParameter(LootContextParams.ORIGIN, Vec3.ZERO)
                    .create(LootContextParamSets.CHEST);
            int stacks = helper.getLevel()
                    .getServer()
                    .reloadableRegistries()
                    .getLootTable(id)
                    .getRandomItems(params)
                    .size();
            helper.assertTrue(stacks >= 3, id.location() + " rolled only " + stacks + " stacks");
        }
        helper.succeed();
    }

    @GameTest(batch = "elephant_graveyard", template = "empty", timeoutTicks = 400)
    public void generatedGraveyardIsAshenAndDangerousByDay(GameTestHelper helper) {
        ServerLevel prideLands = helper.getLevel().getServer().getLevel(Dimensions.PRIDE_LANDS_LEVEL);
        helper.assertTrue(prideLands != null, "The Pride Lands should be loaded");
        var found = prideLands.findClosestBiome3d(
                biome -> biome.is(CommonEvents.ELEPHANT_GRAVEYARD), BlockPos.ZERO, 6400, 32, 64);
        helper.assertTrue(found != null, "A graveyard should exist within 6400 blocks");

        // The nearest graveyard block can sit on a thin edge, so judge the share of ground around it.
        ChunkPos chunk = new ChunkPos(found.getFirst());
        int graveyardColumns = 0;
        int ashenColumns = 0;
        for (int x = chunk.getMinBlockX() - 16; x <= chunk.getMaxBlockX() + 16; x++) {
            for (int z = chunk.getMinBlockZ() - 16; z <= chunk.getMaxBlockZ() + 16; z++) {
                prideLands.getChunk(x >> 4, z >> 4);
                BlockPos pos = prideLands.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, new BlockPos(x, 0, z));
                if (!prideLands.isEmptyBlock(pos) || !prideLands.getBiome(pos).is(CommonEvents.ELEPHANT_GRAVEYARD)) {
                    continue;
                }
                graveyardColumns++;
                if (!prideLands.getBlockState(pos.below()).is(ModBlockTags.GRAVEYARD_GROUND)) {
                    continue;
                }
                ashenColumns++;
                helper.assertTrue(
                        CommonEvents.checkHyenaSpawnRules(
                                EntityTypes.HYENA.get(), prideLands, MobSpawnType.NATURAL, pos, prideLands.getRandom()),
                        "Hyenas should be able to spawn in the open at " + pos);
            }
        }
        helper.assertTrue(
                ashenColumns * 2 > graveyardColumns,
                "Only " + ashenColumns + " of " + graveyardColumns + " columns had graveyard ground");
        helper.succeed();
    }

    /** Lays a graveyard floor high above the other tests and returns the first air block over its centre. */
    private static BlockPos flatGround(GameTestHelper helper, int offset) {
        BlockPos center =
                helper.absolutePos(BlockPos.ZERO).offset(offset, 0, offset).atY(PLATFORM_Y);
        BlockPos.betweenClosed(center.offset(-16, 0, -16), center.offset(16, 0, 16))
                .forEach(pos -> helper.getLevel().setBlock(pos, Blocks.TUFF.defaultBlockState(), 2));
        return center.above();
    }

    private static FeaturePlaceContext<NoneFeatureConfiguration> context(ServerLevel level, BlockPos pos, long seed) {
        return new FeaturePlaceContext<>(
                Optional.empty(),
                level,
                level.getChunkSource().getGenerator(),
                RandomSource.create(seed),
                pos,
                NoneFeatureConfiguration.INSTANCE);
    }

    private static long count(ServerLevel level, BlockPos center, int radius, Block block) {
        return BlockPos.betweenClosedStream(center.offset(-radius, -3, -radius), center.offset(radius, 12, radius))
                .filter(pos -> level.getBlockState(pos).is(block))
                .count();
    }
}
