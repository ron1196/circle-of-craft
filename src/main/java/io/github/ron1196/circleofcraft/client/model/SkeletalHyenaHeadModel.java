package io.github.ron1196.circleofcraft.client.model;

import io.github.ron1196.circleofcraft.entity.hostile.SkeletalHyenaHeadEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class SkeletalHyenaHeadModel extends HierarchicalModel<SkeletalHyenaHeadEntity> {
    private final HyenaHeadParts parts;

    public SkeletalHyenaHeadModel(ModelPart root) {
        parts = new HyenaHeadParts(root);
    }

    @Override
    public @NotNull ModelPart root() {
        return parts.head;
    }

    @Override
    public void setupAnim(
            SkeletalHyenaHeadEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        float phase = ageInTicks + (entity.getId() & 31);
        float velocity = (float) entity.getDeltaMovement().y;
        float open = entity.onGround()
                ? 0.05F * (1F + Mth.sin(phase * 0.4F))
                : 0.52F * Mth.clamp((velocity + 0.36F) / 0.45F, 0F, 1F);
        float bite = entity.getAttackAnim(Mth.clamp(ageInTicks - entity.tickCount, 0F, 1F));
        if (bite > 0) open = 0.57F * Mth.sin(bite * Mth.PI);
        float pitch = entity.onGround() ? 0F : Mth.clamp(-velocity * 0.48F, -0.2F, 0.2F);
        parts.pose(24, 0.76F, open, pitch, Mth.clamp(netHeadYaw, -30, 30) * Mth.DEG_TO_RAD);
    }
}
