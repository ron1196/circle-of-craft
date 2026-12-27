package io.github.ron1196.circleofcraft.world.feature;

import com.mojang.serialization.Codec;
import io.github.ron1196.circleofcraft.CircleOfCraftMod;
import io.github.ron1196.circleofcraft.registry.EntityTypes;
import io.github.ron1196.circleofcraft.world.structure.ModStructurePiece;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.NotNull;

/**
 * The Elephant Graveyard's raid site: a giant ribcage arching over a stepped pit, with a bone vault
 * at the bottom holding two chests and a skeletal hyena spawner.
 */
public class GiantRibcageFeature extends Feature<NoneFeatureConfiguration> {

    public static final ResourceKey<LootTable> LOOT_TABLE =
            ResourceKey.create(Registries.LOOT_TABLE, CircleOfCraftMod.id("chests/giant_ribcage"));
    public static final int PIT_DEPTH = 4;

    private static final int FLOOR_RADIUS = 12;
    private static final int SLOPE_RADIUS = 16;
    private static final int CLEARING_HEIGHT = 18;
    private static final int PIT_EDGE = 7;
    private static final int RIB_REACH = 9;
    private static final int RIB_SPACING = 6;
    private static final int RIB_HALF_WIDTH = 9;
    private static final int RIB_MIDDLE = 7;
    private static final int RIB_STEPS = 60;
    private static final double RIB_SWEEP = 2.8D;
    private static final double RIB_THICKNESS = 1.3D;
    private static final int SPINE_HEIGHT = 15;
    private static final int SPINE_REACH = 12;
    private static final double SPINE_THICKNESS = 1.5D;

    private static final short SPAWNER_WAVE = 1;
    private static final short SPAWNER_LIMIT = 3;

    private static final BlockState AIR = GraveyardShapes.AIR;
    private static final BlockState BONE = GraveyardShapes.BONE;

    public GiantRibcageFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos ground = context.origin();
        // Runs once per overlapping chunk, so the layout has to come from the position and not from
        // the per-chunk random.
        RandomSource layout = RandomSource.create(ground.asLong());
        Direction entrance = Direction.Plane.HORIZONTAL.getRandomDirection(layout);

        buildPit(level, ground);
        buildRibs(level, ground, entrance);
        buildSpine(level, ground, entrance);
        buildVault(level, ground.below(PIT_DEPTH), entrance.getOpposite(), context.random());
        spawnGuards(level, ground, entrance);
        return true;
    }

    private static void buildPit(WorldGenLevel level, BlockPos ground) {
        for (int x = -FLOOR_RADIUS; x <= FLOOR_RADIUS; x++) {
            for (int z = -FLOOR_RADIUS; z <= FLOOR_RADIUS; z++) {
                double radius = Math.hypot(x, z);
                if (radius <= FLOOR_RADIUS) {
                    int depth = Mth.clamp((int) (PIT_EDGE - radius), 0, PIT_DEPTH);
                    GraveyardShapes.fillColumn(
                            level, ground.offset(x, -depth, z), ground.getY() + CLEARING_HEIGHT, GraveyardShapes.FLOOR);
                }
            }
        }
        GraveyardShapes.blendIntoTerrain(level, ground, FLOOR_RADIUS, SLOPE_RADIUS);
    }

    private static void buildRibs(WorldGenLevel level, BlockPos ground, Direction entrance) {
        Direction right = entrance.getClockWise();
        for (int along = -RIB_REACH; along <= RIB_REACH; along += RIB_SPACING) {
            BlockPos arch = ground.relative(entrance, along);
            for (int step = 0; step <= RIB_STEPS; step++) {
                double angle = RIB_SWEEP * step / RIB_STEPS;
                double side = RIB_HALF_WIDTH * Math.sin(angle);
                double up = RIB_MIDDLE + (SPINE_HEIGHT - RIB_MIDDLE) * Math.cos(angle);
                for (int flank = -1; flank <= 1; flank += 2) {
                    GraveyardShapes.placeBall(
                            level,
                            arch,
                            flank * side * right.getStepX(),
                            up,
                            flank * side * right.getStepZ(),
                            RIB_THICKNESS,
                            BONE);
                }
            }
        }
    }

    private static void buildSpine(WorldGenLevel level, BlockPos ground, Direction entrance) {
        for (int along = -SPINE_REACH; along <= SPINE_REACH; along++) {
            BlockPos vertebra = ground.relative(entrance, along).above(SPINE_HEIGHT);
            GraveyardShapes.placeBall(level, vertebra, 0, 0, 0, SPINE_THICKNESS, BONE);
            if (along % RIB_SPACING != 0 && along % 2 == 0) {
                GraveyardShapes.place(level, vertebra.above(2), BONE);
            }
        }
    }

    private static void buildVault(WorldGenLevel level, BlockPos floor, Direction door, RandomSource random) {
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                boolean wall = Math.abs(x) == 2 || Math.abs(z) == 2;
                GraveyardShapes.place(level, floor.offset(x, 0, z), BONE);
                GraveyardShapes.place(level, floor.offset(x, 1, z), wall ? BONE : AIR);
                GraveyardShapes.place(level, floor.offset(x, 2, z), wall ? BONE : AIR);
                if (!wall) {
                    GraveyardShapes.place(level, floor.offset(x, 3, z), BONE);
                }
            }
        }
        GraveyardShapes.place(level, floor.relative(door, 2).above(1), AIR);
        GraveyardShapes.place(level, floor.relative(door, 2).above(2), AIR);

        Direction left = door.getCounterClockWise();
        FeatureHelper.placeLootChest(level, floor.above().relative(left), left.getOpposite(), LOOT_TABLE, random);
        FeatureHelper.placeLootChest(level, floor.above().relative(left.getOpposite()), left, LOOT_TABLE, random);

        placeSpawner(level, floor.above().relative(door.getOpposite()));
    }

    private static void placeSpawner(WorldGenLevel level, BlockPos pos) {
        GraveyardShapes.place(level, pos, Blocks.SPAWNER.defaultBlockState());
        if (ModStructurePiece.isInCurrentChunk(pos)
                && level.getBlockEntity(pos) instanceof SpawnerBlockEntity spawner) {
            spawner.setEntityId(EntityTypes.SKELETAL_HYENA.get(), level.getRandom());
            CompoundTag settings = spawner.saveWithoutMetadata(level.registryAccess());
            settings.putShort("SpawnCount", SPAWNER_WAVE);
            settings.putShort("MaxNearbyEntities", SPAWNER_LIMIT);
            spawner.loadWithComponents(settings, level.registryAccess());
        }
    }

    private static void spawnGuards(WorldGenLevel level, BlockPos ground, Direction entrance) {
        BlockPos post = ground.above().relative(entrance, PIT_EDGE + 1);
        Direction side = entrance.getClockWise();
        spawnGuard(level, EntityTypes.SHENZI.get(), post);
        spawnGuard(level, EntityTypes.BANZAI.get(), post.relative(side, 2));
        spawnGuard(level, EntityTypes.ED.get(), post.relative(side, -2));
    }

    private static void spawnGuard(WorldGenLevel level, EntityType<? extends Mob> type, BlockPos pos) {
        FeatureHelper.spawnEntity(level, type, pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D);
    }
}
