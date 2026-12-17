package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.ron1196.circleofcraft.entity.animal.ZazuEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

/** Toucan mesh and gait, written against vanilla parts. */
public class ZazuModel extends EntityModel<ZazuEntity> {

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart leftWing;
    private final ModelPart leftWingtip;
    private final ModelPart rightWing;
    private final ModelPart rightWingtip;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart head;

    public ZazuModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.tail = this.body.getChild("tail");
        this.leftWing = this.body.getChild("left_wing");
        this.leftWingtip = this.leftWing.getChild("left_wingtip");
        this.rightWing = this.body.getChild("right_wing");
        this.rightWingtip = this.rightWing.getChild("right_wingtip");
        this.leftLeg = this.body.getChild("left_leg");
        this.rightLeg = this.body.getChild("right_leg");
        this.head = this.body.getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();
        PartDefinition root =
                parts.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.0F, -5.0F, 4.0F, 4.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, -4.3F, 0.6F, -0.3491F, 0.0F, 0.0F));
        body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create().texOffs(18, 7).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 2.0F, 5.0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 2.0F, 0.3927F, 0.0F, 0.0F));
        PartDefinition leftWing = body.addOrReplaceChild(
                "left_wing",
                CubeListBuilder.create().texOffs(11, 16).addBox(0.0F, -1.0F, -1.0F, 1.0F, 4.0F, 6.0F),
                PartPose.offsetAndRotation(2.0F, -2.0F, -3.0F, 0.1309F, 0.0F, 0.0F));
        leftWing.addOrReplaceChild(
                "left_wingtip",
                CubeListBuilder.create().texOffs(20, 21).addBox(0.0F, -1.0F, -1.0F, 0.0F, 3.0F, 6.0F),
                PartPose.offset(0.3F, 0.1F, 3.0F));
        PartDefinition rightWing = body.addOrReplaceChild(
                "right_wing",
                CubeListBuilder.create().texOffs(11, 16).addBox(-1.0F, -1.0F, -1.0F, 1.0F, 4.0F, 6.0F, true),
                PartPose.offsetAndRotation(-2.0F, -2.0F, -3.0F, 0.1309F, 0.0F, 0.0F));
        rightWing.addOrReplaceChild(
                "right_wingtip",
                CubeListBuilder.create().texOffs(20, 21).addBox(0.0F, -1.0F, -1.0F, 0.0F, 3.0F, 6.0F, true),
                PartPose.offset(-0.3F, 0.1F, 3.0F));
        body.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 3.0F, 2.0F),
                PartPose.offsetAndRotation(1.5F, 1.0F, 1.0F, 0.3491F, 0.0F, 0.0F));
        body.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 3.0F, 2.0F, true),
                PartPose.offsetAndRotation(-1.5F, 1.0F, 1.0F, 0.3491F, 0.0F, 0.0F));
        PartDefinition head = body.addOrReplaceChild(
                "head",
                CubeListBuilder.create().texOffs(0, 24).addBox(-1.5F, -4.0F, -2.0F, 3.0F, 5.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -4.0F, 0.48F, 0.0F, 0.0F));
        head.addOrReplaceChild(
                "beak",
                CubeListBuilder.create().texOffs(0, 12).addBox(-1.0F, 0.0F, -6.0F, 2.0F, 3.0F, 6.0F),
                PartPose.offset(0.0F, -4.0F, -1.8F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(
            @NotNull ZazuEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.root.getAllParts().forEach(ModelPart::resetPose);
        float partial = ageInTicks - entity.tickCount;
        float fly = entity.prevFlyProgress + (entity.flyProgress - entity.prevFlyProgress) * partial;
        float peck = entity.prevPeckProgress + (entity.peckProgress - entity.prevPeckProgress) * partial;
        float run = Math.max(0.0F, limbSwingAmount * 5.0F - fly);

        progressRot(this.head, peck, rad(90.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.body, peck, rad(-15.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.leftLeg, peck, rad(15.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.rightLeg, peck, rad(15.0D), 0.0F, 0.0F, 5.0F);
        progressPos(this.head, peck, 0.0F, 1.0F, -2.0F, 5.0F);
        progressPos(this.leftLeg, peck, 0.0F, -0.15F, 0.0F, 5.0F);
        progressPos(this.rightLeg, peck, 0.0F, -0.15F, 0.0F, 5.0F);
        progressRot(this.head, run, rad(-20.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.body, run, rad(15.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.leftLeg, run, rad(-15.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.rightLeg, run, rad(-15.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.body, fly, rad(20.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.head, fly, rad(-15.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.leftLeg, fly, rad(55.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.tail, fly, rad(-15.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.rightLeg, fly, rad(55.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.rightWing, fly, rad(-90.0D), 0.0F, rad(90.0D), 5.0F);
        progressRot(this.leftWing, fly, rad(-90.0D), 0.0F, rad(-90.0D), 5.0F);
        progressPos(this.rightWing, fly, 0.0F, 0.0F, 2.0F, 5.0F);
        progressPos(this.leftWing, fly, 0.0F, 0.0F, 2.0F, 5.0F);
        progressPos(this.rightWingtip, fly, 0.0F, 0.0F, 2.0F, 5.0F);
        progressPos(this.leftWingtip, fly, 0.0F, 0.0F, 2.0F, 5.0F);
        progressRot(this.leftWingtip, fly, rad(10.0D), 0.0F, 0.0F, 5.0F);
        progressRot(this.rightWingtip, fly, rad(10.0D), 0.0F, 0.0F, 5.0F);

        float flapSpeed = 1.0F;
        float flapDegree = 0.2F;
        float walkSpeed = 1.2F;
        float walkDegree = 0.78F;
        float idleSpeed = 0.1F;
        float idleDegree = 0.1F;
        if (fly > 0.0F) {
            flap(this.rightWing, flapSpeed, flapDegree * 5.0F, true, 0.0F, 0.0F, ageInTicks, 1.0F);
            flap(this.leftWing, flapSpeed, flapDegree * 5.0F, false, 0.0F, 0.0F, ageInTicks, 1.0F);
            swing(this.rightWingtip, flapSpeed, flapDegree * 0.5F, false, 0.0F, 0.0F, ageInTicks, 1.0F);
            swing(this.leftWingtip, flapSpeed, flapDegree * 0.5F, true, 0.0F, 0.0F, ageInTicks, 1.0F);
            bob(this.body, flapSpeed * 0.5F, flapDegree * 12.0F, true, ageInTicks, 1.0F);
            walk(this.head, flapSpeed, flapDegree * 0.2F, true, 2.0F, -0.1F, ageInTicks, 1.0F);
        } else {
            walk(this.head, idleSpeed * 0.7F, idleDegree, false, 1.0F, 0.05F, ageInTicks, 1.0F);
            walk(this.tail, idleSpeed * 0.7F, idleDegree, false, -1.0F, 0.05F, ageInTicks, 1.0F);
            bob(this.body, walkSpeed, walkDegree * 1.3F, true, limbSwing, limbSwingAmount);
            walk(this.rightLeg, walkSpeed, walkDegree * 1.85F, false, 0.0F, 0.2F, limbSwing, limbSwingAmount);
            walk(this.leftLeg, walkSpeed, walkDegree * 1.85F, true, 0.0F, 0.2F, limbSwing, limbSwingAmount);
            walk(this.head, walkSpeed, walkDegree * 0.4F, false, 2.0F, -0.01F, limbSwing, limbSwingAmount);
            swing(this.tail, walkSpeed, walkDegree * 0.5F, false, 1.0F, 0.0F, limbSwing, limbSwingAmount);
        }
        this.head.yRot += netHeadYaw * Mth.DEG_TO_RAD;
        this.head.xRot += headPitch * Mth.DEG_TO_RAD;
        float headScale = entity.isBaby() ? 1.24F : 0.9F;
        this.head.xScale = this.head.yScale = this.head.zScale = headScale;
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

    private static void progressRot(ModelPart part, float progress, float x, float y, float z, float divisor) {
        float scale = progress / divisor;
        part.xRot += x * scale;
        part.yRot += y * scale;
        part.zRot += z * scale;
    }

    private static void progressPos(ModelPart part, float progress, float x, float y, float z, float divisor) {
        float scale = progress / divisor;
        part.x += x * scale;
        part.y += y * scale;
        part.z += z * scale;
    }

    private static float rad(double degrees) {
        return (float) Math.toRadians(degrees);
    }

    private static float rotation(
            float speed, float degree, boolean invert, float offset, float weight, float time, float amount) {
        float value = Mth.cos(time * speed + offset) * degree * amount + weight * amount;
        return invert ? -value : value;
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
        part.xRot += rotation(speed, degree, invert, offset, weight, time, amount);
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
        part.zRot += rotation(speed, degree, invert, offset, weight, time, amount);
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
        part.yRot += rotation(speed, degree, invert, offset, weight, time, amount);
    }

    private static void bob(ModelPart part, float speed, float degree, boolean bounce, float time, float amount) {
        float wave = Mth.sin(time * speed) * amount * degree;
        part.y += bounce ? -Mth.abs(wave) : wave - amount * degree;
    }
}
