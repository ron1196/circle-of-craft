package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.ron1196.circleofcraft.entity.animal.DikDikEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

/** Gazelle mesh and gait. Horns are hidden unless the dik-dik is an adult male. */
public class DikDikModel extends EntityModel<DikDikEntity> {

    private static final float[] TAIL_T = {0F, 2F, 4F, 6F, 8F, 10F, 12F, 14F};
    private static final float[] TAIL_Z = {0F, 50F, 0F, -50F, 50F, 0F, -50F, 0F};

    private static final float[] EAR_T = {0F, 2F, 4F, 6F, 8F, 10F, 12F, 19F};
    private static final float[] EAR_NECK_X = {0F, 25F, 25F, 25F, 25F, 25F, 0F, 0F};
    private static final float[] EAR_NECK_Y = {0F, 20F, -20F, 20F, -20F, 20F, 0F, 0F};
    private static final float[] EAR_HEAD_X = {0F, 5F, 5F, 5F, 5F, 5F, 0F, 0F};
    private static final float[] EAR_HEAD_Z = {0F, 10F, -10F, 10F, -10F, 10F, 0F, 0F};
    private static final float[] EAR_BODY_Y = {0F, 5F, -5F, 5F, -5F, 5F, -5F, 0F};
    private static final float[] EAR_R_Y = {0F, 25F, 0F, 5F, 25F, 0F, 5F, 0F};
    private static final float[] EAR_R_Z = {0F, 40F, 0F, -40F, 40F, 0F, -40F, 0F};
    private static final float[] EAR_L_Y = {0F, -25F, 0F, -5F, -25F, 0F, -5F, 0F};
    private static final float[] EAR_L_Z = {0F, -40F, 0F, 40F, -40F, 0F, 40F, 0F};

    private static final float[] EAT_T = {0F, 5F, 9F, 13F, 17F, 21F, 25F, 30F};
    private static final float[] EAT_NECK_X = {0F, 100F, 120F, 100F, 120F, 100F, 120F, 0F};
    private static final float[] EAT_HEAD_X = {0F, -40F, -50F, -40F, -50F, -40F, -50F, 0F};
    private static final float[] EAT_POSE = {0F, 1F, 1F, 1F, 1F, 1F, 1F, 0F};

    private final ModelPart body;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart earL;
    private final ModelPart earR;
    private final ModelPart hornL;
    private final ModelPart hornR;
    private final ModelPart tail;
    private final ModelPart frontLegR;
    private final ModelPart frontLegL;
    private final ModelPart backLegL;
    private final ModelPart backLegR;

