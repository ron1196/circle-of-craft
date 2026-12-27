package io.github.ron1196.circleofcraft.world.feature;

import com.mojang.serialization.Codec;
import io.github.ron1196.circleofcraft.registry.ModBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import org.jetbrains.annotations.NotNull;

/** Loose bones: a few lying flat, some standing up out of the ground. */
public class BonePileFeature extends Feature<NoneFeatureConfiguration> {

    private static final int RADIUS = 3;

    public BonePileFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(@NotNull FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        boolean placed = false;
        int bones = 3 + random.nextInt(4);
        for (int i = 0; i < bones; i++) {
            BlockPos column = context.origin()
                    .offset(random.nextInt(RADIUS * 2 + 1) - RADIUS, 0, random.nextInt(RADIUS * 2 + 1) - RADIUS);
            BlockPos pos = level.getHeightmapPos(Heightmap.Types.OCEAN_FLOOR, column);
            if (!level.isEmptyBlock(pos) || !level.getBlockState(pos.below()).is(ModBlockTags.GRAVEYARD_GROUND)) {
                continue;
            }
            boolean standing = random.nextInt(3) == 0;
            Direction.Axis axis = standing
                    ? Direction.Axis.Y
                    : Direction.Plane.HORIZONTAL.getRandomDirection(random).getAxis();
            BlockState bone = Blocks.BONE_BLOCK.defaultBlockState().setValue(RotatedPillarBlock.AXIS, axis);
            int height = standing ? 2 + random.nextInt(2) : 1;
            for (int y = 0; y < height; y++) {
                level.setBlock(pos.above(y), bone, 2);
            }
            placed = true;
        }
        return placed;
    }
}
