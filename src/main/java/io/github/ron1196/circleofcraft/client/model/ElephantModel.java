<<<<<<< HEAD
package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
=======
/*
 * SPDX-License-Identifier: GPL-3.0-only
 *
 * Adapted from Alex's Mobs by a95390321-svg for Circle of Craft in December 2026.
 * Circle of Craft adapted rendering, calf tusk visibility, and trumpet timing.
 * See META-INF/THIRD_PARTY_NOTICES.txt for upstream credits and source links.
 */
package io.github.ron1196.circleofcraft.client.model;

>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import io.github.ron1196.circleofcraft.entity.animal.ElephantEntity;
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

public class ElephantModel extends HierarchicalModel<ElephantEntity> {

    private static final CubeDeformation FIT = new CubeDeformation(0.0F);

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart head;
    private final ModelPart leftEar;
    private final ModelPart rightEar;
<<<<<<< HEAD
=======
    private final ModelPart leftTusk;
    private final ModelPart rightTusk;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    private final ModelPart trunk1;
    private final ModelPart trunk2;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public ElephantModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.tail = this.body.getChild("tail");
        this.head = this.body.getChild("head");
        this.leftEar = this.head.getChild("left_ear");
        this.rightEar = this.head.getChild("right_ear");
<<<<<<< HEAD
=======
        this.leftTusk = this.head.getChild("left_tusk");
        this.rightTusk = this.head.getChild("right_tusk");
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        this.trunk1 = this.head.getChild("trunk1");
        this.trunk2 = this.trunk1.getChild("trunk2");
        this.leftArm = this.body.getChild("left_arm");
        this.rightArm = this.body.getChild("right_arm");
        this.leftLeg = this.body.getChild("left_leg");
        this.rightLeg = this.body.getChild("right_leg");
<<<<<<< HEAD
        this.body.getChild("left_chest").visible = false;
        this.body.getChild("right_chest").visible = false;
        this.head.getChild("left_megatusk").visible = false;
        this.head.getChild("right_megatusk").visible = false;
=======
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();
        PartDefinition root =
                parts.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-14.0F, -15.0F, -24.0F, 28.0F, 29.0F, 47.0F, FIT),
                PartPose.offset(0.0F, -41.0F, 1.0F));
        body.addOrReplaceChild(
<<<<<<< HEAD
                "left_chest",
                CubeListBuilder.create().texOffs(57, 125).addBox(0.0F, -2.0F, -10.0F, 9.0F, 13.0F, 19.0F, FIT),
                PartPose.offset(14.0F, -8.0F, 10.0F));
        body.addOrReplaceChild(
                "right_chest",
                CubeListBuilder.create()
                        .texOffs(57, 125)
                        .mirror()
                        .addBox(-9.0F, -2.0F, -10.0F, 9.0F, 13.0F, 19.0F, FIT)
                        .mirror(false),
                PartPose.offset(-14.0F, -8.0F, 10.0F));
        body.addOrReplaceChild(
=======
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
                "tail",
                CubeListBuilder.create().texOffs(42, 114).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 20.0F, 0.0F, FIT),
                PartPose.offsetAndRotation(0.0F, -5.0F, 23.0F, 0.1745F, 0.0F, 0.0F));
        body.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5.5F, 4.5F, -5.5F, 11.0F, 27.0F, 11.0F, FIT),
                PartPose.offset(8.1F, 9.5F, -18.2F));
        body.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .mirror()
                        .addBox(-5.5F, 4.5F, -5.5F, 11.0F, 27.0F, 11.0F, FIT)
                        .mirror(false),
                PartPose.offset(-8.1F, 9.5F, -18.2F));
        body.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(71, 77).addBox(-5.5F, 2.5F, -5.5F, 11.0F, 27.0F, 11.0F, FIT),
                PartPose.offset(8.2F, 11.5F, 17.2F));
        body.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create()
                        .texOffs(71, 77)
                        .mirror()
                        .addBox(-5.5F, 2.5F, -5.5F, 11.0F, 27.0F, 11.0F, FIT)
                        .mirror(false),
                PartPose.offset(-8.2F, 11.5F, 17.2F));
        PartDefinition head = body.addOrReplaceChild(
                "head",
                CubeListBuilder.create().texOffs(0, 77).addBox(-10.0F, -12.0F, -14.0F, 20.0F, 21.0F, 15.0F, FIT),
                PartPose.offset(0.0F, -2.0F, -25.0F));
        head.addOrReplaceChild(
                "left_tusk",
                CubeListBuilder.create().texOffs(104, 25).addBox(-1.5F, 0.0F, -1.5F, 3.0F, 12.0F, 3.0F, FIT),
                PartPose.offsetAndRotation(6.5F, 8.0F, -11.5F, -0.4887F, -0.1571F, -0.2967F));
        head.addOrReplaceChild(
                "right_tusk",
                CubeListBuilder.create()
                        .texOffs(104, 25)
                        .mirror()
                        .addBox(-1.5F, 0.0F, -1.5F, 3.0F, 12.0F, 3.0F, FIT)
                        .mirror(false),
                PartPose.offsetAndRotation(-6.5F, 8.0F, -11.5F, -0.4887F, 0.1571F, 0.2967F));
        head.addOrReplaceChild(
<<<<<<< HEAD
                "left_megatusk",
                CubeListBuilder.create()
                        .texOffs(0, 114)
                        .addBox(-1.5F, 0.0F, -2.5F, 4.0F, 28.0F, 4.0F, FIT)
                        .texOffs(104, 25)
                        .addBox(-1.5F, 24.0F, -19.5F, 4.0F, 4.0F, 17.0F, FIT),
                PartPose.offsetAndRotation(6.5F, 8.0F, -11.5F, -0.2618F, 0.0524F, -0.2269F));
        head.addOrReplaceChild(
                "right_megatusk",
                CubeListBuilder.create()
                        .texOffs(0, 114)
                        .mirror()
                        .addBox(-2.5F, 0.0F, -2.5F, 4.0F, 28.0F, 4.0F, FIT)
                        .mirror(false)
                        .texOffs(104, 25)
                        .mirror()
                        .addBox(-2.5F, 24.0F, -19.5F, 4.0F, 4.0F, 17.0F, FIT)
                        .mirror(false),
                PartPose.offsetAndRotation(-6.5F, 8.0F, -11.5F, -0.2618F, -0.0524F, 0.2269F));
        head.addOrReplaceChild(
=======
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
                "left_ear",
                CubeListBuilder.create().texOffs(104, 0).addBox(0.0F, -4.0F, -1.0F, 20.0F, 22.0F, 2.0F, FIT),
                PartPose.offsetAndRotation(9.0F, -3.0F, -3.0F, 0.0F, -0.6981F, 0.0F));
        head.addOrReplaceChild(
                "right_ear",
                CubeListBuilder.create()
                        .texOffs(104, 0)
                        .mirror()
                        .addBox(-20.0F, -4.0F, -1.0F, 20.0F, 22.0F, 2.0F, FIT)
                        .mirror(false),
                PartPose.offsetAndRotation(-9.0F, -3.0F, -3.0F, 0.0F, 0.6981F, 0.0F));
        PartDefinition trunk1 = head.addOrReplaceChild(
                "trunk1",
                CubeListBuilder.create().texOffs(108, 108).addBox(-4.0F, -4.0F, -5.0F, 8.0F, 24.0F, 8.0F, FIT),
                PartPose.offset(0.0F, 3.0F, -16.0F));
        trunk1.addOrReplaceChild(
                "trunk2",
                CubeListBuilder.create().texOffs(17, 114).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 18.0F, 6.0F, FIT),
                PartPose.offset(0.0F, 20.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public void setupAnim(
            @NotNull ElephantEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
<<<<<<< HEAD
=======
        this.leftTusk.visible = !entity.isBaby();
        this.rightTusk.visible = !entity.isBaby();
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        float walkSpeed = 0.7F;
        float walkDegree = 0.4F;
        float idleSpeed = 0.1F;
        float idleDegree = 0.2F;
        swing(this.rightEar, idleSpeed, idleDegree, false, 1.0F, -0.1F, ageInTicks, 1.0F);
        swing(this.leftEar, idleSpeed, idleDegree, true, 1.0F, -0.1F, ageInTicks, 1.0F);
        walk(this.head, idleSpeed * 0.7F, idleDegree * 0.1F, false, -1.0F, 0.05F, ageInTicks, 1.0F);
        walk(this.trunk1, idleSpeed * 0.4F, idleDegree * 0.7F, false, 0.0F, 0.1F, ageInTicks, 1.0F);
        flap(this.trunk1, idleSpeed * 0.4F, idleDegree * 0.7F, false, 2.0F, 0.0F, ageInTicks, 1.0F);
        walk(this.trunk2, idleSpeed * 0.4F, idleDegree * 0.35F, false, 0.0F, 0.05F, ageInTicks, 1.0F);
        flap(this.tail, idleSpeed, idleDegree * 0.7F, false, -1.0F, 0.0F, ageInTicks, 1.0F);
        walk(this.rightArm, walkSpeed, walkDegree, true, 0.0F, 0.0F, limbSwing, limbSwingAmount);
        walk(this.leftArm, walkSpeed, walkDegree, false, 0.0F, 0.0F, limbSwing, limbSwingAmount);
        walk(this.rightLeg, walkSpeed, walkDegree, false, 0.0F, 0.0F, limbSwing, limbSwingAmount);
        walk(this.leftLeg, walkSpeed, walkDegree, true, 0.0F, 0.0F, limbSwing, limbSwingAmount);
        walk(this.head, walkSpeed, walkDegree * 0.1F, true, 0.0F, 0.2F, limbSwing, limbSwingAmount);
        walk(this.trunk1, walkSpeed, walkDegree * 0.1F, true, 0.0F, -0.1F, limbSwing, limbSwingAmount);
        walk(this.trunk2, walkSpeed, walkDegree * 0.1F, true, 0.0F, -0.3F, limbSwing, limbSwingAmount);
        swing(this.rightEar, walkSpeed, walkDegree * 0.34F, false, 1.0F, -0.01F, limbSwing, limbSwingAmount);
        swing(this.leftEar, walkSpeed, walkDegree * 0.34F, true, 1.0F, -0.01F, limbSwing, limbSwingAmount);
        this.body.y += Mth.sin(limbSwing * walkSpeed * 2.0F) * limbSwingAmount * walkDegree * 2.0F
                - limbSwingAmount * walkDegree * 2.0F;
        this.tail.xRot += limbSwingAmount * 20.0F * Mth.DEG_TO_RAD;
        this.head.yRot += netHeadYaw * Mth.DEG_TO_RAD * 0.5F;
        this.head.xRot += headPitch * Mth.DEG_TO_RAD * 0.5F;
<<<<<<< HEAD
        if (limbSwingAmount < 0.15F) {
            float cycle = (ageInTicks % 200.0F) / 200.0F;
            if (cycle < 0.2F) {
                float lift = Mth.sin(cycle / 0.2F * (float) Math.PI);
                this.head.xRot += -30.0F * Mth.DEG_TO_RAD * lift;
                this.trunk1.xRot += -70.0F * Mth.DEG_TO_RAD * lift;
                this.trunk2.xRot += -40.0F * Mth.DEG_TO_RAD * lift;
                this.leftEar.yRot += 25.0F * Mth.DEG_TO_RAD * lift;
                this.rightEar.yRot -= 25.0F * Mth.DEG_TO_RAD * lift;
            }
        }
=======
        float lift = Mth.sin(entity.getTrumpetProgress(ageInTicks) * (float) Math.PI);
        this.head.xRot -= 30.0F * Mth.DEG_TO_RAD * lift;
        this.trunk1.xRot -= 70.0F * Mth.DEG_TO_RAD * lift;
        this.trunk2.xRot -= 40.0F * Mth.DEG_TO_RAD * lift;
        this.leftEar.yRot += 25.0F * Mth.DEG_TO_RAD * lift;
        this.rightEar.yRot -= 25.0F * Mth.DEG_TO_RAD * lift;
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    }

    private static void walk(
            ModelPart part,
            float speed,
            float degree,
            boolean invert,
            float offset,
            float weight,
            float time,
            float amount) {
        part.xRot += spin(speed, degree, invert, offset, weight, time, amount);
    }

    private static void swing(
            ModelPart part,
            float speed,
            float degree,
            boolean invert,
            float offset,
            float weight,
            float time,
            float amount) {
        part.yRot += spin(speed, degree, invert, offset, weight, time, amount);
    }

    private static void flap(
            ModelPart part,
            float speed,
            float degree,
            boolean invert,
            float offset,
            float weight,
            float time,
            float amount) {
        part.zRot += spin(speed, degree, invert, offset, weight, time, amount);
    }

    private static float spin(
            float speed, float degree, boolean invert, float offset, float weight, float time, float amount) {
        float rotation = Mth.cos(time * speed + offset) * degree * amount + weight * amount;
        return invert ? -rotation : rotation;
    }

    @Override
<<<<<<< HEAD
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
=======
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    public @NotNull ModelPart root() {
        return this.root;
    }
}
