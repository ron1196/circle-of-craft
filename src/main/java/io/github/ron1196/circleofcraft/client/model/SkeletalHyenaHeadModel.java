package io.github.ron1196.circleofcraft.client.model;

import io.github.ron1196.circleofcraft.entity.hostile.SkeletalHyenaHeadEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import org.jetbrains.annotations.NotNull;

public class SkeletalHyenaHeadModel extends HierarchicalModel<SkeletalHyenaHeadEntity> {

    private final ModelPart root;

    public SkeletalHyenaHeadModel(ModelPart root) {
        this.root = root;
    }

    public static LayerDefinition createBodyLayer() {
        return HyenaModel.createGroundHeadLayer();
    }

    @Override
    public @NotNull ModelPart root() {
        return root;
    }

    @Override
    public void setupAnim(
            @NotNull SkeletalHyenaHeadEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        // Static head - no animation needed
    }
}