    public DikDikModel(ModelPart root) {
        this.body = root.getChild("body");
        this.neck = this.body.getChild("neck");
        this.head = this.neck.getChild("head");
        this.earL = this.head.getChild("earL");
        this.earR = this.head.getChild("earR");
        this.hornL = this.head.getChild("hornL");
        this.hornR = this.head.getChild("hornR");
        this.tail = this.body.getChild("tail");
        this.frontLegR = this.body.getChild("frontlegR");
        this.frontLegL = this.body.getChild("frontlegL");
        this.backLegL = this.body.getChild("backlegL");
        this.backLegR = this.body.getChild("backlegR");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -16.8F, -9.0F, 8.0F, 8.0F, 18.0F),
                PartPose.offset(0.0F, 20.8F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild(
                "neck",
                CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -7.0F, -2.0F, 4.0F, 9.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, -14.8F, -8.0F, 0.2618F, 0.0F, 0.0F));
        PartDefinition head = neck.addOrReplaceChild(
                "head",
                CubeListBuilder.create().texOffs(0, 27).addBox(-2.5F, -4.0F, -3.0F, 5.0F, 5.0F, 5.0F),
                PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, -0.2618F, 0.0F, 0.0F));
        head.addOrReplaceChild(
                "earL",
                CubeListBuilder.create().texOffs(0, 38).addBox(-0.5F, -3.7F, -0.5F, 2.0F, 4.0F, 1.0F),
                PartPose.offsetAndRotation(1.5F, -3.3F, 0.5F, -0.2618F, -0.5236F, 0.6109F));
        head.addOrReplaceChild(
                "earR",
                CubeListBuilder.create().texOffs(0, 38).addBox(-1.5F, -3.7F, -0.5F, 2.0F, 4.0F, 1.0F, true),
                PartPose.offsetAndRotation(-1.5F, -3.3F, 0.5F, -0.2618F, 0.5236F, -0.6109F));
        head.addOrReplaceChild(
                "snout",
                CubeListBuilder.create().texOffs(34, 27).addBox(-1.5F, -1.5F, -3.1F, 3.0F, 3.0F, 3.0F),
                PartPose.offset(0.0F, -0.5F, -2.9F));
        head.addOrReplaceChild(
                "hornL",
                CubeListBuilder.create().texOffs(35, 0).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 9.0F, 2.0F),
                PartPose.offsetAndRotation(1.3F, -3.4F, -1.9F, -0.2618F, 0.0F, 0.2618F));
        head.addOrReplaceChild(
                "hornR",
                CubeListBuilder.create().texOffs(35, 0).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 9.0F, 2.0F, true),
                PartPose.offsetAndRotation(-1.3F, -3.4F, -1.9F, -0.2618F, 0.0F, -0.2618F));
        body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create().texOffs(35, 12).addBox(-2.0F, 0.0F, 0.0F, 4.0F, 5.0F, 0.0F),
                PartPose.offsetAndRotation(0.0F, -13.8F, 9.0F, 0.3491F, 0.0F, 0.0F));
        body.addOrReplaceChild(
                "frontlegR",
                CubeListBuilder.create().texOffs(34, 34).addBox(-6.5F, -2.0F, -1.5F, 3.0F, 12.0F, 3.0F, true),
                PartPose.offset(2.5F, -6.8F, -6.5F));
        body.addOrReplaceChild(
                "frontlegL",
                CubeListBuilder.create().texOffs(34, 34).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 12.0F, 3.0F),
                PartPose.offset(2.5F, -6.8F, -6.5F));
        body.addOrReplaceChild(
                "backlegL",
                CubeListBuilder.create().texOffs(21, 27).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 12.0F, 3.0F),
                PartPose.offset(2.5F, -7.8F, 7.5F));
        body.addOrReplaceChild(
                "backlegR",
                CubeListBuilder.create().texOffs(21, 27).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 12.0F, 3.0F, true),
                PartPose.offset(-2.5F, -7.8F, 7.5F));
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(
            @NotNull DikDikEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.body.getAllParts().forEach(ModelPart::resetPose);
        boolean horns = entity.isMale() && !entity.isBaby();
        this.hornL.visible = horns;
        this.hornR.visible = horns;
        // Gazelle horns are long spears. Dik-dik horns are short spikes on the same pivot.
        this.hornL.xScale = this.hornR.xScale = 0.55F;
        this.hornL.yScale = this.hornR.yScale = 0.35F;
        this.hornL.zScale = this.hornR.zScale = 0.55F;

        float runSpeed = 0.7F;
        float runDegree = 0.7F;
        float walkSpeed = 0.7F;
        float walkDegree = 0.4F;
        float idleSpeed = 0.05F;
        float idleDegree = 0.1F;
        float look = 1.0F / 2.0F;
        this.neck.yRot += netHeadYaw * Mth.DEG_TO_RAD * look;
        this.neck.xRot += headPitch * Mth.DEG_TO_RAD * look;
        this.head.yRot += netHeadYaw * Mth.DEG_TO_RAD * look;
        this.head.xRot += headPitch * Mth.DEG_TO_RAD * look;
        walk(this.neck, idleSpeed, idleDegree, false, 0.0F, 0.0F, ageInTicks, 1.0F);
        flap(this.tail, idleSpeed * 3.0F, idleDegree, false, 1.0F, 0.0F, ageInTicks, 1.0F);
        walk(this.head, idleSpeed, -idleDegree, false, 0.5F, 0.0F, ageInTicks, 1.0F);

        boolean running = entity.isSprinting() || entity.getDeltaMovement().horizontalDistanceSqr() > 0.12D;
        if (running) {
            walk(this.body, runSpeed, runDegree * 0.2F, true, 0.0F, 0.0F, limbSwing, limbSwingAmount);
            walk(this.neck, runSpeed, runDegree * 0.2F, true, 1.0F, 0.0F, limbSwing, limbSwingAmount);
            walk(this.frontLegR, runSpeed, runDegree * 1.2F, true, 0.0F, 0.0F, limbSwing, limbSwingAmount);
            walk(this.frontLegL, runSpeed, runDegree * 1.2F, true, 0.0F, 0.0F, limbSwing, limbSwingAmount);
            bob(this.frontLegR, runSpeed, runDegree * 2.0F, true, limbSwing, limbSwingAmount);
            bob(this.frontLegL, runSpeed, runDegree * 2.0F, true, limbSwing, limbSwingAmount);
            walk(this.backLegR, runSpeed, runDegree * 1.2F, false, 0.0F, 0.0F, limbSwing, limbSwingAmount);
            walk(this.backLegL, runSpeed, runDegree * 1.2F, false, 0.0F, 0.0F, limbSwing, limbSwingAmount);
            flap(this.backLegR, runSpeed, runDegree * 0.2F, true, 0.0F, -0.2F, limbSwing, limbSwingAmount);
            flap(this.backLegL, runSpeed, runDegree * 0.2F, false, 0.0F, -0.2F, limbSwing, limbSwingAmount);
            bob(this.body, runSpeed, runDegree * 8.0F, false, limbSwing, limbSwingAmount);
        } else {
            walk(this.body, walkSpeed, walkDegree * 0.05F, true, 0.0F, 0.0F, limbSwing, limbSwingAmount);
            walk(this.neck, walkSpeed, walkDegree * 0.5F, true, 1.0F, 0.0F, limbSwing, limbSwingAmount);
            walk(this.head, walkSpeed, -walkDegree * 0.5F, true, 1.0F, 0.0F, limbSwing, limbSwingAmount);
            walk(this.frontLegR, walkSpeed, walkDegree * 1.2F, true, 0.0F, 0.0F, limbSwing, limbSwingAmount);
            walk(this.frontLegL, walkSpeed, walkDegree * 1.2F, false, 0.0F, 0.0F, limbSwing, limbSwingAmount);
            walk(this.backLegR, walkSpeed, walkDegree * 1.2F, false, 0.0F, 0.0F, limbSwing, limbSwingAmount);
            walk(this.backLegL, walkSpeed, walkDegree * 1.2F, true, 0.0F, 0.0F, limbSwing, limbSwingAmount);
        }
        playClip(entity, ageInTicks - entity.tickCount);
    }

    private void playClip(DikDikEntity entity, float partial) {
        float age = entity.tickCount - entity.getAnimStart() + partial;
        if (age < 0.0F) {
            return;
        }
        switch (entity.getAnim()) {
            case DikDikEntity.ANIM_TAIL -> this.tail.zRot += deg(sample(age, TAIL_T, TAIL_Z));
            case DikDikEntity.ANIM_EARS -> {
                this.neck.xRot += deg(sample(age, EAR_T, EAR_NECK_X));
                this.neck.yRot += deg(sample(age, EAR_T, EAR_NECK_Y));
                this.head.xRot += deg(sample(age, EAR_T, EAR_HEAD_X));
                this.head.zRot += deg(sample(age, EAR_T, EAR_HEAD_Z));
                this.body.yRot += deg(sample(age, EAR_T, EAR_BODY_Y));
                this.earR.yRot += deg(sample(age, EAR_T, EAR_R_Y));
                this.earR.zRot += deg(sample(age, EAR_T, EAR_R_Z));
                this.earL.yRot += deg(sample(age, EAR_T, EAR_L_Y));
                this.earL.zRot += deg(sample(age, EAR_T, EAR_L_Z));
            }
            case DikDikEntity.ANIM_EAT -> {
                float pose = sample(age, EAT_T, EAT_POSE);
                this.neck.xRot += deg(sample(age, EAT_T, EAT_NECK_X));
                this.head.xRot += deg(sample(age, EAT_T, EAT_HEAD_X));
                this.body.xRot += deg(10.0F * pose);
                this.body.y += 2.0F * pose;
                this.neck.y += pose;
                this.backLegL.xRot += deg(-10.0F * pose);
                this.backLegR.xRot += deg(-10.0F * pose);
                this.backLegL.y += -1.0F * pose;
                this.backLegR.y += -1.0F * pose;
                this.frontLegL.xRot += deg(-10.0F * pose);
                this.frontLegR.xRot += deg(-10.0F * pose);
                this.frontLegL.y += -3.0F * pose;
                this.frontLegR.y += -3.0F * pose;
                this.frontLegL.x += 0.1F * pose;
                this.frontLegR.x += -0.1F * pose;
            }
            default -> {}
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
        this.body.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    private static float deg(float degrees) {
        return degrees * Mth.DEG_TO_RAD;
    }

    private static float sample(float time, float[] ticks, float[] values) {
        if (time <= ticks[0]) {
            return values[0];
        }
        for (int i = 1; i < ticks.length; i++) {
            if (time <= ticks[i]) {
                float along = (time - ticks[i - 1]) / (ticks[i] - ticks[i - 1]);
                return values[i - 1] + (values[i] - values[i - 1]) * along;
            }
        }
        return values[values.length - 1];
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
}
