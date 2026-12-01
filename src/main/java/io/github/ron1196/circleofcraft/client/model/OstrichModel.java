package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.ron1196.circleofcraft.entity.animal.OstrichEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class OstrichModel extends HierarchicalModel<OstrichEntity> {

    private final ModelPart root;
    private final ModelPart skull;

    public OstrichModel(ModelPart root) {
        this.root = root.getChild("root");
        this.skull = this.root.getChild("body").getChild("skull");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();
        PartDefinition root =
                parts.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, -2.0F));
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-5.0F, -6.5F, -8.0F, 10.0F, 13.0F, 16.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -21.5F, 2.0F));
        body.addOrReplaceChild(
                "skull",
                CubeListBuilder.create()
                        .texOffs(1, 75)
                        .addBox(-0.5F, -17.0F, -3.0F, 3.0F, 20.0F, 3.0F, new CubeDeformation(0.0F))
                        .texOffs(14, 74)
                        .addBox(-0.5F, -16.0F, -7.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-1.0F, -2.5F, -8.0F));
        body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create()
                        .texOffs(2, 32)
                        .addBox(-3.0F, -4.0F, -1.0F, 6.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                        .texOffs(17, 49)
                        .addBox(-3.0F, -4.0F, 7.0F, 6.0F, 8.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -4.5F, 5.0F));
        body.addOrReplaceChild(
                "leftWing",
                CubeListBuilder.create()
                        .texOffs(35, 32)
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 10.0F, new CubeDeformation(0.0F))
                        .texOffs(60, 39)
                        .addBox(-1.0F, 0.0F, 9.0F, 2.0F, 8.0F, 3.0F, new CubeDeformation(0.01F)),
                PartPose.offset(6.0F, -0.5F, -2.0F));
        body.addOrReplaceChild(
                "rightWing",
                CubeListBuilder.create()
                        .texOffs(35, 32)
                        .mirror()
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 10.0F, new CubeDeformation(0.0F))
                        .mirror(false)
                        .texOffs(60, 39)
                        .mirror()
                        .addBox(-1.0F, 0.0F, 9.0F, 2.0F, 8.0F, 3.0F, new CubeDeformation(0.01F))
                        .mirror(false),
                PartPose.offset(-6.0F, -0.5F, -2.0F));
        PartDefinition legs =
                root.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(2.75F, -14.5F, 3.0F));
        PartDefinition leftLeg = legs.addOrReplaceChild(
                "leftLeg",
                CubeListBuilder.create()
                        .texOffs(54, 20)
                        .mirror()
                        .addBox(-1.0F, -0.5F, -1.0F, 2.0F, 15.0F, 3.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.ZERO);
        leftLeg.addOrReplaceChild(
                "leftFoot",
                CubeListBuilder.create()
                        .texOffs(64, 20)
                        .mirror()
                        .addBox(-2.0F, -0.5F, -4.5F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.02F))
                        .mirror(false),
                PartPose.offset(0.0F, 14.0F, 0.5F));
        PartDefinition rightLeg = legs.addOrReplaceChild(
                "rightLeg",
                CubeListBuilder.create()
                        .texOffs(54, 20)
                        .addBox(-1.0F, -0.5F, -1.0F, 2.0F, 15.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-5.5F, 0.0F, 0.0F));
        rightLeg.addOrReplaceChild(
                "rightFoot",
                CubeListBuilder.create()
                        .texOffs(64, 20)
                        .addBox(-2.0F, -0.5F, -4.5F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.02F)),
                PartPose.offset(0.0F, 14.0F, 0.5F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(
            @NotNull OstrichEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.animate(entity.idle, OstrichAnimation.OSTRICH_IDLE, ageInTicks);
        if (limbSwingAmount > 0.65F) {
            this.animateWalk(OstrichAnimation.OSTRICH_RUN_B_1, limbSwing, limbSwingAmount, 2.0F, 2.0F);
        } else {
            this.animateWalk(OstrichAnimation.OSTRICH_WALK_B, limbSwing, limbSwingAmount, 2.4F, 2.4F);
        }
        this.skull.yRot += netHeadYaw * Mth.DEG_TO_RAD;
        this.skull.xRot += headPitch * Mth.DEG_TO_RAD;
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

    @Override
    public @NotNull ModelPart root() {
        return this.root;
    }
}
