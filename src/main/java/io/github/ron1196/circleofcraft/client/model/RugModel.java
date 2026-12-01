package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.ron1196.circleofcraft.entity.RugEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import org.jetbrains.annotations.NotNull;

/**
 * Scar and Zira as a rug. Head and mane stay full size, like the 1.7.10 rug. The body and legs are a
 * thin pelt of the same thickness and use the standing lion's texOffs, so scar.png and zira.png still fit.
 */
public class RugModel extends EntityModel<RugEntity> {

    private static final float DEG = (float) Math.PI / 180.0F;

    private final ModelPart root;
    private final ModelPart mane;

    public RugModel(ModelPart root) {
        this.root = root.getChild("root");
        this.mane = this.root.getChild("body").getChild("neck").getChild("mane");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();

        PartDefinition root =
                parts.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-5.0F, -3.0F, -11.0F, 10.0F, 3.0F, 24.0F, new CubeDeformation(0.0F)),
                PartPose.ZERO);
        PartDefinition tail = body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create()
                        .texOffs(72, 73)
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -1.5F, 13.0F, 1.5708F, 0.0F, 0.0F));
        tail.addOrReplaceChild(
                "tail2",
                CubeListBuilder.create()
                        .texOffs(80, 73)
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(80, 80)
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.3F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));

        PartDefinition neck = body.addOrReplaceChild(
                "neck",
                CubeListBuilder.create()
                        .texOffs(68, 19)
                        .addBox(-2.4F, -1.8F, -10.0F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
                        .texOffs(72, 66)
                        .addBox(-1.4F, -0.8F, -10.0F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.1F)),
                PartPose.offset(-0.1F, -5.7F, -12.0F));
        neck.addOrReplaceChild(
                "awake",
                CubeListBuilder.create()
                        .texOffs(0, 66)
                        .addBox(-5.0F, -25.0F, -22.0F, 10.0F, 10.0F, 8.0F, new CubeDeformation(0.02F)),
                PartPose.offset(0.1F, 18.2F, 15.0F));
        neck.addOrReplaceChild(
                "jaw",
                CubeListBuilder.create()
                        .texOffs(68, 26)
                        .addBox(-2.5F, 0.0F, -3.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                        .texOffs(68, 31)
                        .addBox(-1.5F, -1.0F, -3.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)),
                PartPose.offset(0.1F, 2.2F, -7.0F));
        PartDefinition ears =
                neck.addOrReplaceChild("ears", CubeListBuilder.create(), PartPose.offset(0.1F, -5.8F, -4.5F));
        ears.addOrReplaceChild(
                "leftEar",
                CubeListBuilder.create()
                        .texOffs(80, 31)
                        .addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(4.5F, -0.5F, 0.0F));
        ears.addOrReplaceChild(
                "rightEar",
                CubeListBuilder.create()
                        .texOffs(80, 31)
                        .mirror()
                        .addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(-4.5F, -0.5F, 0.0F));
        neck.addOrReplaceChild(
                "mane",
                CubeListBuilder.create()
                        .texOffs(0, 36)
                        .addBox(-7.9F, -9.8F, -5.0F, 16.0F, 16.0F, 14.0F, new CubeDeformation(0.0F))
                        .texOffs(60, 36)
                        .addBox(-7.9F, -9.8F, -5.0F, 16.0F, 16.0F, 14.0F, new CubeDeformation(0.5F))
                        .texOffs(36, 66)
                        .addBox(-4.9F, -5.8F, -8.5F, 10.0F, 10.0F, 8.0F, new CubeDeformation(0.5F)),
                PartPose.offset(0.0F, -1.0F, 1.0F));

        // Same leg cubes as the lion, rolled out flat. Half the thickness is below the floor so the
        // visible part matches the 3-unit body.
        root.addOrReplaceChild(
                "front_left",
                CubeListBuilder.create()
                        .texOffs(68, 0)
                        .addBox(-3.0F, 0.0F, -2.5F, 4.0F, 14.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-5.0F, 0.0F, -6.0F, -22.0F * DEG, 0.0F, 90.0F * DEG));
        root.addOrReplaceChild(
                "front_right",
                CubeListBuilder.create()
                        .texOffs(68, 0)
                        .mirror()
                        .addBox(-1.0F, 0.0F, -2.5F, 4.0F, 14.0F, 5.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offsetAndRotation(5.0F, 0.0F, -6.0F, -22.0F * DEG, 0.0F, -90.0F * DEG));
        root.addOrReplaceChild(
                "back_left",
                CubeListBuilder.create()
                        .texOffs(68, 0)
                        .addBox(-3.0F, 0.0F, -2.5F, 4.0F, 14.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-5.0F, 0.0F, 6.0F, 22.0F * DEG, 0.0F, 90.0F * DEG));
        root.addOrReplaceChild(
                "back_right",
                CubeListBuilder.create()
                        .texOffs(68, 0)
                        .mirror()
                        .addBox(-1.0F, 0.0F, -2.5F, 4.0F, 14.0F, 5.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offsetAndRotation(5.0F, 0.0F, 6.0F, 22.0F * DEG, 0.0F, -90.0F * DEG));

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(
            @NotNull RugEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.mane.visible = entity.getRugType() != RugEntity.TYPE_ZIRA;
    }

    @Override
    public void renderToBuffer(
            @NotNull PoseStack poseStack,
            @NotNull VertexConsumer buffer,
            int packedLight,
            int packedOverlay,
            float red,
            float green,
            float blue,
            float alpha) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
