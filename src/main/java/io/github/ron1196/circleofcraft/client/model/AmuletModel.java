package io.github.ron1196.circleofcraft.client.model;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.LivingEntity;

/**
 * Worn Animalspeak Amulet. A thin string lies over each shoulder and hangs to the medallion.
 * The two sides meet only across the back.
 */
public class AmuletModel extends HumanoidModel<LivingEntity> {

    public AmuletModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        PartDefinition root = mesh.getRoot();
        PartDefinition body =
                root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
        root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-5.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(5.0F, 2.0F, 0.0F));
        root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-1.9F, 12.0F, 0.0F));
        root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(1.9F, 12.0F, 0.0F));

        CubeListBuilder pendant = CubeListBuilder.create().texOffs(0, 0);
        // Left string: over the shoulder, then down to the medallion.
        cord(pendant, -4.30F, -0.06F, -2.48F, -4.48F, -0.40F, -0.4F);
        cord(pendant, -4.48F, -0.40F, -0.4F, -4.30F, 0.0F, 2.32F);
        cord(pendant, -4.30F, -0.06F, -2.48F, -1.25F, 3.12F, -3.50F);
        // Right string.
        cord(pendant, 4.14F, -0.06F, -2.48F, 4.32F, -0.40F, -0.4F);
        cord(pendant, 4.32F, -0.40F, -0.4F, 4.14F, 0.0F, 2.32F);
        cord(pendant, 4.14F, -0.06F, -2.48F, 1.09F, 3.12F, -3.50F);
        // Thin string across the back of the neck. Nothing crosses the chest.
        pendant.addBox(-4.30F, 0.0F, 2.32F, 8.60F, 0.16F, 0.16F);
        pendant.texOffs(0, 4)
                .addBox(-2.0F, 3.2F, -3.45F, 4.0F, 4.0F, 0.7F)
                .texOffs(16, 4)
                .addBox(-1.0F, 4.1F, -3.85F, 2.0F, 2.0F, 0.55F)
                .texOffs(24, 4)
                .addBox(-1.7F, 7.15F, -3.35F, 1.0F, 2.0F, 0.55F)
                .texOffs(28, 4)
                .addBox(-0.5F, 7.15F, -3.42F, 1.0F, 3.0F, 0.55F)
                .texOffs(36, 4)
                .addBox(0.7F, 7.15F, -3.35F, 1.0F, 2.0F, 0.55F);
        body.addOrReplaceChild("pendant", pendant, PartPose.ZERO);
        return LayerDefinition.create(mesh, 64, 32);
    }

    /** A thin string of tiny cubes between two points. */
    private static void cord(CubeListBuilder builder, float x0, float y0, float z0, float x1, float y1, float z1) {
        float dx = x1 - x0;
        float dy = y1 - y0;
        float dz = z1 - z0;
        float length = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
        int steps = Math.max(1, Math.round(length / 0.14F));
        for (int i = 0; i <= steps; i++) {
            float t = i / (float) steps;
            builder.addBox(x0 + dx * t, y0 + dy * t, z0 + dz * t, 0.16F, 0.16F, 0.16F);
        }
    }
}
