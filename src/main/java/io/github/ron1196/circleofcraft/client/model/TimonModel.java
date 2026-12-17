package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class TimonModel<T extends net.minecraft.world.entity.Mob> extends EntityModel<T> {

    private final ModelPart root;
    private final Map<String, ModelPart> bones = new HashMap<>();

    public TimonModel(ModelPart baked) {
        this.root = baked.getChild("meerkat");
        this.bones.put("meerkat", this.root);
        this.bones.put("body", this.root.getChild("body"));
        this.bones.put("body2", this.bones.get("body").getChild("body2"));
        this.bones.put("tail", this.bones.get("body2").getChild("tail"));
        this.bones.put("leg2", this.bones.get("body").getChild("leg2"));
        this.bones.put("leg1", this.bones.get("body").getChild("leg1"));
        this.bones.put("rotatehead", this.bones.get("body").getChild("rotatehead"));
        this.bones.put("head", this.bones.get("rotatehead").getChild("head"));
        this.bones.put("head2", this.bones.get("head").getChild("head2"));
        this.bones.put("leg3", this.root.getChild("leg3"));
        this.bones.put("leg4", this.root.getChild("leg4"));
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_meerkat =
                root.addOrReplaceChild("meerkat", CubeListBuilder.create(), PartPose.offset(-4.75F, 24F, 3F));
        PartDefinition p_body =
                p_meerkat.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(5.75F, -3F, -2F));
        PartDefinition p_body2 = p_body.addOrReplaceChild(
                "body2",
                CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -2.5F, -5F, 5F, 5F, 10F),
                PartPose.offset(-1F, -2.5F, -2F));
        PartDefinition p_tail = p_body2.addOrReplaceChild(
                "tail",
                CubeListBuilder.create().texOffs(10, 23).addBox(-1F, -8F, 0F, 2F, 8F, 1F),
                PartPose.offset(0F, -1.5F, 5F));
        PartDefinition p_leg2 = p_body.addOrReplaceChild(
                "leg2",
                CubeListBuilder.create().texOffs(16, 23).addBox(-1.25F, -0.5F, -1F, 2F, 5F, 2F),
                PartPose.offset(-2.75F, -1.5F, -5.75F));
        PartDefinition p_leg1 = p_body.addOrReplaceChild(
                "leg1",
                CubeListBuilder.create().texOffs(16, 23).addBox(-0.75F, -0.5F, -1F, 2F, 5F, 2F),
                PartPose.offset(0.75F, -1.5F, -5.75F));
        PartDefinition p_rotatehead =
                p_body.addOrReplaceChild("rotatehead", CubeListBuilder.create(), PartPose.offset(-1F, -3F, -7F));
        PartDefinition p_head =
                p_rotatehead.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0F, 0F, 0F));
        PartDefinition p_head2 = p_head.addOrReplaceChild(
                "head2",
                CubeListBuilder.create()
                        .texOffs(0, 23)
                        .addBox(-1F, -2F, -4.9F, 2F, 2F, 3F)
                        .texOffs(0, 28)
                        .addBox(-3F, -3F, -1F, 1F, 2F, 2F)
                        .texOffs(0, 15)
                        .addBox(-2.5F, -4F, -2.9F, 5F, 4F, 4F)
                        .texOffs(24, 26)
                        .addBox(2F, -3F, -1F, 1F, 2F, 2F),
                PartPose.offset(0F, 1F, -0.1F));
        PartDefinition p_leg3 = p_meerkat.addOrReplaceChild(
                "leg3",
                CubeListBuilder.create()
                        .texOffs(18, 15)
                        .addBox(-0.75F, -0.5F, -1.5F, 2F, 5F, 3F)
                        .texOffs(24, 23)
                        .addBox(-0.75F, 3.5F, -3.5F, 2F, 1F, 2F),
                PartPose.offset(6.5F, -4.5F, -0.4F));
        PartDefinition p_leg4 = p_meerkat.addOrReplaceChild(
                "leg4",
                CubeListBuilder.create()
                        .texOffs(18, 15)
                        .addBox(-1.25F, -0.5F, -1.4F, 2F, 5F, 3F)
                        .texOffs(24, 23)
                        .addBox(-1.25F, 3.5F, -3.4F, 2F, 1F, 2F),
                PartPose.offset(3F, -4.5F, -0.5F));
        return LayerDefinition.create(mesh, 32, 32);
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
        float time = ageInTicks / 20.0F;
        float moving = Mth.clamp((limbSwingAmount - 0.04F) / 0.08F, 0.0F, 1.0F);
        moving = moving * moving * (3.0F - 2.0F * moving);
        if (moving < 1.0F) {
            TimonAnimation.idle(this.bones, time, 1.0F - moving);
        }
        if (moving > 0.0F) {
            TimonAnimation.walk(this.bones, time, moving);
        }
        ModelPart look = this.bones.get("head2");
        if (look != null) {
            look.xRot += headPitch * Mth.DEG_TO_RAD;
            look.yRot += netHeadYaw * Mth.DEG_TO_RAD;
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
        this.root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
