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

public class ShenziModel<T extends Mob> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart forel, forer, hindl, hindr;

    public ShenziModel(ModelPart bakedRoot) {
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
        PartDefinition body = joint(root, "body", 0F, -14F, 0F);
        box(body, "saddle", 1, 1, 0F, -1.35F, 0.25F, 8, 9, 17, -0.3316126F, 0F, 0F);
        box(body, "withers", 53, 1, 0.045F, -4.03F, -5.05F, 8, 11, 8, -0.0872665F, 0F, 0F);
        box(body, "belly", 87, 1, 0.02F, 2.35F, 2.75F, 6, 5, 12, -0.2268928F, 0F, 0F);
        box(body, "haunch", 1, 29, -0.045F, 1.35F, 9.8F, 7, 8, 9, -0.1570796F, 0F, 0F);
        box(body, "neck", 35, 29, 0F, -4.9F, -10.15F, 7, 7, 10, 0.2792527F, 0F, 0F);
        box(body, "bib", 101, 48, 0.02F, -2.05F, -9.55F, 6, 4, 7, 0.296706F, 0F, 0F);
        box(body, "crest_sweep", 1, 64, -0.09F, -9F, -4.3F, 3, 3, 8, -0.0698132F, 0F, 0F);
        box(body, "crest_peak", 1, 87, -0.03F, -10.05F, -3.35F, 3, 2, 5, -0.2792527F, 0F, 0F);
        box(body, "crest_point", 77, 87, 0.07F, -10.42F, -1.75F, 2, 2, 4, 0.2617994F, 0F, 0F);
        box(body, "crest_nape", 89, 64, 0.04F, -8.72F, -9.02F, 3, 2, 6, 0.2617994F, 0F, 0F);
        box(body, "crest_scruff", 91, 87, -0.06F, -9.38F, -8.02F, 2, 2, 4, 0.4537856F, 0F, 0F);
        box(body, "crest_poll", 19, 87, 0.11F, -7.58F, -12.35F, 2, 2, 5, 0.418879F, 0F, 0F);
        PartDefinition head = joint(body, "head", 0F, -4.1F, -11.2F);
        box(head, "skull", 1, 48, 0F, 0.78F, -4.93F, 10, 7, 7, 0F, 0F, 0F);
        box(head, "snout", 1, 77, 0.01F, 2.27F, -9.55F, 7, 3, 5, 0.0872665F, 0F, 0F);
        box(head, "nose", 27, 104, -0.02F, 1.21F, -11.7F, 4, 2, 2, 0.122173F, 0F, 0F);
        box(head, "chin", 27, 77, 0.04F, 3.95F, -8.95F, 6, 2, 6, 0.122173F, 0F, 0F);
        box(head, "smile_r", 39, 64, -3.64F, 2.84F, -7.51F, 2, 3, 6, 0.2268928F, -0.1570796F, 0.0698132F);
        box(head, "cheek_r", 53, 77, -4.37F, 1.97F, -4.71F, 2, 3, 5, 0.1570796F, -0.1745329F, -0.1047198F);
        box(head, "pinna_r", 35, 87, -4.63F, -3.17F, -3.52F, 4, 5, 2, -0.1745329F, -0.2617994F, -0.4886922F);
        box(head, "ear_end_r", 101, 96, -5.96F, -5.38F, -3.17F, 3, 3, 2, -0.2094395F, -0.2792527F, -0.4886922F);
        box(head, "ear_rim_r", 59, 104, -6.4F, -6.36F, -2.98F, 2, 1, 2, -0.2094395F, -0.2792527F, -0.4886922F);
        box(head, "smile_l", 57, 64, 3.64F, 2.84F, -7.51F, 2, 3, 6, 0.2268928F, 0.1570796F, -0.0698132F);
        box(head, "cheek_l", 69, 77, 4.37F, 1.97F, -4.71F, 2, 3, 5, 0.1570796F, 0.1745329F, 0.1047198F);
        box(head, "pinna_l", 49, 87, 4.63F, -3.17F, -3.52F, 4, 5, 2, -0.1745329F, 0.2617994F, 0.5934119F);
        box(head, "ear_end_l", 113, 96, 5.96F, -5.38F, -3.17F, 3, 3, 2, -0.2094395F, 0.2792527F, 0.5934119F);
        box(head, "ear_rim_l", 69, 104, 6.4F, -6.36F, -2.98F, 2, 1, 2, -0.2094395F, 0.2792527F, 0.5934119F);
        box(head, "crown", 85, 77, -0.58F, -2.76F, -4.88F, 4, 2, 6, -0.0523599F, -0.1047198F, -0.0523599F);
        box(head, "near_sweep", 105, 87, -2.32F, -2.94F, -7.3F, 2, 1, 5, 0.1570796F, 0.4363323F, -0.1396263F);
        box(head, "near_fringe", 41, 104, -3.45F, -1.93F, -8.8F, 1, 3, 1, -0.3141593F, 0.2792527F, 0.2617994F);
        box(head, "near_tip", 79, 104, -3.88F, -0.82F, -9.08F, 1, 2, 1, -0.1919862F, 0.1745329F, 0.2617994F);
        box(head, "middle_sweep", 1, 104, -0.36F, -2.95F, -7.67F, 2, 1, 4, 0.1919862F, -0.122173F, 0.1396263F);
        box(head, "middle_fringe", 47, 104, 0.05F, -1.86F, -9.27F, 1, 3, 1, -0.2792527F, -0.122173F, -0.296706F);
        box(head, "middle_tip", 85, 104, 0.56F, -0.08F, -9.58F, 1, 2, 1, -0.1396263F, -0.0523599F, -0.1919862F);
        box(head, "far_sweep", 1, 96, 1.87F, -2.9F, -7.09F, 2, 1, 5, 0.1396263F, -0.4886922F, 0.1396263F);
        box(head, "far_fringe", 53, 104, 3.02F, -2.03F, -8.85F, 1, 3, 1, -0.2617994F, -0.2443461F, -0.4712389F);
        PartDefinition tail = joint(body, "tail", 0F, 0.75F, 12.7F);
        box(tail, "tail_base", 107, 77, 0.12F, 0.625F, 1.825F, 2, 5, 3, 1.1092342F, 0F, -0.1224611F);
        box(tail, "tail_brush", 63, 87, 0.45F, 2.08F, 5.21F, 3, 4, 3, 1.1764098F, 0F, -0.299532F);
        box(tail, "tail_end", 15, 104, 0.78F, 2.66F, 7.3F, 2, 2, 3, 0.1570796F, -0.0698132F, -0.0698132F);
        PartDefinition forer = joint(body, "forer", -3.23F, -3.6F, -5.55F);
        box(forer, "forer_blade", 71, 29, 0F, 1.915F, 0.435F, 3, 12, 5, 0.1262111F, 0F, -0F);
        box(forer, "forer_shin", 37, 48, -0.07F, 11.65F, -0.205F, 2, 10, 3, -0.319144F, 0F, 0.0170715F);
        box(forer, "forer_foot", 17, 96, -0.14F, 16.6F, -2.36F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition hindr = joint(body, "hindr", -2.79F, 0.8F, 9.7F);
        box(hindr, "hindr_thigh", 49, 48, 0F, 1.67F, -0.655F, 4, 8, 5, -0.3324568F, 0F, -0F);
        box(hindr, "hindr_shin", 25, 64, -0.04F, 7.055F, 0.255F, 3, 7, 3, 0.8400954F, 0F, 0.021105F);
        box(hindr, "hindr_heel", 33, 96, -0.11F, 10.275F, 1.97F, 2, 4, 2, -0.293116F, 0F, 0.0226376F);
        box(hindr, "hindr_foot", 43, 96, -0.14F, 12.2F, 0.77F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition forel = joint(body, "forel", 3.23F, -3.6F, -5.55F);
        box(forel, "forel_blade", 89, 29, 0F, 1.915F, 0.435F, 3, 12, 5, 0.1262111F, 0F, -0F);
        box(forel, "forel_shin", 89, 48, 0.07F, 11.65F, 0.755F, 2, 9, 3, -0.0960311F, 0F, -0.0170715F);
        box(forel, "forel_foot", 59, 96, 0.14F, 16.6F, -0.44F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition hindl = joint(body, "hindl", 2.79F, 0.8F, 9.7F);
        box(hindl, "hindl_thigh", 69, 48, 0F, 1.67F, -0.655F, 4, 8, 5, -0.3324568F, 0F, -0F);
        box(hindl, "hindl_shin", 75, 64, 0.04F, 7.055F, -0.465F, 3, 6, 3, 0.6344702F, 0F, -0.021105F);
        box(hindl, "hindl_heel", 75, 96, 0.11F, 10.275F, 0.53F, 2, 4, 2, -0.293116F, 0F, -0.0226376F);
        box(hindl, "hindl_foot", 85, 96, 0.14F, 12.2F, -0.67F, 3, 2, 4, 0F, 0F, 0F);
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
