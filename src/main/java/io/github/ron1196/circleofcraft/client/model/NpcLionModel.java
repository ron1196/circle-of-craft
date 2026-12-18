package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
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
import org.jetbrains.annotations.NotNull;

/**
 * Lion model for named NPC characters (Scar, Zira). Preserves their original geometry untouched.
 */
public class NpcLionModel extends EntityModel<Mob> {

    private final ModelPart root;
    private final ModelPart head;

    public NpcLionModel(ModelPart root) {
        this.root = root;
        this.head = root.hasChild("head") ? root.getChild("head") : null;
    }

    public static LayerDefinition createManedBodyLayer() {
        return createLayer(false);
    }

    public static LayerDefinition createManelessBodyLayer() {
        return createLayer(true);
    }

    private static LayerDefinition createLayer(boolean narrow) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4.0F, -4.0F, -7.0F, 8.0F, 8.0F, 8.0F)
                        .texOffs(52, 34)
                        .addBox(-2.0F, 0.0F, -9.0F, 4.0F, 4.0F, 2.0F),
                PartPose.offset(0.0F, 4.0F, -9.0F));

        root.addOrReplaceChild(
                "headwear",
                CubeListBuilder.create()
                        .texOffs(32, 0)
                        .addBox(-4.0F, -4.0F, -7.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.5F)),
                PartPose.offset(0.0F, 4.0F, -9.0F));

        root.addOrReplaceChild(
                "mane",
                CubeListBuilder.create().texOffs(0, 36).addBox(-7.0F, -7.0F, -5.0F, 14.0F, 14.0F, 9.0F),
                PartPose.offset(0.0F, 4.0F, -9.0F));

        float bodyHalf = narrow ? 5.0F : 6.0F;
        float bodyWidth = narrow ? 10.0F : 12.0F;
        float legX = narrow ? 3.0F : 4.0F;

        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 68).addBox(-bodyHalf, -10.0F, -7.0F, bodyWidth, 18.0F, 10.0F),
                PartPose.offset(0.0F, 5.0F, 2.0F));

        root.addOrReplaceChild(
                "leg1",
                CubeListBuilder.create().texOffs(0, 19).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                PartPose.offset(-legX, 12.0F, 7.0F));
        root.addOrReplaceChild(
                "leg2",
                CubeListBuilder.create().texOffs(0, 19).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                PartPose.offset(legX, 12.0F, 7.0F));
        root.addOrReplaceChild(
                "leg3",
                CubeListBuilder.create().texOffs(0, 19).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                PartPose.offset(-legX, 12.0F, -5.0F));
        root.addOrReplaceChild(
                "leg4",
                CubeListBuilder.create().texOffs(0, 19).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                PartPose.offset(legX, 12.0F, -5.0F));

        return LayerDefinition.create(mesh, 64, 96);
    }

    @Override
    public void setupAnim(
            @NotNull Mob entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        if (head != null) {
            head.xRot = headPitch * ((float) Math.PI / 180F);
            head.yRot = netHeadYaw * ((float) Math.PI / 180F);
        }
        animateLeg("leg1", root, limbSwing, limbSwingAmount, false);
        animateLeg("leg2", root, limbSwing, limbSwingAmount, true);
        animateLeg("leg3", root, limbSwing, limbSwingAmount, true);
        animateLeg("leg4", root, limbSwing, limbSwingAmount, false);
        if (head != null) {
            copyRotation("headwear", root, head);
            copyRotation("mane", root, head);
        }
        if (root.hasChild("body")) {
            root.getChild("body").xRot = ((float) Math.PI / 2F);
        }
    }

    private void animateLeg(String name, ModelPart root, float limbSwing, float limbSwingAmount, boolean inverted) {
        if (root.hasChild(name)) {
            float phase = inverted ? (float) Math.PI : 0;
            root.getChild(name).xRot = Mth.cos(limbSwing * 0.6662F + phase) * 1.4F * limbSwingAmount;
        }
    }

    private void copyRotation(String name, ModelPart root, ModelPart source) {
        if (root.hasChild(name)) {
            ModelPart part = root.getChild(name);
            part.xRot = source.xRot;
            part.yRot = source.yRot;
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
        root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
