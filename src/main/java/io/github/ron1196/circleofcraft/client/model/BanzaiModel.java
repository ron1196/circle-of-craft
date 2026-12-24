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

public class BanzaiModel<T extends Mob> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart forel, forer, hindl, hindr;

    public BanzaiModel(ModelPart bakedRoot) {
        root = bakedRoot.getChild("root");
        ModelPart body = root.getChild("body");
        head = body.getChild("head");
        forel = body.getChild("forel");
        forer = body.getChild("forer");
        hindl = body.getChild("hindl");
        hindr = body.getChild("hindr");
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
        PartDefinition body = joint(root, "body", 0F, -15F, -1F);
        box(body, "barrel", 1, 1, 0F, -0.7F, 1.4F, 9, 9, 15, -0.296706F, 0F, 0F);
        box(body, "shoulder_yoke", 51, 1, 0.08F, -3.23F, -4.36F, 9, 11, 7, -0.1396263F, 0F, 0F);
        box(body, "loin", 1, 27, -0.07F, 1.38F, 9.42F, 8, 8, 9, -0.2094395F, 0F, 0F);
        box(body, "underbelly", 37, 27, 0.03F, 3.16F, 3.1F, 7, 4, 12, -0.2268928F, 0F, 0F);
        box(body, "nape", 85, 1, -0.04F, -4.3F, -9.95F, 7, 7, 11, 0.2094395F, 0F, 0F);
        box(body, "throat", 85, 46, 0.09F, -1.59F, -9.56F, 6, 4, 9, 0.1745329F, 0F, 0F);
        box(body, "nuchal", 1, 78, 0.03F, -7.22F, -10.45F, 2, 2, 6, 0.2094395F, 0F, 0F);
        box(body, "nuchal_tip", 87, 88, 0.11F, -8.06F, -8.96F, 2, 2, 4, 0.418879F, 0F, 0F);
        box(body, "ridge", 41, 63, -0.03F, -8.45F, -6.55F, 3, 2, 7, 0.2094395F, 0F, 0F);
        box(body, "ridge_tip", 77, 78, -0.09F, -9.15F, -5.22F, 2, 2, 5, 0.3490659F, 0F, 0F);
        box(body, "crest", 93, 78, 0.07F, -8.88F, -3.42F, 3, 2, 5, 0.122173F, 0F, 0F);
        box(body, "crest_tip", 101, 88, 0.13F, -9.3F, -1.42F, 2, 2, 4, 0.3490659F, 0F, 0F);
        box(body, "scruff", 115, 88, -0.02F, -7.6F, -1.05F, 2, 2, 4, -0.2792527F, 0F, 0F);
        PartDefinition head = joint(body, "head", 0F, -3.5F, -12.2F);
        box(head, "brow_skull", 77, 27, 0F, 0.61F, -3.84F, 10, 8, 7, 0F, 0F, 0F);
        box(head, "bridge", 1, 97, 0.01F, 2.37F, -7.42F, 7, 3, 3, 0.0698132F, 0F, 0F);
        box(head, "muzzle_pad", 19, 78, -0.02F, 2.46F, -8.97F, 6, 3, 5, 0.0872665F, 0F, 0F);
        box(head, "nose_leather", 37, 105, -0.08F, 1.88F, -11.1F, 5, 2, 2, 0.1570796F, 0F, 0F);
        box(head, "back_of_mouth", 1, 88, 0.055F, 4.38F, -6.79F, 6, 4, 3, 0.1919862F, 0F, 0F);
        box(head, "upper_dentition", 21, 88, 0.04F, 3.93F, -8.71F, 6, 2, 5, 0.1047198F, 0F, 0F);
        box(head, "mandible", 43, 78, 0.08F, 6.12F, -8.3F, 5, 2, 6, 0.4014257F, 0F, 0F);
        box(head, "lower_gum", 23, 97, 0.04F, 5.46F, -8.37F, 4, 1, 5, 0.4014257F, 0F, 0F);
        box(head, "cheek_r", 79, 63, -4.2F, 2.31F, -3.87F, 2, 4, 5, 0.2094395F, -0.1570796F, -0.2268928F);
        box(head, "conch_r", 45, 88, -4.65F, -2.16F, -2.33F, 4, 5, 2, -0.1745329F, -0.2268928F, -0.9075712F);
        box(head, "pinna_r", 1, 105, -6.88F, -3.8F, -2.07F, 3, 3, 2, -0.1745329F, -0.2268928F, -0.9075712F);
        box(head, "point_r", 53, 105, -8.05F, -4.54F, -1.85F, 2, 2, 2, -0.1745329F, -0.2268928F, -0.9075712F);
        box(head, "cheek_l", 111, 63, 4.2F, 2.31F, -3.87F, 2, 4, 5, 0.2094395F, 0.1570796F, 0.2268928F);
        box(head, "conch_l", 59, 88, 4.65F, -2.16F, -2.33F, 4, 5, 2, -0.1745329F, 0.2268928F, 0.418879F);
        box(head, "pinna_l", 13, 105, 5.75F, -4.56F, -2.07F, 3, 3, 2, -0.1745329F, 0.2268928F, 0.418879F);
        box(head, "point_l", 63, 105, 6.4F, -6.12F, -1.85F, 2, 2, 2, -0.1745329F, 0.2268928F, 0.418879F);
        PartDefinition tail = joint(body, "tail", 0F, 1.4F, 13.4F);
        box(tail, "tail_stem", 67, 78, 0.245F, 0.835F, 1.65F, 2, 6, 2, 1.2681575F, 0F, -0.3434863F);
        box(tail, "tail_tuft", 73, 88, 0.665F, 1.785F, 5.145F, 3, 4, 3, 1.2778161F, 0F, -0.512935F);
        box(tail, "tail_tip", 25, 105, 1.07F, 2.57F, 7.47F, 2, 2, 3, -0.2792527F, -0.1570796F, 0.1047198F);
        PartDefinition forer = joint(body, "forer", -3.45F, -2.7F, -4.95F);
        box(forer, "upper_forer", 1, 46, -0.05F, 2.27F, 0.1F, 4, 10, 5, 0.0502828F, 0F, 0.0109405F);
        box(forer, "cannon_forer", 117, 46, -0.155F, 11.47F, -0.67F, 2, 10, 3, -0.2127007F, 0F, 0.0118785F);
        box(forer, "foot_forer", 43, 97, -0.21F, 16.7F, -2.46F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition hindr = joint(body, "hindr", -3.02F, 1.5F, 10.5F);
        box(hindr, "upper_hindr", 63, 46, -0.09F, 1.5F, -0.94F, 4, 8, 6, -0.2010411F, 0F, 0.0247883F);
        box(hindr, "hock_hindr", 13, 63, -0.115F, 7.23F, 0.66F, 3, 7, 3, 0.8391617F, 0F, -0.0309425F);
        box(hindr, "heel_hindr", 59, 97, -0.08F, 10.62F, 2.635F, 2, 4, 2, -0.2756674F, 0F, 0.0232516F);
        box(hindr, "foot_hindr", 69, 97, -0.11F, 12.5F, 1.55F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition forel = joint(body, "forel", 3.45F, -2.7F, -4.95F);
        box(forel, "upper_forel", 21, 46, 0.05F, 2.27F, 0.42F, 4, 10, 5, 0.119767F, 0F, -0.0109405F);
        box(forel, "cannon_forel", 1, 63, 0.155F, 11.47F, 0.72F, 2, 10, 3, -0.0539395F, 0F, -0.0118785F);
        box(forel, "foot_forel", 85, 97, 0.21F, 16.7F, -0.32F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition hindl = joint(body, "hindl", 3.02F, 1.5F, 10.5F);
        box(hindl, "upper_hindl", 41, 46, 0.09F, 1.5F, -1.54F, 4, 9, 6, -0.3535287F, 0F, -0.0247883F);
        box(hindl, "hock_hindl", 27, 63, 0.115F, 7.23F, -1.02F, 3, 7, 3, 0.7246285F, 0F, 0.0309425F);
        box(hindl, "heel_hindl", 101, 97, 0.08F, 10.62F, 0.455F, 2, 4, 2, -0.2899597F, 0F, -0.0232516F);
        box(hindl, "foot_hindl", 111, 97, 0.11F, 12.5F, -0.65F, 3, 2, 4, 0F, 0F, 0F);
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(
            @NotNull T entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        head.yRot = Mth.clamp(netHeadYaw, -34F, 34F) * Mth.DEG_TO_RAD;
        head.xRot = Mth.clamp(headPitch, -18F, 22F) * Mth.DEG_TO_RAD;
        float stride = Mth.cos(limbSwing * 0.6662F) * Mth.clamp(limbSwingAmount, 0F, 1F) * 0.57F;
        forel.xRot = hindr.xRot = stride;
        forer.xRot = hindl.xRot = -stride;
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
