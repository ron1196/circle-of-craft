package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.NotNull;

public class HyenaModel<T extends Mob> extends EntityModel<T> {

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart body1;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart tail;
    private final ModelPart ear1;
    private final ModelPart ear2;
    private final ModelPart leg1;
    private final ModelPart leg2;
    private final ModelPart leg3;
    private final ModelPart leg4;

    public HyenaModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("Body");
        this.body1 = this.body.getChild("Body1");
        this.neck = this.body1.getChild("Neck");
        this.head = this.neck.getChild("head");
        this.tail = this.body1.getChild("tail");
        this.ear1 = this.head.getChild("Ear1");
        this.ear2 = this.head.getChild("Ear2");
        this.leg1 = this.body.getChild("Leg1");
        this.leg2 = this.body.getChild("Leg2");
        this.leg3 = this.body.getChild("Leg3");
        this.leg4 = this.body.getChild("Leg4");
    }

    public static LayerDefinition createBodyLayer() {
        return createLayer(true);
    }

    public static LayerDefinition createSkeletalLayer() {
        return createLayer(false);
    }

    public static LayerDefinition createHeadLayer() {
        return createDetachedHead(0.0F);
    }

    public static LayerDefinition createGroundHeadLayer() {
        return createDetachedHead(24.0F);
    }

    private static LayerDefinition createDetachedHead(float y) {
        MeshDefinition mesh = new MeshDefinition();
        addHead(mesh.getRoot(), 0.0F, y, 0.0F);
        return LayerDefinition.create(mesh, 64, 64);
    }

    private static LayerDefinition createLayer(boolean fur) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();
        PartDefinition root =
                parts.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body =
                root.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset(0.0F, -10.0F, 0.0F));
        PartDefinition body1 =
                body.addOrReplaceChild("Body1", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, 0.0F));

        body1.addOrReplaceChild(
                "torso",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4.5F, -4.0F, -2.5F, 9.0F, 8.0F, 8.0F)
                        .texOffs(21, 25)
                        .addBox(-4.0F, 4.0F, -2.5F, 8.0F, 7.0F, 7.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 82.5F * Mth.DEG_TO_RAD, 0.0F, 0.0F));

        if (fur) {
            body1.addOrReplaceChild(
                    "bodyMane",
                    CubeListBuilder.create().texOffs(4, 20).addBox(-1.0F, -9.25F, -5.0F, 2.0F, 4.0F, 8.0F),
                    PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -7.5F * Mth.DEG_TO_RAD, 0.0F, 0.0F));
        }

        body1.addOrReplaceChild(
                "tail",
                CubeListBuilder.create().texOffs(0, 46).addBox(-1.0F, -0.007F, -0.942F, 2.0F, 9.0F, 2.0F),
                PartPose.offsetAndRotation(0.0F, -2.25F, 10.5F, 35.0F * Mth.DEG_TO_RAD, 0.0F, 0.0F));

        PartDefinition neck =
                body1.addOrReplaceChild("Neck", CubeListBuilder.create(), PartPose.offset(0.0F, -2.5F, -3.0F));
        neck.addOrReplaceChild(
                "neckBase",
                CubeListBuilder.create().texOffs(0, 33).addBox(-3.5F, -5.5F, -5.0F, 7.0F, 7.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, 2.0F, -1.0F, -7.5F * Mth.DEG_TO_RAD, 0.0F, 0.0F));
        if (fur) {
            neck.addOrReplaceChild(
                    "neckMane",
                    CubeListBuilder.create().texOffs(42, 0).addBox(-0.98F, -7.25F, -5.25F, 2.0F, 4.0F, 4.0F),
                    PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -7.5F * Mth.DEG_TO_RAD, 0.0F, 0.0F));
        }

        addHead(neck, 0.0F, -1.25F, -6.0F);

        body.addOrReplaceChild(
                "Leg4",
                CubeListBuilder.create().texOffs(36, 40).addBox(0.0F, -1.0F, -1.5F, 2.0F, 9.0F, 3.0F),
                PartPose.offset(-3.0F, 2.0F, 9.0F));
        body.addOrReplaceChild(
                "Leg3",
                CubeListBuilder.create().texOffs(26, 40).addBox(0.0F, -1.0F, -1.5F, 2.0F, 9.0F, 3.0F),
                PartPose.offset(1.0F, 2.0F, 9.0F));
        body.addOrReplaceChild(
                "Leg2",
                CubeListBuilder.create().texOffs(36, 39).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 10.0F, 3.0F),
                PartPose.offset(-2.0F, 0.0F, -2.25F));
        body.addOrReplaceChild(
                "Leg1",
                CubeListBuilder.create().texOffs(26, 39).addBox(-1.0F, -1.0F, -1.5F, 2.0F, 10.0F, 3.0F),
                PartPose.offset(2.0F, 1.0F, -2.25F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    private static PartDefinition addHead(PartDefinition parent, float x, float y, float z) {
        PartDefinition head = parent.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(36, 11)
                        .addBox(-4.0F, -3.0F, -4.0F, 8.0F, 7.0F, 6.0F)
                        .texOffs(7, 53)
                        .addBox(-2.0F, 1.0F, -9.0F, 4.0F, 3.0F, 5.0F),
                PartPose.offset(x, y, z));
        head.addOrReplaceChild(
                "Ear1",
                CubeListBuilder.create().texOffs(52, 46).addBox(-1.0F, -3.0F, -0.75F, 4.0F, 5.0F, 1.0F),
                PartPose.offset(3.0F, -3.0F, -0.25F));
        head.addOrReplaceChild(
                "Ear2",
                CubeListBuilder.create().texOffs(53, 32).addBox(-3.0F, -3.0F, -0.75F, 4.0F, 5.0F, 1.0F),
                PartPose.offset(-3.0F, -3.0F, -0.25F));
        return head;
    }

    @Override
    public void setupAnim(
            @NotNull T entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.root.getAllParts().forEach(ModelPart::resetPose);
        float speed = Mth.clamp(limbSwingAmount, 0.0F, 1.0F);
        float charge = 0.0F;
        if (entity.getTarget() != null) {
            charge = Mth.clamp((speed - 0.15F) / 0.35F, 0.0F, 1.0F);
        }
        float walk = speed * (1.0F - charge);
        if (charge > 0.0F) {
            applyCharge(limbSwing * 0.55F, charge);
        }
        if (walk > 0.0F) {
            applyWalk(limbSwing * 0.45F, walk);
        }
        applyIdle(ageInTicks / 20.0F, (1.0F - speed) * (1.0F - charge));
        this.neck.xRot += headPitch * Mth.DEG_TO_RAD;
        this.neck.yRot += netHeadYaw * Mth.DEG_TO_RAD;
        float moving = Mth.clamp(limbSwingAmount * 1.4F, 0.0F, 1.0F);
        float ear = Mth.sin(ageInTicks * 0.12F) * 0.06F * (1.0F - moving);
        ear += Mth.sin(limbSwing * 0.7F) * 0.12F * moving;
        this.ear1.zRot += ear;
        this.ear2.zRot -= ear;
        this.ear1.xRot += -0.18F * moving;
        this.ear2.xRot += -0.18F * moving;
    }

    private void applyIdle(float time, float scale) {
        this.body1.y += lift(time, 3.75F, HyenaAnimation.IDLE_BOB_TIME, HyenaAnimation.IDLE_BOB) * scale;
    }

    private void applyWalk(float time, float scale) {
        this.leg4.xRot += deg(time, 1.25F, HyenaAnimation.WALK_LEG4_TIME, HyenaAnimation.WALK_LEG4) * scale;
        this.leg4.y += lift(time, 1.25F, HyenaAnimation.WALK_LEG4_POS_TIME, HyenaAnimation.WALK_LEG4_POS) * scale;
        this.leg3.xRot += deg(time, 1.25F, HyenaAnimation.WALK_LEG3_TIME, HyenaAnimation.WALK_LEG3) * scale;
        this.leg3.y += lift(time, 1.25F, HyenaAnimation.WALK_LEG3_POS_TIME, HyenaAnimation.WALK_LEG3_POS) * scale;
        this.leg2.xRot += deg(time, 1.25F, HyenaAnimation.WALK_LEG4_TIME, HyenaAnimation.WALK_LEG4) * scale;
        this.leg2.y += lift(time, 1.25F, HyenaAnimation.WALK_LEG4_POS_TIME, HyenaAnimation.WALK_LEG4_POS) * scale;
        this.leg1.xRot += deg(time, 1.25F, HyenaAnimation.WALK_LEG1_TIME, HyenaAnimation.WALK_LEG1) * scale;
        this.leg1.y += lift(time, 1.25F, HyenaAnimation.WALK_LEG3_POS_TIME, HyenaAnimation.WALK_LEG3_POS) * scale;
        this.tail.yRot += deg(time, 1.25F, HyenaAnimation.WALK_TAIL_TIME, HyenaAnimation.WALK_TAIL) * scale;
        this.body1.zRot += deg(time, 1.25F, HyenaAnimation.WALK_BODY_TIME, HyenaAnimation.WALK_BODY_ROLL) * scale;
        this.body1.y += lift(time, 1.25F, HyenaAnimation.WALK_BODY_POS_TIME, HyenaAnimation.WALK_BODY_POS) * scale;
    }

    private void applyCharge(float time, float scale) {
        this.body1.xRot += deg(time, 0.48F, HyenaAnimation.RUN_TIME, HyenaAnimation.RUN_BODY) * scale;
        this.body1.y += lift(time, 0.48F, HyenaAnimation.RUN_TIME, HyenaAnimation.RUN_BODY_Y) * scale;
        this.tail.xRot += deg(time, 0.48F, HyenaAnimation.RUN_TIME, HyenaAnimation.RUN_TAIL) * scale;
        this.neck.xRot += deg(time, 0.48F, HyenaAnimation.RUN_TIME, HyenaAnimation.RUN_NECK) * scale;
        this.head.xRot += deg(time, 0.48F, HyenaAnimation.RUN_TIME, HyenaAnimation.RUN_HEAD) * scale;
        this.leg1.xRot += deg(time, 0.48F, HyenaAnimation.RUN_LEG1_TIME, HyenaAnimation.RUN_LEG1) * scale;
        this.leg1.y += lift(time, 0.48F, HyenaAnimation.RUN_TIME, HyenaAnimation.RUN_LEG1_Y) * scale;
        this.leg2.xRot += deg(time, 0.48F, HyenaAnimation.RUN_TIME, HyenaAnimation.RUN_LEG2) * scale;
        this.leg2.y += lift(time, 0.48F, HyenaAnimation.RUN_TIME, HyenaAnimation.RUN_LEG2_Y) * scale;
        this.leg3.xRot += deg(time, 0.48F, HyenaAnimation.RUN_TIME, HyenaAnimation.RUN_LEG3) * scale;
        this.leg3.y += lift(time, 0.48F, HyenaAnimation.RUN_HIND_POS_TIME, HyenaAnimation.RUN_HIND_Y) * scale;
        this.leg4.xRot += deg(time, 0.48F, HyenaAnimation.RUN_TIME, HyenaAnimation.RUN_LEG4) * scale;
        this.leg4.y += lift(time, 0.48F, HyenaAnimation.RUN_HIND_POS_TIME, HyenaAnimation.RUN_HIND_Y) * scale;
    }

    private static float deg(float time, float length, float[] times, float[] values) {
        return HyenaAnimation.sample(time, length, times, values) * Mth.DEG_TO_RAD;
    }

    private static float lift(float time, float length, float[] times, float[] values) {
        return -HyenaAnimation.sample(time, length, times, values);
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
