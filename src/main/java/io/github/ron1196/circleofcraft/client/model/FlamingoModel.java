package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.ron1196.circleofcraft.entity.animal.FlamingoEntity;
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

public class FlamingoModel extends HierarchicalModel<FlamingoEntity> {

    private final ModelPart root;
    private final ModelPart head;

    public FlamingoModel(ModelPart root) {
        this.root = root.getChild("root");
        this.head = this.root.getChild("body").getChild("neck").getChild("h_head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();

        PartDefinition root = parts.addOrReplaceChild(
                "root",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 12.3172F, 0.5097F, -0.0873F, 0.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-3.5F, -6.5F, -6.25F, 7.0F, 7.0F, 11.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 1.0937F, 0.8669F));

        PartDefinition tail =
                body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -3.0178F, 3.8536F));

        tail.addOrReplaceChild(
                "body_r1",
                CubeListBuilder.create()
                        .texOffs(36, 9)
                        .addBox(-2.5F, 0.5F, -0.5F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -1.432F, 0.8964F, -0.7854F, 0.0F, 0.0F));

        body.addOrReplaceChild(
                "leftWing",
                CubeListBuilder.create()
                        .texOffs(0, 18)
                        .addBox(-1.0F, 0.0F, -4.5F, 1.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                        .texOffs(11, 19)
                        .addBox(0.0F, 1.0F, 4.5F, 0.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(3.5F, -6.5F, -0.75F, 0.0F, 0.0F, -0.3491F));

        body.addOrReplaceChild(
                "rightWing",
                CubeListBuilder.create()
                        .texOffs(0, 18)
                        .addBox(0.0F, 0.0F, -4.5F, 1.0F, 6.0F, 9.0F, new CubeDeformation(0.0F))
                        .texOffs(11, 19)
                        .addBox(0.0F, 1.0F, 4.5F, 0.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-3.5F, -6.5F, -0.75F, 0.0F, 0.0F, 0.3491F));

        PartDefinition neck = body.addOrReplaceChild(
                "neck",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -1.4641F, -5.9365F, 0.2182F, 0.0F, 0.0F));

        neck.addOrReplaceChild(
                "neck_r1",
                CubeListBuilder.create()
                        .texOffs(25, 3)
                        .addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -0.1517F, -3.0128F, -0.3927F, 0.0F, 0.0F));

        neck.addOrReplaceChild(
                "neck_r2",
                CubeListBuilder.create()
                        .texOffs(0, 2)
                        .addBox(-1.0F, -5.2396F, 0.1266F, 2.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -4.4397F, -3.5385F, -0.3927F, 0.0F, 0.0F));

        neck.addOrReplaceChild(
                "h_head",
                CubeListBuilder.create()
                        .texOffs(35, 0)
                        .addBox(-3.0005F, -4.0308F, -4.8927F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
                        .texOffs(25, 0)
                        .addBox(-2.0005F, -2.0308F, -5.8927F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 18)
                        .addBox(-2.0005F, -2.0308F, -7.8927F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(1.0005F, -8.4359F, 0.3241F));

        PartDefinition rightLeg = root.addOrReplaceChild(
                "rightLeg",
                CubeListBuilder.create()
                        .texOffs(20, 18)
                        .addBox(-0.5F, -0.5F, 0.0F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                        .texOffs(22, 18)
                        .addBox(-0.525F, 5.5F, -0.5F, 1.05F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-2.5F, 1.0909F, 0.8013F, 0.0873F, 0.0F, 0.0F));

        PartDefinition rightLegLower = rightLeg.addOrReplaceChild(
                "rightLeg_lower",
                CubeListBuilder.create()
                        .texOffs(20, 24)
                        .addBox(-0.5F, -0.725F, 0.0F, 1.0F, 4.975F, 0.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 6.25F, 0.0F));

        rightLegLower.addOrReplaceChild(
                "rightFoot",
                CubeListBuilder.create()
                        .texOffs(8, 18)
                        .addBox(-1.5F, 0.0F, -3.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 4.25F, 0.0F));

        PartDefinition leftLeg = root.addOrReplaceChild(
                "leftLeg",
                CubeListBuilder.create()
                        .texOffs(20, 18)
                        .addBox(-0.5F, -0.5F, 0.0F, 1.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                        .texOffs(22, 18)
                        .addBox(-0.525F, 5.5F, -0.5F, 1.05F, 1.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(2.5F, 1.0909F, 0.8013F, 0.0873F, 0.0F, 0.0F));

        PartDefinition leftLegLower = leftLeg.addOrReplaceChild(
                "leftLeg_lower",
                CubeListBuilder.create()
                        .texOffs(20, 24)
                        .addBox(-0.5F, -0.725F, 0.0F, 1.0F, 4.975F, 0.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 6.25F, 0.0F));

        leftLegLower.addOrReplaceChild(
                "leftFoot",
                CubeListBuilder.create()
                        .texOffs(8, 18)
                        .mirror()
                        .addBox(-1.5F, 0.0F, -3.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(0.0F, 4.25F, 0.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(
            @NotNull FlamingoEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.animate(entity.idleAnimationState, FlamingoAnimation.IDLE, ageInTicks);
        this.animateWalk(FlamingoAnimation.WALK, limbSwing, limbSwingAmount, 3.0F, 3.0F);
        this.animate(entity.standAnimationState, FlamingoAnimation.POSE, ageInTicks);
        if (!entity.isStanding()) {
            this.head.yRot += netHeadYaw * Mth.DEG_TO_RAD * 0.6F;
            this.head.xRot += headPitch * Mth.DEG_TO_RAD * 0.4F;
        }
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
