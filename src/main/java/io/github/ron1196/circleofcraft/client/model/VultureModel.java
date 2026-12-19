package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.ron1196.circleofcraft.entity.hostile.VultureEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;

/**
 * Naturalist's vulture mesh, with long walking legs. On the ground the body is tilted up, the head points forward, and
 * the wings hang straight down from the shoulders and stop short of the ground. Standing idles with a slow
 * breath. Walking bobs the body, darts the head, and lifts each foot. In the air the wings beat and the body follows
 * the flight path.
 */
public class VultureModel<T extends Mob> extends EntityModel<T> {

    /** Puts the feet on the bottom of the 1.5-block hitbox. */
    private static final float BODY_Y = 10.02F;

    private static final float DEG = (float) Math.PI / 180F;
    /** Negative pitch lifts the chest and head and drops the tail. */
    private static final float GROUND_BODY = -45.0F * DEG;

    /** World pitch of the neck. Zero keeps the beak pointing forward while the body tilts up. */
    private static final float GROUND_NECK = 0.0F;

    private static final float GROUND_TAIL = -15.0F * DEG;

    private final ModelPart body;
    private final ModelPart tail;
    private final ModelPart neck;
    private final ModelPart wingLeft;
    private final ModelPart wingRight;
    private final ModelPart tipLeft;
    private final ModelPart tipRight;
    private final ModelPart legLeft;
    private final ModelPart legRight;

    public VultureModel(ModelPart root) {
        this.body = root.getChild("body");
        this.tail = this.body.getChild("tail");
        this.neck = this.body.getChild("neck");
        this.wingLeft = this.body.getChild("left_wing");
        this.wingRight = this.body.getChild("right_wing");
        this.tipLeft = this.wingLeft.getChild("left_wing_tip");
        this.tipRight = this.wingRight.getChild("right_wing_tip");
        this.legLeft = this.body.getChild("leg_left");
        this.legRight = this.body.getChild("leg_right");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(21, 14)
                        .mirror()
                        .addBox(-3.5F, -2.0F, -4.5F, 7.0F, 4.0F, 9.0F, new CubeDeformation(0.01F))
                        .mirror(false),
                PartPose.offset(0.0F, BODY_Y, -3.5F));

        body.addOrReplaceChild(
                "leg_right",
                CubeListBuilder.create().texOffs(48, 48).addBox(-1.0F, -0.4F, -1.0F, 2.0F, 12.4F, 2.0F),
                PartPose.offset(-1.5F, 2.3F, 2.8F));
        body.addOrReplaceChild(
                "leg_left",
                CubeListBuilder.create().texOffs(48, 48).addBox(-1.0F, -0.4F, -1.0F, 2.0F, 12.4F, 2.0F),
                PartPose.offset(1.5F, 2.3F, 2.8F));

