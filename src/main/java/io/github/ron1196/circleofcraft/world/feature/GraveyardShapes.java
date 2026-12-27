package io.github.ron1196.circleofcraft.world.feature;

import io.github.ron1196.circleofcraft.world.structure.ModStructurePiece;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

/** Building blocks shared by the Elephant Graveyard's landmarks. */
final class GraveyardShapes {

    static final BlockState AIR = Blocks.AIR.defaultBlockState();
    static final BlockState BONE = Blocks.BONE_BLOCK.defaultBlockState();
    static final BlockState IVORY = Blocks.SMOOTH_QUARTZ.defaultBlockState();
    static final BlockState GRAVEL = Blocks.GRAVEL.defaultBlockState();
    // Not in the graveyard_ground tag, which keeps loose bones, dead trees and skeletons off landmark floors.
    static final BlockState FLOOR = Blocks.SMOOTH_BASALT.defaultBlockState();

    private static final BlockState ROCK = Blocks.TUFF.defaultBlockState();
    private static final int FOUNDATION_DEPTH = 8;

    private GraveyardShapes() {}

    static void place(WorldGenLevel level, BlockPos pos, BlockState state) {
        FeatureHelper.placeBlock(level, pos.getX(), pos.getY(), pos.getZ(), state);
    }

    /** Places the surface block on a rock foundation and clears everything above it up to the given height. */
    static void fillColumn(WorldGenLevel level, BlockPos top, int clearToY, BlockState surface) {
        place(level, top, surface);
        for (int depth = 1; depth <= FOUNDATION_DEPTH; depth++) {
            place(level, top.below(depth), ROCK);
        }
        for (int y = top.getY() + 1; y <= clearToY; y++) {
            place(level, top.atY(y), AIR);
        }
    }

    /** Slopes the ring between the two radii from the landmark's floor to the natural ground. */
    static void blendIntoTerrain(WorldGenLevel level, BlockPos ground, int innerRadius, int outerRadius) {
        for (int x = -outerRadius; x <= outerRadius; x++) {
            for (int z = -outerRadius; z <= outerRadius; z++) {
                double radius = Math.hypot(x, z);
                BlockPos column = ground.offset(x, 0, z);
                if (radius <= innerRadius || radius > outerRadius || !ModStructurePiece.isInCurrentChunk(column)) {
                    continue;
                }
                int natural = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, column.getX(), column.getZ()) - 1;
                double outward = (radius - innerRadius) / (outerRadius - innerRadius);
                int top = (int) Math.round(Mth.lerp(outward, column.getY(), natural));
                fillColumn(level, column.atY(top), Math.max(natural, top), GRAVEL);
            }
        }
    }

    /** Fills every block whose centre lies within the given radius, so a swept curve stays connected. */
    static void placeBall(
            WorldGenLevel level, BlockPos origin, double x, double y, double z, double radius, BlockState state) {
        for (int bx = Mth.ceil(x - radius); bx <= Mth.floor(x + radius); bx++) {
            for (int by = Mth.ceil(y - radius); by <= Mth.floor(y + radius); by++) {
                for (int bz = Mth.ceil(z - radius); bz <= Mth.floor(z + radius); bz++) {
                    if (Mth.lengthSquared(bx - x, by - y, bz - z) <= radius * radius) {
                        place(level, origin.offset(bx, by, bz), state);
                    }
                }
            }
        }
    }
}
