package io.github.ron1196.circleofcraft.world.structure;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;

/**
 * Structure placement that only accepts chunk 0, 0. Used so a landmark is always built on the
 * dimension origin instead of being scattered by a random spread.
 */
public class FixedChunkPlacement extends StructurePlacement {

    public static final Codec<FixedChunkPlacement> CODEC =
            RecordCodecBuilder.create(instance -> placementCodec(instance).apply(instance, FixedChunkPlacement::new));

    public FixedChunkPlacement(
            Vec3i locateOffset,
            FrequencyReductionMethod frequencyReductionMethod,
            float frequency,
            int salt,
            Optional<ExclusionZone> exclusionZone) {
        super(locateOffset, frequencyReductionMethod, frequency, salt, exclusionZone);
    }

    @Override
    protected boolean isPlacementChunk(ChunkGeneratorStructureState state, int chunkX, int chunkZ) {
        return chunkX == 0 && chunkZ == 0;
    }

    @Override
    public StructurePlacementType<?> type() {
        return StructureTypes.FIXED_CHUNK.get();
    }
}
