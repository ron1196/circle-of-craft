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

public class TimonModel extends EntityModel<Mob> {
    private final ModelPart root;
    private final ModelPart head;
    private final TimonMotion motion;

    public TimonModel(ModelPart bakedRoot) {
        root = bakedRoot.getChild("root");
        // NpcRenderer already applies 0.5 to Timon.
        root.xScale = root.yScale = root.zScale = 0.4F;
        ModelPart body = root.getChild("body");
        ModelPart chest = body.getChild("chest");
        head = chest.getChild("neck").getChild("head");
        motion = new TimonMotion(root);
    }

    private static PartDefinition joint(PartDefinition parent, String name, float x, float y, float z) {
        return parent.addOrReplaceChild(name, CubeListBuilder.create(), PartPose.offset(x, y, z));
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
        PartDefinition root = joint(mesh.getRoot(), "root", 0F, 24F, 0F);
        PartDefinition body = joint(root, "body", 0F, -16F, 1F);
        box(body, "pelvis", 100, 0, 0F, -1.3F, 0.2F, 12, 10, 11, -0.1047198F, 0F, 0F);
        box(body, "abdomen", 147, 0, 0F, -8.55F, -0.45F, 11, 11, 10, -0.0698132F, 0F, 0F);
        box(body, "waist", 190, 0, 0F, -16.2F, -0.96F, 10, 11, 9, -0.0349066F, 0F, 0F);
        PartDefinition chest = joint(body, "chest", 0F, -19F, -1F);
        box(chest, "ribcage", 0, 128, 0F, -7.24F, -0.67F, 11, 16, 10, 0.0698132F, 0F, 0F);
        PartDefinition neck = joint(chest, "neck", 0F, -14F, -1.5F);
        box(neck, "throat", 96, 128, 0F, -4F, -1F, 7, 11, 7, 0.1047198F, 0F, 0F);
        PartDefinition head = joint(neck, "head", 0F, -7.5F, -1.5F);
        box(head, "braincase", 43, 128, 0F, -7.04F, 2.01F, 14, 12, 12, 0F, 0F, 0F);
        box(
                head,
                "orbitR",
                0,
                155,
                -2.5551201F,
                -8.4522466F,
                -3.9338708F,
                8,
                9,
                5,
                -0.1333432F,
                0.4363323F,
                -0.056629F);
        box(
                head,
                "orbitL",
                27,
                155,
                2.5524204F,
                -8.4072997F,
                -3.9378334F,
                8,
                9,
                5,
                -0.1459095F,
                -0.4363323F,
                0.0620257F);
        box(head, "cheekBar", 125, 128, 0F, -2.93F, 0.01F, 19, 6, 11, 0F, 0F, 0F);
        box(head, "grin", 54, 155, 0F, -2.07F, -6.86F, 7, 7, 6, 0F, 0F, 0F);
        box(head, "jaw", 0, 170, 0F, 0.22F, -1.15F, 12, 3, 8, -0.0872665F, 0F, 0F);
        box(head, "smileR", 81, 155, -4.9325607F, -2.4484057F, -5.1611787F, 8, 6, 6, 0F, 0.5585054F, 0.1047198F);
        box(head, "earR", 118, 107, -9.66F, -1.85F, 4.02F, 5, 5, 3, -0.1396263F, -0.4537856F, -0.4712389F);
        box(head, "smileL", 110, 155, 4.9325607F, -2.4484057F, -5.1611787F, 8, 6, 6, 0F, -0.5585054F, -0.1047198F);
        box(head, "earL", 135, 107, 9.66F, -1.85F, 4.02F, 5, 5, 3, -0.1396263F, 0.4537856F, 0.4712389F);
        box(head, "nose", 41, 170, 0F, -4.87F, -10.68F, 6, 3, 3, -0.1745329F, 0F, 0F);
        box(head, "noseTip", 60, 170, 0F, -3.73F, -10.89F, 4, 2, 2, -0.1745329F, 0F, 0F);
        box(head, "crown", 186, 128, 0F, -12.98F, 1.06F, 12, 3, 12, 0.0872665F, 0F, 0F);
        box(head, "tuft0", 139, 155, -4.08F, -13.83F, 0.35F, 5, 2, 10, 0.122173F, -0.1745329F, 0.418879F);
        box(head, "tuft1", 170, 155, -0.58F, -14.33F, -0.46F, 6, 2, 10, 0.122173F, -0.1745329F, 0.3839724F);
        box(head, "tuft2", 203, 155, 3.34F, -13.93F, -0.03F, 5, 2, 10, 0.122173F, -0.1745329F, 0.2792527F);
        PartDefinition thighR = joint(body, "thighR", -5F, -1.1F, 0F);
        box(thighR, "haunchR", 78, 26, -1.21F, 4.15F, -1.7F, 7, 11, 8, -0.3746857F, 0F, 0.2837016F);
        PartDefinition shinR = joint(thighR, "shinR", -2.42F, 8.3F, -3.4F);
        box(shinR, "calfR", 171, 65, -0.08F, 3.475F, 2.355F, 3, 10, 4, 0.5954777F, 0F, 0.0230175F);
        PartDefinition footR = joint(shinR, "footR", -0.16F, 6.95F, 4.71F);
        box(footR, "instepR", 172, 81, -0.42F, 0.3F, -3.13F, 4, 3, 9, 0F, 0.1745329F, 0F);
        box(footR, "pawR", 31, 107, -1.49F, 0.35F, -8.98F, 6, 3, 6, 0F, 0.2094395F, 0F);
        box(footR, "toeR0", 23, 117, 0.06F, 0.347F, -11.52F, 2, 3, 4, 0F, 0.1396263F, 0F);
        box(footR, "toeR1", 36, 117, -1.94F, 0.325F, -11.56F, 2, 3, 4, 0F, 0.2094395F, 0F);
        box(footR, "toeR2", 49, 117, -3.94F, 0.303F, -10.56F, 2, 3, 4, 0F, 0.2792527F, 0F);
        PartDefinition thighL = joint(body, "thighL", 5F, -1.1F, 0F);
        box(thighL, "haunchL", 109, 26, 1.21F, 4.15F, -1.7F, 7, 11, 8, -0.3746857F, 0F, -0.2837016F);
        PartDefinition shinL = joint(thighL, "shinL", 2.42F, 8.3F, -3.4F);
        box(shinL, "calfL", 186, 65, 0.08F, 3.475F, 2.355F, 3, 10, 4, 0.5954777F, 0F, -0.0230175F);
        PartDefinition footL = joint(shinL, "footL", 0.16F, 6.95F, 4.71F);
        box(footL, "instepL", 222, 81, 0.42F, 0.3F, -3.13F, 4, 3, 9, 0F, -0.1745329F, 0F);
        box(footL, "pawL", 56, 107, 1.49F, 0.35F, -8.98F, 6, 3, 6, 0F, -0.2094395F, 0F);
        box(footL, "toeL0", 62, 117, -0.06F, 0.347F, -11.52F, 2, 3, 4, 0F, -0.1396263F, 0F);
        box(footL, "toeL1", 75, 117, 1.94F, 0.325F, -11.56F, 2, 3, 4, 0F, -0.2094395F, 0F);
        box(footL, "toeL2", 88, 117, 3.94F, 0.303F, -10.56F, 2, 3, 4, 0F, -0.2792527F, 0F);
        PartDefinition armR = joint(chest, "armR", -6.03F, -12.68F, -1.12F);
        box(armR, "upperR", 229, 0, -1.825F, 6.295F, 0.955F, 5, 15, 5, 0.1446897F, 0F, 0.2821768F);
        PartDefinition foreR = joint(armR, "foreR", -3.65F, 12.59F, 1.91F);
        box(foreR, "forearmR", 97, 47, -1.07F, 4.93F, -2.82F, 3, 13, 3, -0.5097219F, 0F, 0.2137238F);
        PartDefinition handR = joint(foreR, "handR", -2.14F, 9.86F, -5.64F);
        box(handR, "palmR", 0, 234, -0.21F, 1.74F, -0.65F, 5, 5, 3, -0.2792527F, 0.837758F, 0.0872665F);
        box(handR, "fingerR0", 17, 234, 1.215F, 4.91F, -2.47F, 2, 4, 2, 0.0350672F, 0.8374522F, -0.1419854F);
        box(handR, "fingerR1", 26, 234, -0.15F, 5.33F, -0.995F, 2, 5, 2, 0.0837252F, 0.8360128F, -0.02582F);
        box(handR, "fingerR2", 35, 234, -1.515F, 5.03F, 0.48F, 2, 4, 2, 0.1672723F, 0.8307638F, 0.0794333F);
        box(handR, "thumbR", 101, 117, 1.49F, 2.72F, -2.78F, 2, 5, 2, -0.5165134F, 0F, -0.3032342F);
        PartDefinition armL = joint(chest, "armL", 6.03F, -12.68F, -1.12F);
        box(armL, "upperL", 0, 26, 1.825F, 6.295F, 0.955F, 5, 15, 5, 0.1446897F, 0F, -0.2821768F);
        PartDefinition foreL = joint(armL, "foreL", 3.65F, 12.59F, 1.91F);
        box(foreL, "forearmL", 110, 47, 1.07F, 4.93F, -2.82F, 3, 13, 3, -0.5097219F, 0F, -0.2137238F);
        PartDefinition handL = joint(foreL, "handL", 2.14F, 9.86F, -5.64F);
        box(handL, "palmL", 202, 107, 0.21F, 1.74F, -0.65F, 5, 5, 3, -0.2792527F, -0.837758F, -0.0872665F);
        box(handL, "fingerL0", 163, 117, -1.215F, 4.91F, -2.47F, 2, 4, 2, 0.0350672F, -0.8374522F, 0.1419854F);
        box(handL, "fingerL1", 110, 117, 0.15F, 5.33F, -0.995F, 2, 5, 2, 0.0837252F, -0.8360128F, 0.02582F);
        box(handL, "fingerL2", 172, 117, 1.515F, 5.03F, 0.48F, 2, 4, 2, 0.1672723F, -0.8307638F, -0.0794333F);
        box(handL, "thumbL", 119, 117, -1.49F, 2.72F, -2.78F, 2, 5, 2, -0.5165134F, 0F, 0.3032342F);
        PartDefinition tail0 = joint(body, "tail0", 0F, -0.8F, 3.7F);
        box(tail0, "plume0", 123, 47, 0.275F, 1.6F, 3.9F, 6, 10, 6, 1.1763415F, 0F, -0.1702119F);
        PartDefinition tail1 = joint(tail0, "tail1", 0.55F, 3.2F, 7.8F);
        box(tail1, "plume1", 201, 65, 0.725F, 0.3F, 3.75F, 5, 9, 5, 1.3645404F, 0F, -1.1784562F);
        PartDefinition tail2 = joint(tail1, "tail2", 1.45F, 0.6F, 7.5F);
        box(tail2, "plume2", 222, 65, 1.375F, -0.99F, 3.8F, 4, 10, 4, 1.1513788F, 0F, -2.1948194F);
        PartDefinition tail3 = joint(tail2, "tail3", 2.75F, -1.98F, 7.6F);
        box(tail3, "plume3", 239, 65, 1.89F, -1.93F, 3.7F, 4, 10, 4, 0.9401664F, 0F, -2.3666653F);
        PartDefinition tail4 = joint(tail3, "tail4", 3.78F, -3.86F, 7.4F);
        box(tail4, "plume4", 35, 81, 1.97F, -2.4F, 3.25F, 3, 10, 3, 0.8082141F, 0F, -2.4542769F);
        PartDefinition tail5 = joint(tail4, "tail5", 3.94F, -4.8F, 6.5F);
        box(tail5, "plume5", 85, 95, 1.905F, -1.805F, 2.75F, 2, 9, 2, 0.8087794F, 0F, -2.3292468F);
        PartDefinition tail6 = joint(tail5, "tail6", 3.81F, -3.61F, 5.5F);
        box(tail6, "plume6", 128, 117, 1.36F, -1.03F, 2F, 1, 6, 1, 0.8645578F, 0F, -2.2189867F);
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public void setupAnim(
            @NotNull Mob entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        motion.play(entity, limbSwing, limbSwingAmount, ageInTicks);
        head.yRot += motion.tracking * Mth.clamp(netHeadYaw, -32F, 32F) * Mth.DEG_TO_RAD;
        head.xRot += motion.tracking * Mth.clamp(headPitch, -16F, 17F) * Mth.DEG_TO_RAD;
    }

    public void previewClip(int clip, float frame) {
        motion.preview(clip, frame);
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
        root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
