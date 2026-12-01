package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.ron1196.circleofcraft.entity.animal.GemsbokEntity;
import io.github.ron1196.circleofcraft.entity.animal.ModAnimal;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class GemsbokModel<T extends ModAnimal> extends HierarchicalModel<T> {

    private final ModelPart root;
    private final ModelPart neck;
    private final ModelPart tail;
    private final ModelPart tailTip;

    public GemsbokModel(ModelPart baked) {
        this.root = baked.getChild("Root");
        this.neck = this.root.getChild("body").getChild("neck");
        this.tail = this.root.getChild("body").getChild("tail");
        this.tailTip = this.tail.getChild("Tail2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();
        PartDefinition p_Root = parts.addOrReplaceChild("Root", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition p_Body = p_Root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-5F, -5F, -6F, 10F, 10F, 17F)
                        .texOffs(66, 71)
                        .addBox(-5.5F, -6.95F, -8F, 11F, 12F, 10F),
                PartPose.offset(0F, -14F, 0F));
        PartDefinition p_Head =
                p_Body.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offset(0F, -1F, -8F));
        PartDefinition p_bone = p_Head.addOrReplaceChild(
                "bone",
                CubeListBuilder.create()
                        .texOffs(6, 33)
                        .addBox(-3.5F, -7F, -5F, 7F, 12F, 7F)
                        .texOffs(20, 52)
                        .addBox(-2.5F, -6F, -10F, 5F, 4F, 5F)
                        .texOffs(75, 51)
                        .addBox(-1F, -9F, -1F, 2F, 7F, 5F)
                        .texOffs(26, 108)
                        .addBox(1F, -18F, -5F, 2F, 11F, 3F)
                        .texOffs(61, 107)
                        .addBox(1F, -18F, -2F, 2F, 3F, 10F)
                        .texOffs(61, 107)
                        .mirror()
                        .addBox(-3F, -18F, -2F, 2F, 3F, 10F)
                        .mirror(false)
                        .texOffs(26, 108)
                        .mirror()
                        .addBox(-3F, -18F, -5F, 2F, 11F, 3F)
                        .mirror(false),
                PartPose.offset(0F, -3F, 1F));
        p_bone.addOrReplaceChild(
                "boneHorn0",
                CubeListBuilder.create().texOffs(54, 0).addBox(-1F, -16F, -1F, 2F, 16F, 2F),
                PartPose.offsetAndRotation(2F, -6.25F, -3F, -45F * Mth.DEG_TO_RAD, 0F, 0F));
        p_bone.addOrReplaceChild(
                "boneHorn1",
                CubeListBuilder.create().texOffs(54, 0).addBox(-1F, -16F, -1F, 2F, 16F, 2F),
                PartPose.offsetAndRotation(-2F, -6.25F, -3F, -45F * Mth.DEG_TO_RAD, 0F, 0F));
        PartDefinition p_Ear1 = p_bone.addOrReplaceChild(
                "leftEar",
                CubeListBuilder.create().texOffs(54, 18).addBox(-1F, -2F, -1F, 4F, 3F, 1F),
                PartPose.offset(4F, -7F, 0F));
        PartDefinition p_Ear2 = p_bone.addOrReplaceChild(
                "rightEar",
                CubeListBuilder.create().texOffs(54, 22).addBox(-3F, -2F, -1F, 4F, 3F, 1F),
                PartPose.offset(-4F, -7F, 0F));
        PartDefinition p_Tail1 = p_Body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create().texOffs(1, 53).addBox(-1F, -1.5F, 0F, 2F, 2F, 7F),
                PartPose.offset(0F, -5.25F, 10.5F));
        PartDefinition p_Tail2 = p_Tail1.addOrReplaceChild(
                "Tail2",
                CubeListBuilder.create().texOffs(40, 27).addBox(-1.5F, -1.5F, -1F, 3F, 3F, 12F),
                PartPose.offset(0F, -0.5F, 7F));
        PartDefinition frontLegs = p_Root.addOrReplaceChild("frontLegs", CubeListBuilder.create(), PartPose.ZERO);
        frontLegs.addOrReplaceChild(
                "leftArm",
                CubeListBuilder.create().texOffs(48, 59).addBox(-2F, -1F, -1F, 3F, 10F, 3F),
                PartPose.offset(3F, -9F, -4.75F));
        frontLegs.addOrReplaceChild(
                "rightArm",
                CubeListBuilder.create()
                        .texOffs(48, 59)
                        .mirror()
                        .addBox(-1F, -1F, -1F, 3F, 10F, 3F)
                        .mirror(false),
                PartPose.offset(-3F, -9F, -4.75F));
        PartDefinition backLegs = p_Root.addOrReplaceChild("backLegs", CubeListBuilder.create(), PartPose.ZERO);
        backLegs.addOrReplaceChild(
                "leftLeg",
                CubeListBuilder.create()
                        .texOffs(0, 62)
                        .mirror()
                        .addBox(-1F, -1F, -1F, 3F, 10F, 3F)
                        .mirror(false),
                PartPose.offset(2F, -9F, 10F));
        backLegs.addOrReplaceChild(
                "rightLeg",
                CubeListBuilder.create().texOffs(0, 62).addBox(-1F, -1F, -1F, 3F, 10F, 3F),
                PartPose.offset(-3F, -9F, 10F));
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
        this.root().getAllParts().forEach(ModelPart::resetPose);
        if (entity instanceof GemsbokEntity gemsbok) {
            var animation = gemsbok.animations();
            float idle = animation.idleWeight;
            float walk = animation.walkWeight;
            float run = animation.runWeight;
            float sum = idle + walk + run;
            if (sum > 1.0E-4F) {
                idle /= sum;
                walk /= sum;
                run /= sum;
            }
            float tailX = this.tail.x;
            float tailY = this.tail.y;
            float tailZ = this.tail.z;
            ClipBlend.apply(this, animation.idle, ZebraAnimation.ZEBRA_IDLE, ageInTicks, 1.0F, idle);
            ClipBlend.apply(
                    this,
                    animation.walk,
                    ZebraAnimation.ZEBRA_WALK,
                    ageInTicks,
                    LionModel.playbackSpeed(entity, limbSwingAmount, 2.0F),
                    walk);
            ClipBlend.apply(
                    this,
                    animation.run,
                    ZebraAnimation.ZEBRA_RUN,
                    ageInTicks,
                    LionModel.playbackSpeed(entity, limbSwingAmount, 1.5F),
                    run);
            this.tail.x = tailX;
            this.tail.y = tailY;
            this.tail.z = tailZ;
            HerdTails.gemsbok(this.tail, this.tailTip, ageInTicks / 20.0F, idle, walk + run);
        }
        this.neck.xRot += headPitch * Mth.DEG_TO_RAD;
        this.neck.yRot += netHeadYaw * Mth.DEG_TO_RAD;
    }

    @Override
    public @NotNull ModelPart root() {
        return this.root;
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
