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

public class EdModel<T extends Mob> extends EntityModel<T> {
    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart forel, forer, hindl, hindr;

    public EdModel(ModelPart bakedRoot) {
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
        box(body, "barrel", 1, 1, 0F, -1.15F, -0.1F, 8, 10, 17, -0.2617994F, 0F, 0F);
        box(body, "brisket", 53, 1, 0.03F, -2.17F, -5.05F, 9, 12, 8, -0.122173F, 0F, 0F);
        box(body, "rump", 89, 1, 0.018F, 1.07F, 10.48F, 7, 8, 10, -0.1396263F, 0F, 0F);
        box(body, "nape", 1, 30, -0.02F, -4.15F, -8.94F, 7, 7, 8, 0.3316126F, 0F, 0F);
        box(body, "mane_base", 53, 47, -0.02F, -7.95F, -5.08F, 4, 3, 8, 0.0698132F, 0F, 0F);
        box(body, "mane_mid", 93, 47, 0.04F, -7.16F, 0.2F, 3, 3, 6, -0.2443461F, 0F, 0F);
        box(body, "mane_end", 39, 62, 0.09F, -5.65F, 4.22F, 2, 2, 5, -0.296706F, 0F, 0F);
        box(body, "crest_tip", 99, 72, -0.09F, -9.17F, -2.64F, 3, 2, 3, -0.3141593F, 0F, 0F);
        PartDefinition head = joint(body, "head", 0F, -4F, -10.7F);
        box(head, "skull", 69, 30, -0.8388191F, -0.1833138F, -4.9779492F, 9, 7, 7, 0F, 0.1570796F, -0.1919862F);
        box(head, "muzzle", 55, 62, -1.2616699F, 1.0907786F, -9.3892966F, 6, 3, 4, 0.0698132F, 0.1570796F, -0.1919862F);
        box(head, "nose", 49, 81, -1.7487253F, 0.3908536F, -11.3090315F, 4, 2, 2, 0.0698132F, 0.1570796F, -0.1919862F);
        box(
                head,
                "jaw_hinge",
                77,
                62,
                -0.3455876F,
                3.0622025F,
                -5.7158997F,
                6,
                3,
                4,
                0.2792527F,
                0.1570796F,
                -0.1919862F);
        box(head, "lower_jaw", 1, 62, -0.2666852F, 4.911117F, -7.6972209F, 5, 2, 6, 0.296706F, 0.1570796F, -0.1919862F);
        box(
                head,
                "tongue_root",
                113,
                72,
                -1.0303284F,
                4.377014F,
                -9.7410611F,
                3,
                1,
                4,
                0.2792527F,
                0.2094395F,
                -0.1919862F);
        box(
                head,
                "tongue_tip",
                63,
                81,
                -1.3160565F,
                5.9300675F,
                -11.4012673F,
                3,
                3,
                1,
                -0.1521949F,
                0.2253344F,
                -0.0490652F);
        box(head, "ruff_r", 99, 62, -4.3362188F, 1.9227152F, -3.621322F, 2, 3, 4, 0.0861752F, 0.0340555F, -0.0879893F);
        box(
                head,
                "fang_r",
                117,
                81,
                -3.0985162F,
                3.0268363F,
                -9.2983203F,
                1,
                2,
                1,
                0.1285784F,
                0.1566938F,
                -0.2626667F);
        box(
                head,
                "ear_root_r",
                1,
                81,
                -4.8072452F,
                -2.6718233F,
                -2.6036041F,
                3,
                3,
                2,
                -0.0560919F,
                0.0071633F,
                -0.554782F);
        box(
                head,
                "ear_mid_r",
                73,
                81,
                -5.3753876F,
                -4.2626445F,
                -2.4823517F,
                2,
                2,
                2,
                -0.0561075F,
                0.0245891F,
                -0.5557607F);
        box(
                head,
                "ear_crown_r",
                83,
                81,
                -6.566997F,
                -4.9987999F,
                -2.2687111F,
                3,
                2,
                2,
                -0.0483621F,
                0.0098706F,
                -0.5030007F);
        box(head, "ruff_l", 113, 62, 3.420115F, 0.4150367F, -4.8727977F, 2, 3, 4, 0.0528058F, 0.2783679F, -0.3000997F);
        box(head, "fang_l", 123, 81, 1.0123407F, 2.2277666F, -9.9616024F, 1, 2, 1, 0.1506742F, 0.1566938F, -0.1213057F);
        box(
                head,
                "ear_root_l",
                13,
                81,
                2.4643178F,
                -4.085272F,
                -3.7768626F,
                3,
                3,
                2,
                0.0584674F,
                0.2859641F,
                0.1869173F);
        box(
                head,
                "ear_mid_l",
                95,
                81,
                2.4197278F,
                -5.7778614F,
                -3.7400848F,
                2,
                2,
                2,
                0.0581779F,
                0.2685405F,
                0.1858596F);
        box(
                head,
                "ear_crown_l",
                105,
                81,
                3.5248476F,
                -6.603905F,
                -3.8862435F,
                3,
                2,
                2,
                0.0764438F,
                0.2777981F,
                0.3125904F);
        box(
                head,
                "forelock",
                25,
                81,
                -2.0008377F,
                -3.6248203F,
                -3.8787016F,
                2,
                2,
                3,
                -0.3322163F,
                0.2434664F,
                -0.0844842F);
        PartDefinition tail = joint(body, "tail", 0F, -0.1F, 13.5F);
        box(tail, "tail_root", 1, 72, 0.075F, 0.695F, 1.375F, 3, 4, 3, 1.0689499F, 0F, -0.082684F);
        box(tail, "tail_brush", 25, 62, 0.335F, 2.51F, 4.515F, 3, 5, 3, 0.9723024F, 0F, -0.1517177F);
        box(tail, "tail_tip", 37, 81, 0.6F, 3.56F, 6.54F, 2, 2, 3, 0.2268928F, 0F, 0F);
        PartDefinition forer = joint(body, "forer", -3.12F, -3.1F, -4.81F);
        box(forer, "forer_upper", 33, 30, 0F, 2.195F, 0.15F, 3, 10, 5, 0.0880994F, 0F, -0F);
        box(forer, "forer_lower", 103, 30, -0.09F, 10.75F, -0.385F, 2, 10, 3, -0.2027061F, 0F, -0F);
        box(forer, "forer_paw", 15, 72, 0F, 16.1F, -1.89F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition hindr = joint(body, "hindr", -2.73F, 0.8F, 10.9F);
        box(hindr, "hindr_thigh", 1, 47, 0F, 1.59F, -0.76F, 4, 8, 5, -0.3413894F, 0F, -0F);
        box(hindr, "hindr_calf", 79, 47, -0.11F, 6.815F, 0.155F, 3, 7, 3, 0.7995149F, 0F, -0F);
        box(hindr, "hindr_hock", 31, 72, 0F, 10.24F, 1.96F, 2, 4, 2, -0.2547006F, 0F, -0F);
        box(hindr, "hindr_paw", 41, 72, 0F, 12.2F, 0.8F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition forel = joint(body, "forel", 3.12F, -3.1F, -4.81F);
        box(forel, "forel_upper", 51, 30, 0F, 2.195F, 0.15F, 3, 10, 5, 0.0880994F, 0F, -0F);
        box(forel, "forel_lower", 41, 47, 0.09F, 10.75F, 0.195F, 2, 9, 3, -0.0660097F, 0F, -0F);
        box(forel, "forel_paw", 57, 72, 0F, 16.1F, -0.73F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition hindl = joint(body, "hindl", 2.73F, 0.8F, 10.9F);
        box(hindl, "hindl_thigh", 21, 47, 0F, 1.59F, -0.76F, 4, 8, 5, -0.3413894F, 0F, -0F);
        box(hindl, "hindl_calf", 113, 47, 0.11F, 6.815F, -0.215F, 3, 6, 3, 0.7056706F, 0F, -0F);
        box(hindl, "hindl_hock", 73, 72, 0F, 10.24F, 1.22F, 2, 4, 2, -0.2547006F, 0F, -0F);
        box(hindl, "hindl_paw", 83, 72, 0F, 12.2F, 0.06F, 3, 2, 4, 0F, 0F, 0F);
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
