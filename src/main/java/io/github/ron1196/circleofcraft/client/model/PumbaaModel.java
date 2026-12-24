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
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.NotNull;

public class PumbaaModel extends EntityModel<Mob> {
    private final ModelPart root;
    final PumbaaMotion motion;

    public PumbaaModel(ModelPart bakedRoot) {
        root = bakedRoot.getChild("root");
        motion = new PumbaaMotion(root);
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
        PartDefinition body = joint(root, "body", 0F, -11F, 1F);
        box(body, "ribcage", 1, 1, 0F, -0.55F, 0.95F, 13, 11, 16, 0F, 0F, 0F);
        box(body, "brisket", 61, 1, 0F, -0.85F, -5.45F, 12, 12, 9, -0.12217305F, 0F, 0F);
        box(body, "croup", 51, 30, 0F, -0.46F, 8.1F, 12, 10, 6, 0.08726646F, 0F, 0F);
        box(body, "belly", 1, 30, 0F, 4.05F, 0.1F, 11, 4, 13, 0F, 0F, 0F);
        box(body, "withers", 23, 78, 0F, -6.7F, -1.9F, 4, 3, 6, 0.2443461F, 0F, 0F);
        box(body, "back_lock", 27, 89, 0F, -6.13F, 1.98F, 3, 2, 5, 0.15707963F, 0F, 0F);
        PartDefinition head = joint(body, "head", 0F, -3F, -6.3F);
        box(head, "throat", 89, 30, 0F, 1F, -2.1F, 10, 8, 8, -0.13962634F, 0F, 0F);
        box(head, "forehead", 1, 49, 0F, -3.45F, -2.75F, 11, 7, 7, 0F, 0F, 0F);
        box(head, "bridge", 39, 49, 0.04F, -1.06F, -6.95F, 7, 4, 7, -0.17453293F, 0F, 0F);
        box(head, "nose", 69, 78, 0F, -0.82F, -10.7F, 9, 4, 3, -0.10471976F, 0F, 0F);
        box(head, "nose_ridge", 101, 89, 0F, -2.49F, -10.56F, 7, 2, 3, -0.10471976F, 0F, 0F);
        box(head, "cheek_l", 55, 65, 4.05F, -0.05F, -5.25F, 3, 4, 6, -0.08726646F, -0.13962634F, 0.08726646F);
        box(head, "wart_l", 1, 98, 5.21F, -2.69F, -4.35F, 2, 2, 3, -0.12217305F, -0.26179939F, -0.20943951F);
        box(head, "tusk_root_l", 29, 98, 5.42F, 0.37F, -7.4F, 4, 2, 3, 0F, 0.08726646F, -0.06981317F);
        box(head, "tusk_bend_l", 45, 98, 7.09F, -0.52F, -7.62F, 2, 3, 2, 0F, 0F, 0.2443461F);
        box(head, "tusk_tip_l", 39, 105, 7.2F, -2.63F, -7.77F, 1, 3, 1, -0.13962634F, 0F, -0.26179939F);
        box(head, "cheek_r", 75, 65, -4.05F, -0.05F, -5.25F, 3, 4, 6, -0.08726646F, 0.13962634F, -0.08726646F);
        box(head, "wart_r", 83, 98, -5.21F, -2.69F, -4.35F, 2, 2, 3, -0.12217305F, 0.26179939F, 0.20943951F);
        box(head, "tusk_root_r", 111, 98, -5.42F, 0.37F, -7.4F, 4, 2, 3, 0F, -0.08726646F, 0.06981317F);
        box(head, "tusk_bend_r", 1, 105, -7.09F, -0.52F, -7.62F, 2, 3, 2, 0F, 0F, -0.2443461F);
        box(head, "tusk_tip_r", 45, 105, -7.2F, -2.63F, -7.77F, 1, 3, 1, -0.13962634F, 0F, 0.26179939F);
        box(head, "poll", 45, 78, 0F, -6.9F, -1.31F, 5, 2, 6, -0.10471976F, 0F, 0F);
        box(head, "ruff", 1, 78, -0.04F, -5.54F, 1.6F, 5, 4, 5, 0.33161256F, 0F, 0F);
        PartDefinition tail = joint(body, "tail", 0F, -2F, 9.4F);
        box(tail, "tail_base", 45, 89, 0.065F, -1.35F, 1.245F, 2, 5, 2, 0.55083672F, 0F, -3.10337598F);
        box(tail, "tail_stem", 83, 89, 0.28F, -4.985F, 2.46F, 1, 5, 1, 0.09559193F, 0F, -3.07305031F);
        box(tail, "tail_hook", 51, 105, 0.49F, -7.525F, 3.5F, 1, 3, 1, 1.05782662F, 0F, -3.01594232F);
        PartDefinition forel = joint(body, "forel", 4.1F, 2.4F, -5.47F);
        box(forel, "forel_thigh", 69, 49, 0F, 1F, 0F, 4, 6, 5, -0.10471976F, 0F, 0F);
        PartDefinition hindl = joint(body, "hindl", 4.33F, 2.4F, 7.13F);
        box(hindl, "hindl_thigh", 89, 49, 0F, 1F, 0F, 4, 6, 5, 0.17453293F, 0F, 0F);
        PartDefinition forer = joint(body, "forer", -4.1F, 2.4F, -5.47F);
        box(forer, "forer_thigh", 109, 49, 0F, 1F, 0F, 4, 6, 5, -0.10471976F, 0F, 0F);
        PartDefinition hindr = joint(body, "hindr", -4.33F, 2.4F, 7.13F);
        box(hindr, "hindr_thigh", 1, 65, 0F, 1F, 0F, 4, 6, 5, 0.17453293F, 0F, 0F);
        PartDefinition pinna_l = joint(head, "pinna_l", 4.9F, -5.55F, -1.3F);
        box(pinna_l, "ear_l", 13, 98, 1.68F, -0.72F, 0.38F, 5, 3, 2, 0F, -0.2443461F, -0.45378561F);
        box(pinna_l, "ear_tip_l", 65, 105, 3.52F, -1.99F, 0.84F, 3, 2, 1, 0F, -0.2443461F, -0.59341195F);
        PartDefinition lid_l = joint(head, "lid_l", 3F, -4.45F, -5.56F);
        box(lid_l, "blink_l", 68, 105, 0F, 0F, 0F, 3, 3, 1, 0F, 0F, 0F);
        PartDefinition pinna_r = joint(head, "pinna_r", -4.9F, -5.55F, -1.3F);
        box(pinna_r, "ear_r", 95, 98, -1.68F, -0.72F, 0.38F, 5, 3, 2, 0F, 0.2443461F, 0.45378561F);
        box(pinna_r, "ear_tip_r", 75, 105, -3.52F, -1.99F, 0.84F, 3, 2, 1, 0F, 0.2443461F, 0.59341195F);
        PartDefinition lid_r = joint(head, "lid_r", -3F, -4.45F, -5.56F);
        box(lid_r, "blink_r", 68, 105, 0F, 0F, 0F, 3, 3, 1, 0F, 0F, 0F);
        PartDefinition mandible = joint(head, "mandible", 0F, 1.6F, -3.68F);
        box(mandible, "jaw", 21, 65, 0F, 1.11F, -3.32F, 8, 2, 8, 0.06981317F, 0F, 0F);
        box(mandible, "incisor", 85, 105, -1.76F, 0.22F, -6.41F, 1, 1, 1, 0F, 0F, 0F);
        PartDefinition lining = joint(head, "lining", 0F, 1.3F, -4.05F);
        box(lining, "mouth", 95, 65, 0F, 0.49F, -2.92F, 7, 2, 7, 0.06981317F, 0F, 0F);
        PartDefinition mane = joint(head, "mane", 0F, -6.4F, -1.95F);
        box(mane, "crest_centre", 11, 89, -0.18F, -1.65F, 0.59F, 2, 2, 5, -0.33161256F, 0.08726646F, 0F);
        box(mane, "crest_right", 55, 89, -1.67F, -1.32F, 1.25F, 2, 2, 4, -0.2268928F, -0.17453293F, 0F);
        box(mane, "crest_left", 69, 89, 1.5F, -1.21F, 1.55F, 2, 2, 4, -0.26179939F, 0.20943951F, 0F);
        PartDefinition brush = joint(tail, "brush", 0.46F, -7.65F, 3.76F);
        box(brush, "tail_brush", 89, 89, 0.09F, 0.4F, 0.88F, 2, 3, 3, 0.27925268F, 0F, 0.08726646F);
        box(brush, "tail_point", 57, 105, 0.27F, 1.85F, 1.31F, 1, 2, 2, 0.13962634F, 0F, 0.13962634F);
        PartDefinition forelKnee = joint(forel, "forelKnee", 0F, 2.95F, 0F);
        box(forelKnee, "forel_shank", 95, 78, 0F, 1.82F, 0.07F, 2, 5, 2, 0.06981317F, 0F, 0F);
        PartDefinition forelFoot = joint(forelKnee, "forelFoot", 0F, 4.65F, -0.36F);
        box(forelFoot, "forel_hoof", 55, 98, 0F, 0F, 0F, 3, 2, 3, 0F, 0F, 0F);
        PartDefinition hindrKnee = joint(hindr, "hindrKnee", 0F, 2.95F, 0F);
        box(hindrKnee, "hindr_shank", 1, 89, 0F, 1.82F, 0.35F, 2, 5, 2, -0.15707963F, 0F, 0F);
        PartDefinition hindrFoot = joint(hindrKnee, "hindrFoot", 0F, 4.65F, -0.36F);
        box(hindrFoot, "hindr_hoof", 25, 105, 0F, 0F, 0F, 3, 2, 3, 0F, 0F, 0F);
        PartDefinition forerKnee = joint(forer, "forerKnee", 0F, 2.95F, 0F);
        box(forerKnee, "forer_shank", 115, 78, 0F, 1.82F, 0.07F, 2, 5, 2, 0.06981317F, 0F, 0F);
        PartDefinition forerFoot = joint(forerKnee, "forerFoot", 0F, 4.65F, -0.36F);
        box(forerFoot, "forer_hoof", 11, 105, 0F, 0F, 0F, 3, 2, 3, 0F, 0F, 0F);
        PartDefinition hindlKnee = joint(hindl, "hindlKnee", 0F, 2.95F, 0F);
        box(hindlKnee, "hindl_shank", 105, 78, 0F, 1.82F, 0.35F, 2, 5, 2, -0.15707963F, 0F, 0F);
        PartDefinition hindlFoot = joint(hindlKnee, "hindlFoot", 0F, 4.65F, -0.36F);
        box(hindlFoot, "hindl_hoof", 69, 98, 0F, 0F, 0F, 3, 2, 3, 0F, 0F, 0F);
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(
            @NotNull Mob entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        motion.play(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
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
