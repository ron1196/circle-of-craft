package io.github.ron1196.circleofcraft.client.model;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** Bone geometry using the same pivots as GenericHyenaModel. */
public final class SkeletalHyenaLayer {
    private SkeletalHyenaLayer() {}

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
        PartDefinition body = joint(root, "body", 0F, -14.8F, 0F);
        box(body, "neck", 79, 13, 0F, -3.35F, -10.65F, 4, 4, 10, 0.0872665F, 0F, 0F);
        box(body, "withers", 46, 16, 0F, -3.6F, -5.68F, 8, 5, 5, -0.2268928F, 0F, 0F);
        box(body, "backbone", 1, 1, 0F, -3.05F, 1.2F, 3, 3, 19, -0.296706F, 0F, 0F);
        box(body, "rump", 79, 1, 0F, 0.84F, 9.62F, 8, 4, 7, -0.2268928F, 0F, 0F);
        box(body, "crest0", 66, 63, 0F, -6.9838F, -6.1F, 2, 3, 2, -0.3839724F, 0F, 0F);
        box(body, "crest1", 75, 63, 0F, -6.21268F, -3.58F, 2, 3, 2, -0.3839724F, 0F, 0F);
        box(body, "crest2", 84, 63, 0F, -5.44156F, -1.06F, 2, 3, 2, -0.3839724F, 0F, 0F);
        box(body, "crest3", 35, 64, 0F, -4.67044F, 1.46F, 2, 2, 2, -0.3839724F, 0F, 0F);
        box(body, "crest4", 44, 64, 0F, -3.89932F, 3.98F, 2, 2, 2, -0.3839724F, 0F, 0F);
        box(body, "crest5", 1, 65, 0F, -3.1282F, 6.5F, 2, 2, 2, -0.3839724F, 0F, 0F);
        box(body, "crest6", 10, 65, 0F, -2.35708F, 9.02F, 2, 2, 2, -0.3839724F, 0F, 0F);
        box(body, "arch0", 16, 39, 0F, -4.4983F, -4.35F, 9, 2, 1, -0.2617994F, 0F, 0F);
        box(body, "rib0l", 115, 52, 3.75F, -1.4983F, -4.06F, 1, 7, 1, 0.1047198F, 0F, 0.0872665F);
        box(body, "hook0l", 105, 68, 2.55F, 1.4217F, -3.76F, 3, 1, 1, 0.0698132F, 0F, 0.3141593F);
        box(body, "rib0r", 120, 52, -3.75F, -1.4983F, -4.06F, 1, 7, 1, 0.1047198F, 0F, -0.0872665F);
        box(body, "hook0r", 114, 68, -2.55F, 1.4217F, -3.76F, 3, 1, 1, 0.0698132F, 0F, -0.3141593F);
        box(body, "arch1", 37, 40, 0F, -3.80368F, -2.08F, 9, 2, 1, -0.2617994F, 0F, 0F);
        box(body, "rib1l", 97, 53, 3.75F, -0.80368F, -1.79F, 1, 7, 1, 0.1047198F, 0F, 0.0872665F);
        box(body, "hook1l", 19, 69, 2.55F, 2.11632F, -1.49F, 3, 1, 1, 0.0698132F, 0F, 0.3141593F);
        box(body, "rib1r", 102, 53, -3.75F, -0.80368F, -1.79F, 1, 7, 1, 0.1047198F, 0F, -0.0872665F);
        box(body, "hook1r", 28, 69, -2.55F, 2.11632F, -1.49F, 3, 1, 1, 0.0698132F, 0F, -0.3141593F);
        box(body, "arch2", 99, 40, 0F, -3.10906F, 0.19F, 9, 2, 1, -0.2617994F, 0F, 0F);
        box(body, "rib2l", 107, 53, 3.75F, -0.10906F, 0.48F, 1, 7, 1, 0.1047198F, 0F, 0.0872665F);
        box(body, "hook2l", 37, 69, 2.55F, 2.81094F, 0.78F, 3, 1, 1, 0.0698132F, 0F, 0.3141593F);
        box(body, "rib2r", 42, 55, -3.75F, -0.10906F, 0.48F, 1, 7, 1, 0.1047198F, 0F, -0.0872665F);
        box(body, "hook2r", 46, 69, -2.55F, 2.81094F, 0.78F, 3, 1, 1, 0.0698132F, 0F, -0.3141593F);
        box(body, "arch3", 16, 43, 0F, -2.41444F, 2.46F, 8, 2, 1, -0.2617994F, 0F, 0F);
        box(body, "rib3l", 47, 55, 3.25F, 0.58556F, 2.75F, 1, 7, 1, 0.1047198F, 0F, 0.0872665F);
        box(body, "hook3l", 55, 69, 2.05F, 3.50556F, 3.05F, 3, 1, 1, 0.0698132F, 0F, 0.3141593F);
        box(body, "rib3r", 52, 55, -3.25F, 0.58556F, 2.75F, 1, 7, 1, 0.1047198F, 0F, -0.0872665F);
        box(body, "hook3r", 64, 69, -2.05F, 3.50556F, 3.05F, 3, 1, 1, 0.0698132F, 0F, -0.3141593F);
        box(body, "arch4", 35, 44, 0F, -1.71982F, 4.73F, 8, 2, 1, -0.2617994F, 0F, 0F);
        box(body, "rib4l", 16, 56, 3.25F, 1.28018F, 5.02F, 1, 7, 1, 0.1047198F, 0F, 0.0872665F);
        box(body, "hook4l", 73, 69, 2.05F, 4.20018F, 5.32F, 3, 1, 1, 0.0698132F, 0F, 0.3141593F);
        box(body, "rib4r", 21, 56, -3.25F, 1.28018F, 5.02F, 1, 7, 1, 0.1047198F, 0F, -0.0872665F);
        box(body, "hook4r", 82, 69, -2.05F, 4.20018F, 5.32F, 3, 1, 1, 0.0698132F, 0F, -0.3141593F);
        box(body, "sternum", 1, 24, 0F, 3.58F, 0.49F, 3, 2, 12, -0.296706F, 0F, 0F);
        box(body, "blade_l", 58, 37, 3.75F, -3.66F, -5.91F, 2, 6, 5, -0.3665191F, 0.0698132F, 0.1570796F);
        box(body, "blade_r", 1, 39, -3.75F, -3.66F, -5.91F, 2, 6, 5, -0.3665191F, -0.0698132F, -0.1570796F);
        PartDefinition head = joint(body, "head", 0F, -3.2F, -12.3F);
        box(head, "skull", 46, 1, 0F, -0.15F, -3.95F, 9, 7, 7, 0F, 0F, 0F);
        box(head, "muzzle", 58, 28, 0F, 2.12F, -8.41F, 6, 3, 5, 0.122173F, 0F, 0F);
        box(head, "nose", 83, 58, 0F, 1.65F, -10.66F, 4, 2, 2, 0.1396263F, 0F, 0F);
        box(head, "cheek_r", 100, 44, -3.79F, 2.05F, -4.7F, 2, 3, 5, 0.1570796F, -0.1919862F, -0.122173F);
        box(head, "cheek_l", 16, 47, 3.79F, 2.05F, -4.7F, 2, 3, 5, 0.1570796F, 0.1919862F, 0.122173F);
        box(head, "fang_l", 123, 66, 1.94F, 3.85F, -9.97F, 1, 2, 1, 0.1047198F, 0F, 0F);
        box(head, "fang_r", 91, 69, -1.94F, 3.85F, -9.97F, 1, 2, 1, 0.1047198F, 0F, 0F);
        PartDefinition tail = joint(body, "tail", 0F, 1.55F, 12.3F);
        box(tail, "tail_root", 91, 41, 0.09F, 1.04F, 1.475F, 2, 7, 2, 1.0214047F, 0F, -0.0646579F);
        box(tail, "tail_brush", 73, 47, 0.475F, 3.61F, 5.005F, 2, 6, 2, 0.8550417F, 0F, -0.2028666F);
        box(tail, "tail_tip", 121, 61, 0.855F, 5.35F, 7.21F, 1, 3, 1, 0.9812343F, 0F, -0.2061213F);
        PartDefinition forer = joint(body, "forer", -3.52F, -2.9F, -5.8F);
        box(forer, "forer_upper", 110, 1, -0.02F, 2.55F, 0.225F, 3, 11, 3, 0.0298878F, 0F, 0.0041237F);
        box(forer, "elbow_r", 1, 58, -0.01F, 6.95F, 0.3F, 3, 3, 3, 0.1396263F, 0F, 0F);
        PartDefinition hindr = joint(body, "hindr", -3F, 1.8F, 8.95F);
        box(hindr, "hindr_hip", 32, 24, -0.075F, 1.335F, -1.065F, 3, 9, 3, -0.2847651F, 0F, 0.0212132F);
        box(hindr, "knee_r", 70, 56, -0.12F, 4.38F, -1.95F, 3, 3, 3, -0.2617994F, 0F, 0F);
        PartDefinition forel = joint(body, "forel", 3.52F, -2.9F, -5.8F);
        box(forel, "forel_upper", 108, 16, 0.02F, 2.55F, 0.225F, 3, 11, 3, 0.0298878F, 0F, -0.0041237F);
        box(forel, "elbow_l", 57, 56, 0.01F, 6.95F, 0.3F, 3, 3, 3, 0.1396263F, 0F, 0F);
        PartDefinition hindl = joint(body, "hindl", 3F, 1.8F, 8.95F);
        box(hindl, "hindl_hip", 45, 27, 0.075F, 1.335F, -1.065F, 3, 9, 3, -0.2847651F, 0F, -0.0212132F);
        box(hindl, "knee_l", 26, 56, 0.12F, 4.38F, -1.95F, 3, 3, 3, -0.2617994F, 0F, 0F);
        PartDefinition mandible = joint(head, "mandible", 0F, 3.37F, -5.25F);
        box(mandible, "jaw", 99, 31, 0F, 0.75F, -2.37F, 5, 2, 6, 0.1047198F, 0F, 0F);
        PartDefinition earl = joint(head, "earl", 3.7F, -2.4F, -2.6F);
        box(earl, "ear_root_l", 31, 48, 0.48F, -1.39F, 0.15F, 3, 5, 2, -0.1745329F, 0.2094395F, 0.4014257F);
        box(earl, "ear_cap_l", 57, 63, 1.4F, -3.6F, 0.47F, 2, 3, 2, -0.2268928F, 0.2094395F, 0.4363323F);
        PartDefinition forelShin = joint(body, "forelShin", 3.66F, 13.44F, -6.35F);
        box(forelShin, "forel_lower", 90, 28, -0.05F, -4.47F, 0.46F, 2, 10, 2, -0.1025409F, 0F, -0.0111852F);
        PartDefinition forelFoot = joint(body, "forelFoot", 3.66F, 13.45F, -6.35F);
        box(forelFoot, "forel_paw", 1, 51, 0F, 0.35F, -0.59F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition hindlShin = joint(body, "hindlShin", 3.1F, 10.24F, 11.24F);
        box(hindlShin, "hindl_hock", 82, 41, 0.02F, -1.785F, -2.195F, 2, 7, 2, 0.887982F, 0F, 0.0168051F);
        PartDefinition hindlFoot = joint(body, "hindlFoot", 3.1F, 13.45F, 10.95F);
        box(hindlFoot, "hindl_heel", 96, 62, -0.005F, -1.6F, 0.145F, 2, 4, 2, -0.0898194F, 0F, -0.0031056F);
        box(hindlFoot, "hindl_paw", 82, 51, 0F, 0.35F, -0.65F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition earr = joint(head, "earr", -3.7F, -2.4F, -2.6F);
        box(earr, "ear_root_r", 115, 44, -0.48F, -1.39F, 0.15F, 3, 5, 2, -0.1745329F, -0.2094395F, -0.3316126F);
        box(earr, "ear_cap_r", 26, 63, -1.4F, -3.6F, 0.47F, 2, 3, 2, -0.2268928F, -0.2094395F, -0.3665191F);
        PartDefinition forerShin = joint(body, "forerShin", -3.66F, 13.44F, -6.35F);
        box(forerShin, "forer_lower", 81, 28, 0.05F, -4.47F, 0.46F, 2, 10, 2, -0.1025409F, 0F, 0.0111852F);
        PartDefinition forerFoot = joint(body, "forerFoot", -3.66F, 13.45F, -6.35F);
        box(forerFoot, "forer_paw", 42, 48, 0F, 0.35F, -0.59F, 3, 2, 4, 0F, 0F, 0F);
        PartDefinition hindrShin = joint(body, "hindrShin", -3.1F, 10.24F, 11.24F);
        box(hindrShin, "hindr_hock", 73, 37, -0.02F, -1.785F, -2.195F, 2, 7, 2, 0.887982F, 0F, -0.0168051F);
        PartDefinition hindrFoot = joint(body, "hindrFoot", -3.1F, 13.45F, 10.95F);
        box(hindrFoot, "hindr_heel", 112, 61, 0.005F, -1.6F, 0.145F, 2, 4, 2, -0.0898194F, 0F, 0.0031056F);
        box(hindrFoot, "hindr_paw", 57, 49, 0F, 0.35F, -0.65F, 3, 2, 4, 0F, 0F, 0F);
        // The packed PNG uses two texels for each model-space UV unit.
        return LayerDefinition.create(mesh, 128, 128);
    }
}
