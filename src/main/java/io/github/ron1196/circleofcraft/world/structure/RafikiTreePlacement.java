package io.github.ron1196.circleofcraft.world.structure;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.ron1196.circleofcraft.config.CircleOfCraftConfig;
import java.util.Optional;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacementType;
import org.jetbrains.annotations.NotNull;

/**
 * Placement for Rafiki's tree. Random spread matches the previous structure set. Origin mode only
 * accepts chunk 0, 0, the same rule as the fixed-chunk placement used to lock the tree to the
 * dimension origin.
 */
public class RafikiTreePlacement extends RandomSpreadStructurePlacement {

    public static final Codec<RafikiTreePlacement> CODEC = RecordCodecBuilder.<RafikiTreePlacement>mapCodec(
                    instance -> placementCodec(instance)
                            .and(instance.group(
                                    Codec.intRange(0, 4096).fieldOf("spacing").forGetter(RafikiTreePlacement::spacing),
                                    Codec.intRange(0, 4096)
                                            .fieldOf("separation")
                                            .forGetter(RafikiTreePlacement::separation),
                                    RandomSpreadType.CODEC
                                            .optionalFieldOf("spread_type", RandomSpreadType.LINEAR)
                                            .forGetter(RafikiTreePlacement::spreadType)))
                            .apply(instance, RafikiTreePlacement::new))
            .codec();

    public RafikiTreePlacement(
            Vec3i locateOffset,
            FrequencyReductionMethod frequencyReductionMethod,
            float frequency,
            int salt,
            Optional<ExclusionZone> exclusionZone,
            int spacing,
            int separation,
            RandomSpreadType spreadType) {
        super(locateOffset, frequencyReductionMethod, frequency, salt, exclusionZone, spacing, separation, spreadType);
    }

    @Override
    protected boolean isPlacementChunk(@NotNull ChunkGeneratorStructureState state, int chunkX, int chunkZ) {
        if (CircleOfCraftConfig.rafikiTreeAtOrigin()) {
            return chunkX == 0 && chunkZ == 0;
        }
        return super.isPlacementChunk(state, chunkX, chunkZ);
    }

    @Override
    public @NotNull StructurePlacementType<?> type() {
        return StructureTypes.RAFIKI_TREE_PLACEMENT.get();
    }
}
