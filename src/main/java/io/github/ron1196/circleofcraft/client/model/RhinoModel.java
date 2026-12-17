/*
 * SPDX-License-Identifier: GPL-3.0-only
 *
 * Adapted from Alex's Mobs by a95390321-svg for Circle of Craft in December 2026.
 * See META-INF/THIRD_PARTY_NOTICES.txt for upstream credits and source links.
 */
package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.ron1196.circleofcraft.entity.animal.RhinoEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

/**
 * Rhinoceros mesh. Walk, idle, ear flick, graze, fling, and slash are the source clips, written
 * against vanilla parts.
 */
public class RhinoModel extends EntityModel<RhinoEntity> {

    private static final int BODY_X = 0;
    private static final int BODY_Y = 1;
    private static final int BODY_Z = 2;
    private static final int BODY_RX = 3;
    private static final int HEAD_X = 6;
    private static final int HEAD_Y = 7;
    private static final int HEAD_Z = 8;
    private static final int HEAD_RX = 9;
    private static final int HEAD_RY = 10;
    private static final int HEAD_RZ = 11;
    private static final int LEAR_RY = 13;
    private static final int LEAR_RZ = 14;
    private static final int REAR_RY = 16;
    private static final int REAR_RZ = 17;
    private static final int LARM_Y = 19;
    private static final int LARM_RX = 21;
    private static final int LARM_RZ = 23;
    private static final int RARM_Y = 25;
    private static final int RARM_RX = 27;
    private static final int RARM_RZ = 29;
    private static final int LLEG_Y = 31;
    private static final int LLEG_Z = 32;
    private static final int LLEG_RX = 33;
    private static final int RLEG_Y = 37;
    private static final int RLEG_Z = 38;
    private static final int RLEG_RX = 39;
    private static final int CHANNELS = 42;

    private static final float[] ZERO = new float[CHANNELS];
    private static final Clip EARS = ears();
    private static final Clip EAT = eat();
    private static final Clip FLING = fling();
    private static final Clip SLASH = slash();

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    private final ModelPart chest;
    private final ModelPart head;
    private final ModelPart horns;
    private final ModelPart leftEar;
    private final ModelPart rightEar;
    private final ModelPart leftArm;
    private final ModelPart rightArm;