        body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create().texOffs(0, 23).addBox(-3.0F, 0.0F, 0.0F, 5.0F, 2.0F, 8.0F),
                PartPose.offset(0.5F, -2.0F, 4.5F));

        body.addOrReplaceChild(
                "neck",
                CubeListBuilder.create()
                        .texOffs(0, 35)
                        .addBox(-2.0F, -1.25F, -4.0F, 3.0F, 3.0F, 6.0F)
                        .texOffs(27, 27)
                        .addBox(-2.5F, -4.25F, -8.0F, 4.0F, 4.0F, 5.0F)
                        .texOffs(17, 34)
                        .addBox(-1.0F, -3.25F, -11.0F, 1.0F, 3.0F, 3.0F),
                PartPose.offset(0.5F, 2.25F, -4.5F));

        PartDefinition wingRight = body.addOrReplaceChild(
                "right_wing",
                CubeListBuilder.create().texOffs(0, 11).addBox(-6.0F, 0.0F, 0.0F, 6.0F, 2.0F, 9.0F),
                PartPose.offset(-3.5F, 0.0F, -4.5F));
        wingRight.addOrReplaceChild(
                "right_wing_tip",
                CubeListBuilder.create().texOffs(0, 0).addBox(-13.0F, 0.0F, 0.0F, 13.0F, 1.0F, 9.0F),
                PartPose.offset(-6.0F, 0.0F, 0.05F));

        PartDefinition wingLeft = body.addOrReplaceChild(
                "left_wing",
                CubeListBuilder.create()
                        .texOffs(0, 11)
                        .mirror()
                        .addBox(0.0F, 0.0F, 0.0F, 6.0F, 2.0F, 9.0F)
                        .mirror(false),
                PartPose.offset(3.5F, 0.0F, -4.5F));
        wingLeft.addOrReplaceChild(
                "left_wing_tip",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .mirror()
                        .addBox(0.0F, 0.0F, 0.0F, 13.0F, 1.0F, 9.0F)
                        .mirror(false),
                PartPose.offset(6.0F, 0.0F, 0.1F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(
            T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float fly = 0.0F;
        float swoop = 0.0F;
        float pitchDeg = -6.0F;
        boolean flying = false;
        if (entity instanceof VultureEntity vulture) {
            flying = vulture.isFlying();
            fly = vulture.getFlyAmount() * (1.0F - vulture.getPerchAmount());
            pitchDeg = -6.0F + vulture.getFlightPitch();
            if (vulture.getFlightPitch() < -4.0F) {
                swoop = Mth.clamp((-vulture.getFlightPitch() - 4.0F) / 14.0F, 0.0F, 1.0F);
            }
        }
        float grounded = 1.0F - fly;
        if (!flying && entity.onGround()) {
            fly = 0.0F;
            grounded = 1.0F;
        }

        float phase = ageInTicks * 0.2F;
        float flapDeg = Mth.sin(phase) * 18.0F;
        float tipDeg = Mth.sin(phase - 0.7F) * 12.0F;
        float flightBody = (pitchDeg + Mth.cos(phase) * 4.0F) * DEG;

        float step = limbSwing * 0.6662F;
        float walk = limbSwingAmount * grounded;
        float stride = Mth.cos(step) * walk;
        float plant = Mth.sin(step) * walk;
        // Only rises off the idle height, twice per stride, so the feet are not pushed into the ground.
        float bob = (Mth.cos(step * 2.0F) - 1.0F) * 0.4F * walk;
        float idle = grounded * (1.0F - Mth.clamp(limbSwingAmount * 3.0F, 0.0F, 1.0F));
        float breath = Mth.sin(ageInTicks * 0.1F) * idle;

        this.body.xRot = Mth.lerp(fly, GROUND_BODY, flightBody) + plant * 0.05F + breath * -2.4F * DEG;
        this.body.yRot = 0.0F;
        this.body.zRot = stride * 0.08F;
        this.body.x = stride * 0.35F;
        this.body.y = BODY_Y + bob + Mth.sin(phase) * 0.45F * fly - breath * 0.55F;
        this.body.z = -3.5F;

        float flightTail = (-8.0F + Mth.cos(phase) * -6.0F) * DEG;
        this.tail.xRot = Mth.lerp(fly, GROUND_TAIL, flightTail) - plant * 0.25F + breath * 3.0F * DEG;
        this.tail.yRot = stride * 0.2F;
        this.tail.zRot = 0.0F;
        this.tail.x = 0.5F;
        this.tail.y = -2.0F;
        this.tail.z = 4.5F;

        // Neck is a child, so its world pitch is body plus local. On the ground the head comes off the top of the
        // chest and points forward; in the air it returns to the chest and stays level.
        this.neck.xRot = Mth.lerp(fly, GROUND_NECK, 0.0F) - this.body.xRot;
        this.neck.yRot = netHeadYaw * DEG * 0.5F;
        this.neck.zRot = 0.0F;
        this.neck.x = 0.5F;
        this.neck.y = Mth.lerp(fly, -1.5F, 2.25F) - bob * 0.5F;
        this.neck.z = Mth.lerp(fly, -4.2F, -4.5F) - stride * 1.15F;
        this.neck.xRot += -(headPitch * DEG) * 0.35F
                + entity.attackAnim * 0.45F
                + plant * 0.22F
                + swoop * 0.28F
                + breath * -1.4F * DEG;

        poseWing(this.wingRight, this.tipRight, fly, true, flapDeg, tipDeg, flightBody, walk, step, breath);
        poseWing(this.wingLeft, this.tipLeft, fly, false, flapDeg, tipDeg, flightBody, walk, step, breath);

        float swing = stride * 1.6F;
        float liftRight = Math.max(plant, 0.0F) * 1.8F;
        float liftLeft = Math.max(-plant, 0.0F) * 1.8F;
        this.legRight.setPos(-1.5F, 2.3F - liftRight, 2.8F + stride * 0.8F);
        this.legLeft.setPos(1.5F, 2.3F - liftLeft, 2.8F - stride * 0.8F);
        this.legRight.xRot = Mth.lerp(fly, swing - this.body.xRot, 1.15F);
        this.legLeft.xRot = Mth.lerp(fly, -swing - this.body.xRot, 1.15F);
        this.legRight.yRot = 0.0F;
        this.legLeft.yRot = 0.0F;
        this.legRight.zRot = stride * 0.12F;
        this.legLeft.zRot = -stride * 0.12F;
    }

    /**
     * Folds the wing along the flank on the ground and opens it in the air. Takeoff blends the two rotations, because
     * the folded angles are far from the open ones and interpolating them directly spins the wing the long way around.
     */
    private static void poseWing(
            ModelPart wing,
            ModelPart tip,
            float fly,
            boolean right,
            float flapDeg,
            float tipDeg,
            float flightBody,
            float walk,
            float step,
            float breath) {
        float sign = right ? -1.0F : 1.0F;
        float flap = flapDeg * sign * DEG;
        float sway = Mth.sin(step) * (right ? 3.0F : -3.0F) * walk * DEG;
        float[] ground = mul(rotX(breath * 2.5F * DEG), mul(rotZ(sway), foldWorld(right)));
        float[] flight = mul(rotX(flightBody), rotZ(flap));
        float[] world = slerp(ground, flight, fly);
        applyEuler(wing, mul(rotX(-wingOwnerBody(flightBody, fly)), world));
        // Shoulder on the upper flank. Folded wings stop short of the ground and open to full span in the air.
        wing.x = Mth.lerp(fly, 5.6F * sign, 3.5F * sign) + breath * 0.2F * sign;
        wing.y = Mth.lerp(fly, 0.8F, 0.0F);
        wing.z = Mth.lerp(fly, -6.1F, -4.5F);
        wing.xScale = Mth.lerp(fly, 0.8F, 1.0F);
        wing.yScale = 1.0F;
        wing.zScale = Mth.lerp(fly, 0.9F, 1.0F);

        tip.xRot = 0.0F;
        tip.yRot = 0.0F;
        tip.zRot = Mth.lerp(fly, 0.0F, tipDeg * sign * DEG);
        tip.x = 6.0F * sign;
        tip.y = 0.0F;
        tip.z = right ? 0.05F : 0.1F;
        tip.xScale = 1.0F;
        tip.yScale = 1.0F;
        tip.zScale = 1.0F;
    }

    /** Body pitch at this moment of the takeoff blend. Matches the value written to the body part. */
    private static float wingOwnerBody(float flightBody, float fly) {
        return Mth.lerp(fly, GROUND_BODY, flightBody);
    }

    /** World rotation of a folded wing. The yaw cancels the body tilt so the feathers drop straight down. */
    private static float[] foldWorld(boolean right) {
        float yaw = right ? -GROUND_BODY : GROUND_BODY;
        float roll = (right ? -90.0F : 90.0F) * DEG;
        float[] local = mul(rotZ(roll), rotY(yaw));
        return mul(rotX(GROUND_BODY), local);
    }

    private static void applyEuler(ModelPart part, float[] m) {
        float cy = Mth.sqrt(m[0] * m[0] + m[3] * m[3]);
        if (cy > 1.0E-4F) {
            part.yRot = (float) Mth.atan2(-m[6], cy);
            part.zRot = (float) Mth.atan2(m[3], m[0]);
            part.xRot = (float) Mth.atan2(m[7], m[8]);
        } else {
            part.yRot = (float) Mth.atan2(-m[6], cy);
            part.zRot = 0.0F;
            part.xRot = (float) Mth.atan2(-m[5], m[4]);
        }
    }

    private static float[] rotX(float a) {
        float c = Mth.cos(a);
        float s = Mth.sin(a);
        return new float[] {1.0F, 0.0F, 0.0F, 0.0F, c, -s, 0.0F, s, c};
    }

    private static float[] rotY(float a) {
        float c = Mth.cos(a);
        float s = Mth.sin(a);
        return new float[] {c, 0.0F, s, 0.0F, 1.0F, 0.0F, -s, 0.0F, c};
    }

    private static float[] rotZ(float a) {
        float c = Mth.cos(a);
        float s = Mth.sin(a);
        return new float[] {c, -s, 0.0F, s, c, 0.0F, 0.0F, 0.0F, 1.0F};
    }

    private static float[] mul(float[] a, float[] b) {
        float[] o = new float[9];
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                o[row * 3 + col] = a[row * 3] * b[col] + a[row * 3 + 1] * b[3 + col] + a[row * 3 + 2] * b[6 + col];
            }
        }
        return o;
    }

    /** Short-arc blend of two rotations. {@code t} is 0 at {@code a} and 1 at {@code b}. */
    private static float[] slerp(float[] a, float[] b, float t) {
        if (t <= 0.0F) {
            return a;
        }
        if (t >= 1.0F) {
            return b;
        }
        float[] qa = quat(a);
        float[] qb = quat(b);
        float dot = qa[0] * qb[0] + qa[1] * qb[1] + qa[2] * qb[2] + qa[3] * qb[3];
        if (dot < 0.0F) {
            dot = -dot;
            qb[0] = -qb[0];
            qb[1] = -qb[1];
            qb[2] = -qb[2];
            qb[3] = -qb[3];
        }
        float x;
        float y;
        float z;
        float w;
        if (dot > 0.9995F) {
            x = qa[0] + (qb[0] - qa[0]) * t;
            y = qa[1] + (qb[1] - qa[1]) * t;
            z = qa[2] + (qb[2] - qa[2]) * t;
            w = qa[3] + (qb[3] - qa[3]) * t;
        } else {
            float theta = (float) Math.acos(Mth.clamp(dot, -1.0F, 1.0F));
            float sin = Mth.sin(theta);
            float wa = Mth.sin((1.0F - t) * theta) / sin;
            float wb = Mth.sin(t * theta) / sin;
            x = qa[0] * wa + qb[0] * wb;
            y = qa[1] * wa + qb[1] * wb;
            z = qa[2] * wa + qb[2] * wb;
            w = qa[3] * wa + qb[3] * wb;
        }
        float len = Mth.sqrt(x * x + y * y + z * z + w * w);
        return quatToMat(x / len, y / len, z / len, w / len);
    }

    private static float[] quat(float[] m) {
        float trace = m[0] + m[4] + m[8];
        float x;
        float y;
        float z;
        float w;
        if (trace > 0.0F) {
            float s = Mth.sqrt(trace + 1.0F) * 2.0F;
            w = 0.25F * s;
            x = (m[7] - m[5]) / s;
            y = (m[2] - m[6]) / s;
            z = (m[3] - m[1]) / s;
        } else if (m[0] > m[4] && m[0] > m[8]) {
            float s = Mth.sqrt(1.0F + m[0] - m[4] - m[8]) * 2.0F;
            w = (m[7] - m[5]) / s;
            x = 0.25F * s;
            y = (m[1] + m[3]) / s;
            z = (m[2] + m[6]) / s;
        } else if (m[4] > m[8]) {
            float s = Mth.sqrt(1.0F + m[4] - m[0] - m[8]) * 2.0F;
            w = (m[2] - m[6]) / s;
            x = (m[1] + m[3]) / s;
            y = 0.25F * s;
            z = (m[5] + m[7]) / s;
        } else {
            float s = Mth.sqrt(1.0F + m[8] - m[0] - m[4]) * 2.0F;
            w = (m[3] - m[1]) / s;
            x = (m[2] + m[6]) / s;
            y = (m[5] + m[7]) / s;
            z = 0.25F * s;
        }
        return new float[] {x, y, z, w};
    }

    private static float[] quatToMat(float x, float y, float z, float w) {
        return new float[] {
            1.0F - 2.0F * (y * y + z * z),
            2.0F * (x * y - z * w),
            2.0F * (x * z + y * w),
            2.0F * (x * y + z * w),
            1.0F - 2.0F * (x * x + z * z),
            2.0F * (y * z - x * w),
            2.0F * (x * z - y * w),
            2.0F * (y * z + x * w),
            1.0F - 2.0F * (x * x + y * y)
        };
    }

    @Override
    public void renderToBuffer(
            PoseStack poseStack,
            VertexConsumer buffer,
            int packedLight,
            int packedOverlay,
            float red,
            float green,
            float blue,
            float alpha) {
        this.body.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
