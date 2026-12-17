package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.ron1196.circleofcraft.entity.hostile.CrocodileEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

/**
 * Crocodile mesh and gait. Walk, swim, look, and the lunge are the source clips, written against
 * vanilla parts. The crown, the sit pose, and the death roll are left off: this mob has no crown,
 * does not bask, and does not grab.
 */
public class CrocodileModel extends EntityModel<CrocodileEntity> {

    private static final float[] LUNGE_REST = {0.0F, 0.0F, 0.0F, 0.0F};
    private static final float[] LUNGE_OPEN = {2.0F, rad(-55.0D), rad(60.0D), 0.0F};
    private static final float[] LUNGE_STRIKE = {-14.0F, rad(-15.0D), rad(20.0D), rad(45.0D)};
    private static final float[] LUNGE_RECOVER = {3.0F, rad(-10.0D), rad(15.0D), 0.0F};

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart leftLeg;
    private final ModelPart leftFoot;
    private final ModelPart rightLeg;
    private final ModelPart rightFoot;
    private final ModelPart leftArm;
    private final ModelPart leftHand;
    private final ModelPart rightArm;
    private final ModelPart rightHand;
    private final ModelPart tail1;
    private final ModelPart tail2;
    private final ModelPart tail3;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart jaw;

    public CrocodileModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.leftLeg = this.body.getChild("left_leg");
        this.leftFoot = this.leftLeg.getChild("left_foot");
        this.rightLeg = this.body.getChild("right_leg");
        this.rightFoot = this.rightLeg.getChild("right_foot");
        this.leftArm = this.body.getChild("left_arm");
        this.leftHand = this.leftArm.getChild("left_hand");
        this.rightArm = this.body.getChild("right_arm");
        this.rightHand = this.rightArm.getChild("right_hand");
        this.tail1 = this.body.getChild("tail1");
        this.tail2 = this.tail1.getChild("tail2");
        this.tail3 = this.tail2.getChild("tail3");
        this.neck = this.body.getChild("neck");
        this.head = this.neck.getChild("head");
        this.jaw = this.head.getChild("jaw");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();