    public RhinoModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.leftLeg = this.body.getChild("left_leg");
        this.rightLeg = this.body.getChild("right_leg");
        this.chest = this.body.getChild("chest");
        this.head = this.chest.getChild("head");
        this.horns = this.head.getChild("horns");
        this.leftEar = this.head.getChild("left_ear");
        this.rightEar = this.head.getChild("right_ear");
        this.leftArm = this.chest.getChild("left_arm");
        this.rightArm = this.chest.getChild("right_arm");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();
        PartDefinition root =
                parts.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 44).addBox(-9.0F, -10.0F, -6.0F, 18.0F, 20.0F, 21.0F),
                PartPose.offset(0.0F, -19.0F, 4.0F));
        body.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(70, 77).addBox(-4.0F, -1.0F, -4.0F, 8.0F, 11.0F, 9.0F),
                PartPose.offset(6.0F, 9.0F, 12.0F));
        body.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(70, 77).addBox(-4.0F, -1.0F, -4.0F, 8.0F, 11.0F, 9.0F, true),
                PartPose.offset(-6.0F, 9.0F, 12.0F));
        PartDefinition chest = body.addOrReplaceChild(
                "chest",
                CubeListBuilder.create().texOffs(0, 0).addBox(-11.0F, -10.0F, -14.0F, 22.0F, 23.0F, 20.0F),
                PartPose.offset(0.0F, -4.0F, -10.0F));
        PartDefinition head = chest.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(76, 35)
                        .addBox(-6.0F, -6.0F, -8.0F, 12.0F, 14.0F, 9.0F)
                        .texOffs(65, 0)
                        .addBox(-4.0F, 0.0F, -18.0F, 8.0F, 8.0F, 10.0F),
                PartPose.offsetAndRotation(0.0F, 3.0F, -14.0F, 0.3927F, 0.0F, 0.0F));
        head.addOrReplaceChild(
                "horns",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-2.0F, -12.0F, -18.0F, 4.0F, 12.0F, 5.0F)
                        .texOffs(0, 44)
                        .addBox(-2.0F, -4.0F, -13.0F, 4.0F, 4.0F, 4.0F),
                PartPose.ZERO);
        head.addOrReplaceChild(
                "left_ear",
                CubeListBuilder.create().texOffs(0, 53).addBox(-1.0F, -5.0F, 0.0F, 3.0F, 6.0F, 1.0F),
                PartPose.offsetAndRotation(6.0F, -5.0F, -4.0F, -0.2443F, -0.2443F, 0.7679F));
        head.addOrReplaceChild(
                "right_ear",
                CubeListBuilder.create().texOffs(0, 53).addBox(-2.0F, -5.0F, 0.0F, 3.0F, 6.0F, 1.0F, true),
                PartPose.offsetAndRotation(-6.0F, -5.0F, -4.0F, -0.2443F, 0.2443F, -0.7679F));
        chest.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create().texOffs(79, 59).addBox(-4.0F, 2.0F, -4.0F, 7.0F, 10.0F, 7.0F),
                PartPose.offset(7.3F, 11.0F, -8.0F));
        chest.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create().texOffs(79, 59).addBox(-3.0F, 2.0F, -4.0F, 7.0F, 10.0F, 7.0F, true),
                PartPose.offset(-7.3F, 11.0F, -8.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(
            @NotNull RhinoEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.root.getAllParts().forEach(ModelPart::resetPose);
        float time = entity.animTime(ageInTicks - entity.tickCount);
        switch (entity.getAnim()) {
            case RhinoEntity.ANIM_EARS -> play(EARS, time);
            case RhinoEntity.ANIM_EAT -> play(EAT, time);
            case RhinoEntity.ANIM_FLING -> play(FLING, time);
            case RhinoEntity.ANIM_SLASH -> play(SLASH, time);
            default -> {}
        }

        float walkSpeed = 0.7F;
        float walkDegree = 0.6F;
        float idleSpeed = 0.1F;
        float idleDegree = 0.1F;
        walk(this.leftArm, walkSpeed, walkDegree * 1.2F, true, 0.0F, 0.0F, limbSwing, limbSwingAmount);
        walk(this.rightArm, walkSpeed, walkDegree * 1.2F, false, 0.0F, 0.0F, limbSwing, limbSwingAmount);
        walk(this.leftLeg, walkSpeed, walkDegree * 1.2F, false, 0.0F, 0.0F, limbSwing, limbSwingAmount);
        walk(this.rightLeg, walkSpeed, walkDegree * 1.2F, true, 0.0F, 0.0F, limbSwing, limbSwingAmount);
        bob(this.body, walkSpeed, walkDegree * 2.0F, true, limbSwing, limbSwingAmount);
        bob(this.head, walkSpeed, walkDegree * 2.0F, true, limbSwing, limbSwingAmount);
        walk(this.head, idleSpeed, idleDegree * 0.5F, false, 0.0F, 0.05F, ageInTicks, 1.0F);
        flap(this.leftEar, idleSpeed, idleDegree, false, -1.0F, 0.0F, ageInTicks, 1.0F);
        walk(this.rightEar, idleSpeed, idleDegree, false, -1.0F, 0.0F, ageInTicks, 1.0F);
        this.head.yRot += netHeadYaw * 0.8F * Mth.DEG_TO_RAD;
        this.head.xRot += headPitch * Mth.DEG_TO_RAD;

        boolean baby = entity.isBaby();
        this.horns.visible = !baby;
        if (baby) {
            this.head.xScale = this.head.yScale = this.head.zScale = 1.35F;
            this.leftArm.yScale = this.rightArm.yScale = this.leftLeg.yScale = this.rightLeg.yScale = 1.3F;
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
        if (this.young) {
            poseStack.pushPose();
            poseStack.scale(0.5F, 0.5F, 0.5F);
            poseStack.translate(0.0D, 1.3D, 0.0D);
            this.root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
            poseStack.popPose();
        } else {
            this.root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        }
    }

    private void play(Clip clip, float time) {
        if (time < 0.0F || time >= clip.ends()[clip.ends().length - 1]) {
            return;
        }
        float[] from = ZERO;
        int prev = 0;
        for (int i = 0; i < clip.ends().length; i++) {
            if (time < clip.ends()[i]) {
                float span = clip.ends()[i] - prev;
                float inc = Mth.sin(Mth.clamp((time - prev) / span, 0.0F, 1.0F) * ((float) Math.PI / 2.0F));
                apply(from, clip.poses()[i], inc);
                return;
            }
            from = clip.poses()[i];
            prev = clip.ends()[i];
        }
    }

    private void apply(float[] from, float[] to, float inc) {
        float dec = 1.0F - inc;
        this.body.x += mix(from, to, BODY_X, dec, inc);
        this.body.y += mix(from, to, BODY_Y, dec, inc);
        this.body.z += mix(from, to, BODY_Z, dec, inc);
        this.body.xRot += mix(from, to, BODY_RX, dec, inc);
        this.head.x += mix(from, to, HEAD_X, dec, inc);
        this.head.y += mix(from, to, HEAD_Y, dec, inc);
        this.head.z += mix(from, to, HEAD_Z, dec, inc);
        this.head.xRot += mix(from, to, HEAD_RX, dec, inc);
        this.head.yRot += mix(from, to, HEAD_RY, dec, inc);
        this.head.zRot += mix(from, to, HEAD_RZ, dec, inc);
        this.leftEar.yRot += mix(from, to, LEAR_RY, dec, inc);
        this.leftEar.zRot += mix(from, to, LEAR_RZ, dec, inc);
        this.rightEar.yRot += mix(from, to, REAR_RY, dec, inc);
        this.rightEar.zRot += mix(from, to, REAR_RZ, dec, inc);
        this.leftArm.y += mix(from, to, LARM_Y, dec, inc);
        this.leftArm.xRot += mix(from, to, LARM_RX, dec, inc);
        this.leftArm.zRot += mix(from, to, LARM_RZ, dec, inc);
        this.rightArm.y += mix(from, to, RARM_Y, dec, inc);
        this.rightArm.xRot += mix(from, to, RARM_RX, dec, inc);
        this.rightArm.zRot += mix(from, to, RARM_RZ, dec, inc);
        this.leftLeg.y += mix(from, to, LLEG_Y, dec, inc);
        this.leftLeg.z += mix(from, to, LLEG_Z, dec, inc);
        this.leftLeg.xRot += mix(from, to, LLEG_RX, dec, inc);
        this.rightLeg.y += mix(from, to, RLEG_Y, dec, inc);
        this.rightLeg.z += mix(from, to, RLEG_Z, dec, inc);
        this.rightLeg.xRot += mix(from, to, RLEG_RX, dec, inc);
    }

    private static float mix(float[] from, float[] to, int channel, float dec, float inc) {
        return dec * from[channel] + inc * to[channel];
    }

    private static Clip ears() {
        return new Clip(new int[] {2, 4, 6, 8, 10, 12, 19}, new float[][] {
            pose().rot(HEAD_RZ, 10)
                    .rot(REAR_RY, 25)
                    .rot(REAR_RZ, 40)
                    .rot(LEAR_RY, -25)
                    .rot(LEAR_RZ, -40)
                    .get(),
            pose().rot(HEAD_RZ, -10).get(),
            pose().rot(HEAD_RZ, 10)
                    .rot(REAR_RY, 5)
                    .rot(REAR_RZ, -40)
                    .rot(LEAR_RY, -5)
                    .rot(LEAR_RZ, 40)
                    .get(),
            pose().rot(HEAD_RZ, -10)
                    .rot(REAR_RY, 25)
                    .rot(REAR_RZ, 40)
                    .rot(LEAR_RY, -25)
                    .rot(LEAR_RZ, -40)
                    .get(),
            pose().rot(HEAD_RZ, 10).get(),
            pose().rot(REAR_RY, 5)
                    .rot(REAR_RZ, -40)
                    .rot(LEAR_RY, -5)
                    .rot(LEAR_RZ, 40)
                    .get(),
            ZERO
        });
    }

    private static Clip eat() {
        float[] down = graze(0.0F, 0.0F, 0.0D);
        float[] bob = graze(1.0F, 1.0F, 10.0D);
        return new Clip(new int[] {5, 10, 15, 20, 25, 30, 35}, new float[][] {down, bob, down, bob, down, bob, ZERO});
    }

    private static float[] graze(float headY, float headZ, double headX) {
        return pose().rot(BODY_RX, 10)
                .rot(RLEG_RX, -10)
                .pos(RLEG_Y, 1.8F)
                .pos(RLEG_Z, -2.0F)
                .rot(LLEG_RX, -10)
                .pos(LLEG_Y, 1.8F)
                .pos(LLEG_Z, -2.0F)
                .rot(RARM_RX, -10)
                .pos(RARM_Y, -3.0F)
                .rot(LARM_RX, -10)
                .pos(LARM_Y, -3.0F)
                .rot(HEAD_RX, 30.0D + headX)
                .pos(HEAD_Y, -4.0F + headY)
                .pos(HEAD_Z, -2.0F + headZ)
                .get();
    }

    private static Clip fling() {
        float[] windup = pose().pos(BODY_Y, 1.0F)
                .pos(BODY_Z, -2.0F)
                .rot(BODY_RX, 10)
                .pos(LARM_Y, -1.0F)
                .pos(RARM_Y, -1.0F)
                .pos(RLEG_Y, 1.0F)
                .pos(LLEG_Y, 1.0F)
                .rot(LLEG_RX, -10)
                .rot(RLEG_RX, -10)
                .rot(HEAD_RX, 20)
                .rot(RARM_RX, -50)
                .rot(RARM_RZ, 5)
                .rot(LARM_RX, -50)
                .rot(LARM_RZ, -5)
                .get();
        float[] toss = pose().rot(HEAD_RX, -60).get();
        return new Clip(new int[] {5, 8, 10, 15}, new float[][] {windup, toss, toss, ZERO});
    }

    private static Clip slash() {
        float[] right = pose().pos(BODY_Z, 5.0F)
                .rot(RLEG_RX, -30)
                .rot(LLEG_RX, -30)
                .rot(RARM_RX, -30)
                .rot(LARM_RX, -30)
                .pos(HEAD_Z, -4.0F)
                .rot(HEAD_RX, 40)
                .rot(HEAD_RY, 45)
                .rot(HEAD_RZ, 70)
                .get();
        float[] across = pose().pos(BODY_Z, -2.0F)
                .pos(HEAD_Z, -2.0F)
                .rot(HEAD_RX, -20)
                .rot(HEAD_RY, -45)
                .rot(HEAD_RZ, -50)
                .get();
        float[] left = pose().pos(HEAD_Z, -4.0F)
                .rot(HEAD_RX, 40)
                .rot(HEAD_RY, -45)
                .rot(HEAD_RZ, -70)
                .get();
        float[] back = pose().pos(BODY_Z, -2.0F)
                .pos(HEAD_Z, -2.0F)
                .rot(HEAD_RX, -20)
                .rot(HEAD_RY, 45)
                .rot(HEAD_RZ, 50)
                .get();
        return new Clip(new int[] {5, 10, 15, 20, 25, 30}, new float[][] {right, across, left, back, back, ZERO});
    }

    private static Pose pose() {
        return new Pose();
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

    private static void bob(ModelPart part, float speed, float degree, boolean bounce, float time, float amount) {
        float wave = Mth.sin(time * speed) * amount * degree;
        part.y += bounce ? -Mth.abs(wave) : wave - amount * degree;
    }

    private record Clip(int[] ends, float[][] poses) {}

    private static final class Pose {
        private final float[] values = new float[CHANNELS];

        private Pose pos(int channel, float units) {
            this.values[channel] = units;
            return this;
        }

        private Pose rot(int channel, double degrees) {
            this.values[channel] = (float) Math.toRadians(degrees);
            return this;
        }

        private float[] get() {
            return this.values;
        }
    }
}
