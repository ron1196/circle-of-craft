package io.github.ron1196.circleofcraft.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.ron1196.circleofcraft.entity.animal.ModAnimal;
import io.github.ron1196.circleofcraft.entity.animal.WildebeestEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class WildebeestModel<T extends ModAnimal> extends HierarchicalModel<T> {

    private final ModelPart root;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart horns;
    private final ModelPart tail;

    public WildebeestModel(ModelPart baked) {
        this.root = baked.getChild("wildebeest");
        this.neck = this.root.getChild("body").getChild("neck");
        this.head = this.neck.getChild("head");
        this.horns = this.head.getChild("horns");
        this.tail = this.root.getChild("body").getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_wildebeest =
                root.addOrReplaceChild("wildebeest", CubeListBuilder.create(), PartPose.offset(-0.25F, 8F, -12F));
        PartDefinition p_body = p_wildebeest.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-6F, -8F, -10.5F, 12F, 16F, 10F)
                        .texOffs(0, 26)
                        .addBox(-5F, -6F, -0.5F, 10F, 13F, 12F)
                        .texOffs(44, 17)
                        .addBox(0F, -11F, -10.5F, 0F, 5F, 14F),
                PartPose.offset(0.25F, -1F, 13.5F));
        PartDefinition neck =
                p_body.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offset(0F, -3F, -9.5F));
        PartDefinition p_head = neck.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(16, 51)
                        .addBox(0F, 3F, -6F, 0F, 6F, 6F)
                        .texOffs(44, 0)
                        .addBox(-3F, -4F, -10F, 6F, 8F, 9F)
                        .texOffs(28, 51)
                        .addBox(-2.5F, 3F, -10.01F, 5F, 3F, 3F)
                        .texOffs(44, 56)
                        .addBox(0F, -8F, -4F, 0F, 5F, 3F),
                PartPose.offset(0F, 0F, 0F));
        PartDefinition p_horns = p_head.addOrReplaceChild(
                "horns",
                CubeListBuilder.create()
                        .texOffs(56, 36)
                        .addBox(0F, -25F, -19F, 5F, 2F, 2F)
                        .texOffs(56, 44)
                        .addBox(-7F, -28F, -19F, 2F, 3F, 2F)
                        .texOffs(56, 40)
                        .addBox(-7F, -25F, -19F, 5F, 2F, 2F)
                        .texOffs(56, 44)
                        .addBox(3F, -28F, -19F, 2F, 3F, 2F),
                PartPose.offset(1F, 20F, 11F));
        PartDefinition p_ear2 = p_head.addOrReplaceChild(
                "rightEar",
                CubeListBuilder.create().texOffs(56, 49).addBox(-3F, -1F, -0.5F, 3F, 2F, 1F),
                PartPose.offset(-3F, -2F, -6.5F));
        PartDefinition p_ear = p_head.addOrReplaceChild(
                "leftEar",
                CubeListBuilder.create().texOffs(50, 56).addBox(1F, -1F, -0.5F, 3F, 2F, 1F),
                PartPose.offset(2F, -2F, -6.5F));
        p_body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create().texOffs(44, 36).addBox(-1.5F, 0F, 0F, 3F, 17F, 3F),
                PartPose.offset(0F, -5F, 11.5F));
        PartDefinition frontLegs = p_wildebeest.addOrReplaceChild("frontLegs", CubeListBuilder.create(), PartPose.ZERO);
        frontLegs.addOrReplaceChild(
                "leftArm",
                CubeListBuilder.create().texOffs(0, 51).addBox(-1.35F, -1F, -1.5F, 4F, 11F, 4F),
                PartPose.offset(2.5F, 6F, 5.5F));
        frontLegs.addOrReplaceChild(
                "rightArm",
                CubeListBuilder.create().texOffs(0, 51).addBox(-1.65F, -1F, -1.5F, 4F, 11F, 4F),
                PartPose.offset(-3F, 6F, 5.5F));
        PartDefinition backLegs = p_wildebeest.addOrReplaceChild("backLegs", CubeListBuilder.create(), PartPose.ZERO);
        backLegs.addOrReplaceChild(
                "leftLeg",
                CubeListBuilder.create().texOffs(0, 51).addBox(-1.35F, -1F, -1.5F, 4F, 11F, 4F),
                PartPose.offset(2.5F, 6F, 21.5F));
        backLegs.addOrReplaceChild(
                "rightLeg",
                CubeListBuilder.create().texOffs(0, 51).addBox(-1.15F, -1F, -1.5F, 4F, 11F, 4F),
                PartPose.offset(-3.5F, 6F, 21.5F));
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
        if (entity instanceof WildebeestEntity wildebeest) {
            var animation = wildebeest.animations();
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
            HerdTails.wildebeest(this.tail, ageInTicks / 20.0F, idle, walk + run);
        }
        this.neck.xRot += headPitch * Mth.DEG_TO_RAD;
        this.neck.yRot += netHeadYaw * Mth.DEG_TO_RAD;
        if (entity.isBaby()) {
            this.horns.visible = false;
            this.head.xScale *= 1.75F;
            this.head.yScale *= 1.75F;
            this.head.zScale *= 1.75F;
        }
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
