package io.github.ron1196.circleofcraft.client.model;

import io.github.ron1196.circleofcraft.entity.animal.ZazuEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class ZazuModel extends HierarchicalModel<ZazuEntity> {

    private static final float MODEL_SCALE = 0.4F;

    private final ModelPart root;
    private final ModelPart head;

    public ZazuModel(ModelPart bakedRoot) {
        this.root = bakedRoot.getChild("root");
        this.head = this.root.getChild("body").getChild("head");
        applyRootScale();
    }

    private void applyRootScale() {
        this.root.xScale = MODEL_SCALE;
        this.root.yScale = MODEL_SCALE;
        this.root.zScale = MODEL_SCALE;
    }

    private static PartDefinition joint(PartDefinition parent, String name, float x, float y, float z) {
        return parent.addOrReplaceChild(name, CubeListBuilder.create(), PartPose.offset(x, y, z));
    }

    private static PartDefinition joint(
            PartDefinition parent, String name, float x, float y, float z, float pitch, float yaw, float roll) {
        return parent.addOrReplaceChild(
                name, CubeListBuilder.create(), PartPose.offsetAndRotation(x, y, z, pitch, yaw, roll));
    }

    private static void box(
            PartDefinition parent,
            String name,
            int u,
            int v,
            float x,
            float y,
            float z,
            int width,
            int height,
            int depth,
            float pitch,
            float yaw,
            float roll) {
        CubeListBuilder shape = CubeListBuilder.create()
                .texOffs(u, v)
                .addBox(-width / 2.0F, -height / 2.0F, -depth / 2.0F, width, height, depth);
        parent.addOrReplaceChild(name, shape, PartPose.offsetAndRotation(x, y, z, pitch, yaw, roll));
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = joint(mesh.getRoot(), "root", 0.0F, 24.0F, 0.0F);
        PartDefinition body = joint(root, "body", 0.0F, -10.4F, 0.8F);
        box(body, "breast", 1, 1, 0.0F, 0.25F, -2.2F, 8, 8, 12, -0.1396263F, 0.0F, 0.0F);
        box(body, "rump", 95, 1, 0.02F, 0.11F, 3.65F, 7, 6, 8, 0.0698132F, 0.0F, 0.0F);
        box(body, "brisket", 127, 1, -0.024F, -2.18F, -4.96F, 7, 6, 7, -0.3141593F, 0.0F, 0.0F);
        box(body, "throat", 157, 1, 0.0F, -6.27F, -5.65F, 4, 9, 4, 0.0872665F, 0.0F, 0.0F);
        PartDefinition head = joint(body, "head", 0.0F, -10.44F, -6.16F);
        box(head, "skull", 193, 23, 0.0750491F, -2.6036422F, -0.4515696F, 7, 6, 6, -0.069876F, 0.2437388F, 0.0719431F);
        box(head, "eye_R", 1, 52, -3.12013F, -4.0637739F, -2.2108437F, 5, 7, 2, 0.0501766F, 0.8348457F, 0.1727348F);
        box(
                head,
                "brow_R",
                137,
                63,
                -3.0921003F,
                -7.3796622F,
                -2.2281385F,
                5,
                1,
                2,
                0.0511698F,
                0.8322678F,
                0.2371967F);
        box(
                head,
                "crest_base_R",
                95,
                52,
                -1.6010363F,
                -2.518457F,
                3.789902F,
                2,
                1,
                5,
                -0.1401113F,
                0.104133F,
                0.0695098F);
        box(
                head,
                "crest_tip_R",
                235,
                52,
                -1.5872281F,
                -2.721526F,
                5.7755436F,
                2,
                1,
                3,
                0.3659522F,
                0.0343298F,
                0.0683255F);
        box(head, "eye_L", 17, 52, 2.2246161F, -3.4179564F, -3.5434386F, 5, 7, 2, 0.0F, -0.3490659F, 0.0F);
        box(
                head,
                "brow_L",
                153,
                63,
                2.6398187F,
                -6.7059421F,
                -3.6572664F,
                5,
                1,
                2,
                -0.0309289F,
                -0.3493584F,
                -0.0461944F);
        box(
                head,
                "crest_base_L",
                111,
                52,
                3.5096454F,
                -2.1501428F,
                2.515666F,
                2,
                1,
                5,
                -0.1388823F,
                0.3833431F,
                0.0745527F);
        box(
                head,
                "crest_tip_L",
                1,
                63,
                4.4526684F,
                -2.2862456F,
                4.2696282F,
                2,
                1,
                3,
                0.3678369F,
                0.4531444F,
                0.0759645F);
        box(
                head,
                "bill_base",
                33,
                52,
                -0.6475224F,
                -2.7900403F,
                -3.5899881F,
                7,
                4,
                5,
                0.0697504F,
                0.2437388F,
                0.0719431F);
        box(
                head,
                "bill_arch",
                123,
                38,
                -1.5201173F,
                -3.2310612F,
                -7.092941F,
                6,
                5,
                5,
                -0.0000628F,
                0.2437388F,
                0.0719431F);
        box(
                head,
                "bill_bridge",
                59,
                52,
                -2.3325001F,
                -3.2336422F,
                -10.198661F,
                5,
                5,
                4,
                0.1395635F,
                0.2437388F,
                0.0719431F);
        box(
                head,
                "bill_tip",
                79,
                52,
                -2.8851972F,
                -2.6213612F,
                -12.4621879F,
                4,
                4,
                3,
                0.3140965F,
                0.2437388F,
                0.0719431F);
        box(
                head,
                "bill_hook",
                171,
                52,
                -3.3331958F,
                -1.6274943F,
                -13.7521238F,
                3,
                3,
                2,
                0.4013629F,
                0.2437388F,
                0.0719431F);
        box(
                head,
                "mouth_corner",
                127,
                52,
                -0.298194F,
                -0.9177589F,
                -1.4612662F,
                6,
                2,
                4,
                0.104657F,
                0.2437388F,
                0.0719431F);
        PartDefinition jaw =
                joint(head, "jaw", -0.1914467F, -0.7082705F, -0.9725745F, 0.0173905F, 0.2437388F, 0.0719431F);
        box(jaw, "jaw_hinge", 149, 52, 0.025F, 0.4F, -1.12F, 6, 2, 4, 0.3141593F, 0.0F, 0.0F);
        box(jaw, "lower_bill", 147, 38, 0.0F, 2.0F, -4.12F, 5, 1, 9, 0.3839724F, 0.0F, 0.0F);
        box(jaw, "lower_bill_tip", 183, 52, 0.02F, 4.01F, -9.02F, 3, 1, 4, 0.3979351F, 0.0F, 0.0F);
        PartDefinition tail = joint(body, "tail", 0.0F, -0.4F, 5.76F);
        box(tail, "tail_root_1", 1, 23, -1.3F, -0.58F, 5.11F, 3, 1, 12, 0.0872665F, -0.1570796F, 0.1919862F);
        box(tail, "tail_blade_1", 33, 23, -2.985F, -3.25F, 13.83F, 3, 1, 12, 0.4014257F, -0.1570796F, 0.2268928F);
        box(tail, "tail_end_1", 101, 63, -3.84F, -5.58F, 19.08F, 2, 1, 3, 0.418879F, -0.1570796F, 0.2268928F);
        box(tail, "tail_root_2", 65, 23, 0.0F, -0.74F, 5.29F, 3, 1, 12, 0.122173F, 0.0F, 0.0F);
        box(tail, "tail_blade_2", 97, 23, 0.045F, -4.1F, 14.02F, 3, 1, 12, 0.4886922F, 0.0F, 0.0F);
        box(tail, "tail_end_2", 113, 63, 0.0F, -7.01F, 19.14F, 2, 1, 3, 0.5061455F, 0.0F, 0.0F);
        box(tail, "tail_root_3", 129, 23, 1.3F, -0.9F, 5.47F, 3, 1, 12, 0.1570796F, 0.1570796F, -0.1919862F);
        box(tail, "tail_blade_3", 161, 23, 3.075F, -4.95F, 14.21F, 3, 1, 12, 0.5759587F, 0.1570796F, -0.2268928F);
        box(tail, "tail_end_3", 125, 63, 3.84F, -8.44F, 19.2F, 2, 1, 3, 0.5934119F, 0.1570796F, -0.2268928F);
        PartDefinition wingR = joint(body, "wingR", -3.72F, -3.04F, -2.96F);
        box(wingR, "wing_shoulder_R", 43, 1, -0.47F, 1.4F, 3.47F, 3, 6, 9, -0.296706F, -0.0349066F, -0.1047198F);
        box(wingR, "wing_cover_R", 221, 23, -0.86F, 2.69F, 7.76F, 2, 4, 8, -0.3316126F, 0.0174533F, -0.1047198F);
        box(wingR, "flight_R1", 175, 1, -0.31F, 3.07F, 10.99F, 2, 2, 11, -0.2443461F, 0.0523599F, -0.0698132F);
        box(wingR, "flight_R2", 1, 38, -0.54F, 3.83F, 10.08F, 2, 2, 10, -0.2792527F, 0.0698132F, -0.0698132F);
        box(wingR, "flight_R3", 75, 38, -0.77F, 4.59F, 9.17F, 2, 2, 9, -0.3141593F, 0.0872665F, -0.0698132F);
        box(wingR, "flight_R4", 177, 38, -1.0F, 5.35F, 8.26F, 2, 2, 8, -0.3490659F, 0.1047198F, -0.0698132F);
        PartDefinition legR = joint(body, "legR", -2.4F, 2.88F, -0.84F);
        box(legR, "thigh_R", 199, 38, -0.25F, 1.87F, 0.44F, 3, 6, 4, 0.0523599F, 0.0F, -0.0698132F);
        box(legR, "shank_R", 199, 52, -0.56F, 5.17F, 0.15F, 1, 4, 1, -0.1919862F, 0.0F, -0.0523599F);
        box(legR, "foot_R", 13, 63, -0.62F, 6.71F, -0.72F, 3, 1, 3, 0.0F, 0.0F, 0.0F);
        box(legR, "toe_R1", 27, 63, -1.64F, 7.008F, -1.98F, 1, 1, 3, 0.0F, 0.296706F, 0.0F);
        box(legR, "toe_R2", 205, 52, -0.62F, 7.02F, -2.28F, 1, 1, 4, 0.0F, 0.0F, 0.0F);
        box(legR, "toe_R3", 37, 63, 0.4F, 7.008F, -1.98F, 1, 1, 3, 0.0F, -0.296706F, 0.0F);
        box(legR, "rear_toe_R", 47, 63, -0.61F, 7.012F, 0.8F, 1, 1, 3, 0.0F, -0.1570796F, 0.0F);
        PartDefinition wingL = joint(body, "wingL", 3.72F, -3.04F, -2.96F);
        box(wingL, "wing_shoulder_L", 69, 1, 0.47F, 1.4F, 3.47F, 3, 6, 9, -0.296706F, 0.0349066F, 0.1047198F);
        box(wingL, "wing_cover_L", 27, 38, 0.86F, 2.69F, 7.76F, 2, 4, 8, -0.3316126F, -0.0174533F, 0.1047198F);
        box(wingL, "flight_L1", 203, 1, 0.31F, 3.07F, 10.99F, 2, 2, 11, -0.2443461F, -0.0523599F, 0.0698132F);
        box(wingL, "flight_L2", 49, 38, 0.54F, 3.83F, 10.08F, 2, 2, 10, -0.2792527F, -0.0698132F, 0.0698132F);
        box(wingL, "flight_L3", 99, 38, 0.77F, 4.59F, 9.17F, 2, 2, 9, -0.3141593F, -0.0872665F, 0.0698132F);
        box(wingL, "flight_L4", 215, 38, 1.0F, 5.35F, 8.26F, 2, 2, 8, -0.3490659F, -0.1047198F, 0.0698132F);
        PartDefinition legL = joint(body, "legL", 2.4F, 2.88F, -0.84F);
        box(legL, "thigh_L", 237, 38, 0.25F, 1.87F, -0.52F, 3, 6, 4, 0.0523599F, 0.0F, 0.0698132F);
        box(legL, "shank_L", 217, 52, 0.56F, 5.17F, -0.81F, 1, 4, 1, -0.1919862F, 0.0F, 0.0523599F);
        box(legL, "foot_L", 57, 63, 0.62F, 6.71F, -1.68F, 3, 1, 3, 0.0F, 0.0F, 0.0F);
        box(legL, "toe_L1", 71, 63, -0.4F, 7.008F, -2.94F, 1, 1, 3, 0.0F, 0.296706F, 0.0F);
        box(legL, "toe_L2", 223, 52, 0.62F, 7.02F, -3.24F, 1, 1, 4, 0.0F, 0.0F, 0.0F);
        box(legL, "toe_L3", 81, 63, 1.64F, 7.008F, -2.94F, 1, 1, 3, 0.0F, -0.296706F, 0.0F);
        box(legL, "rear_toe_L", 91, 63, 0.61F, 7.012F, -0.16F, 1, 1, 3, 0.0F, 0.1570796F, 0.0F);
        return LayerDefinition.create(mesh, 256, 128);
    }

    @Override
    public void setupAnim(
            @NotNull ZazuEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        applyRootScale();

        if (entity.isAirborne()) {
            this.animate(entity.flyAnimationState, ZazuAnimation.FLY, ageInTicks);
        } else if (entity.isPanicking()) {
            this.animate(entity.panicAnimationState, ZazuAnimation.PANIC, ageInTicks);
        } else if (entity.isTalking()) {
            this.animate(entity.talkAnimationState, ZazuAnimation.TALK, ageInTicks);
        } else {
            float walkWeight = Mth.clamp(limbSwingAmount * 2.5F, 0.0F, 1.0F);
            ClipBlend.apply(this, entity.idleAnimationState, ZazuAnimation.IDLE, ageInTicks, 1.0F, 1.0F - walkWeight);
            if (walkWeight > 0.001F) {
                this.animateWalk(ZazuAnimation.WALK, limbSwing, limbSwingAmount, 2.2F, 2.5F);
            }
        }

        this.head.yRot += Mth.clamp(netHeadYaw, -48.0F, 48.0F) * Mth.DEG_TO_RAD;
        this.head.xRot += Mth.clamp(headPitch, -27.0F, 27.0F) * Mth.DEG_TO_RAD;
    }

    @Override
    public @NotNull ModelPart root() {
        return this.root;
    }
}