        PartDefinition root =
                parts.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -7.0F, -13.0F, 16.0F, 12.0F, 27.0F),
                PartPose.offset(0.0F, -9.0F, 0.0F));

        PartDefinition leftLeg = body.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -2.0F, -5.0F, 5.0F, 8.0F, 8.0F),
                PartPose.offset(8.0F, 3.0F, 10.0F));
        leftLeg.addOrReplaceChild(
                "left_foot",
                CubeListBuilder.create().texOffs(45, 42).addBox(-2.0F, -0.01F, -5.0F, 5.0F, 0.0F, 6.0F),
                PartPose.offset(2.0F, 6.0F, -3.0F));

        PartDefinition rightLeg = body.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -2.0F, -5.0F, 5.0F, 8.0F, 8.0F, true),
                PartPose.offset(-8.0F, 3.0F, 10.0F));
        rightLeg.addOrReplaceChild(
                "right_foot",
                CubeListBuilder.create().texOffs(45, 42).addBox(-3.0F, -0.01F, -5.0F, 5.0F, 0.0F, 6.0F, true),
                PartPose.offset(-2.0F, 6.0F, -3.0F));

        PartDefinition leftArm = body.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create().texOffs(0, 40).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 10.0F, 4.0F),
                PartPose.offset(9.0F, 1.0F, -9.0F));
        leftArm.addOrReplaceChild(
                "left_hand",
                CubeListBuilder.create().texOffs(0, 17).addBox(-2.0F, -0.01F, -7.0F, 6.0F, 0.0F, 7.0F),
                PartPose.offset(0.0F, 8.0F, 1.0F));

        PartDefinition rightArm = body.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create().texOffs(0, 40).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 10.0F, 4.0F, true),
                PartPose.offset(-9.0F, 1.0F, -9.0F));
        rightArm.addOrReplaceChild(
                "right_hand",
                CubeListBuilder.create().texOffs(0, 17).addBox(-4.0F, -0.01F, -7.0F, 6.0F, 0.0F, 7.0F, true),
                PartPose.offset(0.0F, 8.0F, 1.0F));

        PartDefinition tail1 = body.addOrReplaceChild(
                "tail1",
                CubeListBuilder.create()
                        .texOffs(0, 40)
                        .addBox(-5.0F, -5.0F, -2.0F, 10.0F, 10.0F, 24.0F)
                        .texOffs(45, 51)
                        .addBox(-5.0F, -7.0F, -2.0F, 10.0F, 2.0F, 24.0F),
                PartPose.offset(0.0F, 0.0F, 16.0F));
        PartDefinition tail2 = tail1.addOrReplaceChild(
                "tail2",
                CubeListBuilder.create()
                        .texOffs(62, 15)
                        .addBox(-3.0F, -3.0F, -2.0F, 6.0F, 7.0F, 25.0F)
                        .texOffs(43, 78)
                        .addBox(-2.0F, -5.0F, -2.0F, 4.0F, 2.0F, 20.0F),
                PartPose.offset(0.0F, 1.0F, 24.0F));
        tail2.addOrReplaceChild(
                "tail3",
                CubeListBuilder.create().texOffs(0, 75).addBox(0.0F, -6.0F, 0.0F, 0.0F, 10.0F, 21.0F),
                PartPose.offset(0.0F, 0.0F, 18.0F));

        PartDefinition neck = body.addOrReplaceChild(
                "neck",
                CubeListBuilder.create()
                        .texOffs(80, 89)
                        .addBox(-6.0F, -5.0F, -10.0F, 12.0F, 10.0F, 12.0F)
                        .texOffs(60, 0)
                        .addBox(-4.0F, -6.0F, -10.0F, 8.0F, 1.0F, 12.0F),
                PartPose.offset(0.0F, 0.0F, -15.0F));
        PartDefinition head = neck.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(72, 78)
                        .addBox(-5.0F, -4.0F, -5.0F, 10.0F, 4.0F, 6.0F)
                        .texOffs(60, 14)
                        .addBox(-4.0F, -5.0F, -5.0F, 8.0F, 1.0F, 5.0F)
                        .texOffs(22, 78)
                        .addBox(-3.0F, -4.0F, -17.0F, 6.0F, 4.0F, 12.0F),
                PartPose.offset(0.0F, 1.0F, -11.0F));
        head.addOrReplaceChild(
                "left_upperteeth",
                CubeListBuilder.create().texOffs(104, 23).addBox(0.0F, 0.0F, -0.025F, 3.0F, 2.0F, 11.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -17.0F, 0.0F, 0.0F, -0.0873F));
        head.addOrReplaceChild(
                "right_upperteeth",
                CubeListBuilder.create().texOffs(104, 23).addBox(-3.0F, 0.0F, -0.025F, 3.0F, 2.0F, 11.0F, true),
                PartPose.offsetAndRotation(0.0F, 0.0F, -17.0F, 0.0F, 0.0F, 0.0873F));

        PartDefinition jaw = head.addOrReplaceChild(
                "jaw",
                CubeListBuilder.create()
                        .texOffs(100, 7)
                        .addBox(-5.5F, -2.0F, -6.0F, 11.0F, 5.0F, 7.0F, new CubeDeformation(0.001F))
                        .texOffs(90, 48)
                        .addBox(-3.0F, 0.0F, -17.0F, 6.0F, 3.0F, 11.0F),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        jaw.addOrReplaceChild(
                "left_lowerteeth",
                CubeListBuilder.create().texOffs(105, 67).addBox(0.0F, -2.0F, -0.025F, 3.0F, 2.0F, 11.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, -17.0F, 0.0F, 0.0F, 0.0873F));
        jaw.addOrReplaceChild(
                "right_lowerteeth",
                CubeListBuilder.create().texOffs(105, 67).addBox(-3.0F, -2.0F, -0.025F, 3.0F, 2.0F, 11.0F, true),
                PartPose.offsetAndRotation(0.0F, 0.0F, -17.0F, 0.0F, 0.0F, -0.0873F));

        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public void setupAnim(
            @NotNull CrocodileEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.root.getAllParts().forEach(ModelPart::resetPose);
        float partial = ageInTicks - entity.tickCount;
        applyLunge(entity.lungeTime(partial));

        boolean swimming = entity.isInWater();
        float swim = entity.prevSwimProgress + (entity.swimProgress - entity.prevSwimProgress) * partial;
        if (!swimming) {
            float look = 1.0F / 4.0F;
            this.neck.yRot += netHeadYaw * Mth.DEG_TO_RAD * look;
            this.neck.xRot += headPitch * Mth.DEG_TO_RAD * look;
            this.head.yRot += netHeadYaw * Mth.DEG_TO_RAD * look;
            this.head.xRot += headPitch * Mth.DEG_TO_RAD * look;
        }
        applySwimPose(swim);

        float walkSpeed = 0.7F;
        float walkDegree = 0.7F;
        float swimSpeed = 1.0F;
        float swimDegree = 0.2F;
        ModelPart[] tail = {this.tail1, this.tail2, this.tail3};
        if (swimming) {
            walk(this.rightArm, swimSpeed, swimDegree, false, 0.0F, -0.25F, limbSwing, limbSwingAmount);
            walk(this.leftArm, swimSpeed, swimDegree, false, 0.0F, -0.25F, limbSwing, limbSwingAmount);
            walk(this.rightLeg, swimSpeed, swimDegree, true, 0.0F, 0.25F, limbSwing, limbSwingAmount);
            walk(this.leftLeg, swimSpeed, swimDegree, true, 0.0F, 0.25F, limbSwing, limbSwingAmount);
            swing(this.body, swimSpeed, swimDegree * 0.7F, false, 3.0F, 0.0F, limbSwing, limbSwingAmount);
            swing(this.neck, swimSpeed, swimDegree * 0.5F, true, 2.0F, 0.0F, limbSwing, limbSwingAmount);
            swing(this.head, swimSpeed, swimDegree * 0.3F, true, 2.0F, 0.0F, limbSwing, limbSwingAmount);
            chainSwing(tail, swimSpeed, swimDegree * 2.0F, -2.5D, limbSwing, limbSwingAmount);
        } else {
            walk(this.rightArm, walkSpeed, walkDegree, false, 0.0F, 0.25F, limbSwing, limbSwingAmount);
            walk(this.leftArm, walkSpeed, walkDegree, true, 0.0F, -0.25F, limbSwing, limbSwingAmount);
            walk(this.rightLeg, walkSpeed, walkDegree, true, 0.0F, 0.25F, limbSwing, limbSwingAmount);
            walk(this.leftLeg, walkSpeed, walkDegree, false, 0.0F, -0.25F, limbSwing, limbSwingAmount);
            swing(this.body, walkSpeed, walkDegree * 0.1F, false, 3.0F, 0.0F, limbSwing, limbSwingAmount);
            swing(this.neck, walkSpeed, walkDegree * 0.1F, false, 2.0F, 0.0F, limbSwing, limbSwingAmount);
            chainSwing(tail, walkSpeed, walkDegree * 0.3F, -2.5D, limbSwing, limbSwingAmount);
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

    /** Open, strike, recover. Twenty-three ticks, eased the same way as the source clip. */
    private void applyLunge(float time) {
        if (time < 0.0F || time >= CrocodileEntity.LUNGE_LENGTH) {
            return;
        }
        float[] from;
        float[] to;
        float span;
        float along;
        if (time < 2.0F) {
            from = LUNGE_REST;
            to = LUNGE_OPEN;
            span = 2.0F;
            along = time;
        } else if (time < 3.0F) {
            from = LUNGE_OPEN;
            to = LUNGE_OPEN;
            span = 1.0F;
            along = 0.0F;
        } else if (time < 8.0F) {
            from = LUNGE_OPEN;
            to = LUNGE_STRIKE;
            span = 5.0F;
            along = time - 3.0F;
        } else if (time < 13.0F) {
            from = LUNGE_STRIKE;
            to = LUNGE_RECOVER;
            span = 5.0F;
            along = time - 8.0F;
        } else {
            from = LUNGE_RECOVER;
            to = LUNGE_REST;
            span = 10.0F;
            along = time - 13.0F;
        }
        float inc = Mth.sin(Mth.clamp(along / span, 0.0F, 1.0F) * ((float) Math.PI / 2.0F));
        float dec = 1.0F - inc;
        this.body.z += dec * from[0] + inc * to[0];
        this.head.xRot += dec * from[1] + inc * to[1];
        this.jaw.xRot += dec * from[2] + inc * to[2];
        float limb = dec * from[3] + inc * to[3];
        this.rightArm.xRot += limb;
        this.leftArm.xRot += limb;
        this.rightLeg.xRot += limb;
        this.leftLeg.xRot += limb;
    }

    /** Legs tuck out to the sides as the crocodile settles into the water. */
    private void applySwimPose(float swim) {
        float lift = rad(75.0D);
        float splay = rad(90.0D);
        progressPos(this.rightArm, swim, 0.0F, 2.0F, 0.0F);
        progressRot(this.rightArm, swim, lift, 0.0F, splay);
        progressPos(this.leftArm, swim, 0.0F, 2.0F, 0.0F);
        progressRot(this.leftArm, swim, lift, 0.0F, -splay);
        progressPos(this.rightLeg, swim, 0.0F, 2.0F, 0.0F);
        progressRot(this.rightLeg, swim, lift, 0.0F, splay);
        progressPos(this.leftLeg, swim, 0.0F, 2.0F, 0.0F);
        progressRot(this.leftLeg, swim, lift, 0.0F, -splay);
        progressPos(this.leftFoot, swim, -2.0F, 0.0F, 0.0F);
        progressRot(this.leftFoot, swim, lift, 0.0F, 0.0F);
        progressPos(this.rightFoot, swim, 2.0F, 0.0F, 0.0F);
        progressRot(this.rightFoot, swim, lift, 0.0F, 0.0F);
        progressPos(this.leftHand, swim, -1.0F, 0.0F, 0.0F);
        progressRot(this.leftHand, swim, lift, 0.0F, 0.0F);
        progressPos(this.rightHand, swim, 1.0F, 0.0F, 0.0F);
        progressRot(this.rightHand, swim, lift, 0.0F, 0.0F);
    }

    private static void progressRot(ModelPart part, float progress, float x, float y, float z) {
        float scale = progress / 10.0F;
        part.xRot += x * scale;
        part.yRot += y * scale;
        part.zRot += z * scale;
    }

    private static void progressPos(ModelPart part, float progress, float x, float y, float z) {
        float scale = progress / 10.0F;
        part.x += x * scale;
        part.y += y * scale;
        part.z += z * scale;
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

    private static void chainSwing(
            ModelPart[] parts, float speed, float degree, double rootOffset, float time, float amount) {
        float offset = (float) ((rootOffset * Math.PI) / (2.0D * parts.length));
        for (int i = 0; i < parts.length; i++) {
            parts[i].yRot += Mth.cos(time * speed + offset * i) * amount * degree;
        }
    }

    private static float rad(double degrees) {
        return (float) Math.toRadians(degrees);
    }
}
