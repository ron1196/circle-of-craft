package io.github.ron1196.circleofcraft.client.model;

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

public class WildebeestModel extends HierarchicalModel<WildebeestEntity> {

    private final ModelPart root;
    private final ModelPart neck;
    private final ModelPart head;
    private final ModelPart horns;
    private final ModelPart tail;
    private final ModelPart frontLeftLeg;
    private final ModelPart frontRightLeg;
    private final ModelPart backLeftLeg;
    private final ModelPart backRightLeg;

    public WildebeestModel(ModelPart baked) {
        this.root = baked.getChild("wildebeest");
        this.neck = this.root.getChild("body").getChild("neck");
        this.head = this.neck.getChild("head");
        this.horns = this.head.getChild("horns");
        this.tail = this.root.getChild("body").getChild("tail");
        ModelPart frontLegs = this.root.getChild("frontLegs");
        this.frontLeftLeg = frontLegs.getChild("leftArm");
        this.frontRightLeg = frontLegs.getChild("rightArm");
        ModelPart backLegs = this.root.getChild("backLegs");
        this.backLeftLeg = backLegs.getChild("leftLeg");
        this.backRightLeg = backLegs.getChild("rightLeg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition wildebeest =
                root.addOrReplaceChild("wildebeest", CubeListBuilder.create(), PartPose.offset(-0.25F, 8F, -12F));
        PartDefinition body = wildebeest.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-6F, -8F, -10.5F, 12F, 16F, 10F)
                        .texOffs(0, 26)
                        .addBox(-5F, -6F, -0.5F, 10F, 13F, 12F)
                        .texOffs(44, 17)
                        .addBox(0F, -11F, -10.5F, 0F, 5F, 14F),
                PartPose.offset(0.25F, -1F, 13.5F));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offset(0F, -3F, -9.5F));
        PartDefinition head = neck.addOrReplaceChild(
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
        head.addOrReplaceChild(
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
        head.addOrReplaceChild(
                "rightEar",
                CubeListBuilder.create().texOffs(56, 49).addBox(-3F, -1F, -0.5F, 3F, 2F, 1F),
                PartPose.offset(-3F, -2F, -6.5F));
        head.addOrReplaceChild(
                "leftEar",
                CubeListBuilder.create().texOffs(50, 56).addBox(1F, -1F, -0.5F, 3F, 2F, 1F),
                PartPose.offset(2F, -2F, -6.5F));
        body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create().texOffs(44, 36).addBox(-1.5F, 0F, 0F, 3F, 17F, 3F),
                PartPose.offset(0F, -5F, 11.5F));
        PartDefinition frontLegs = wildebeest.addOrReplaceChild("frontLegs", CubeListBuilder.create(), PartPose.ZERO);
        frontLegs.addOrReplaceChild(
                "leftArm",
                CubeListBuilder.create().texOffs(0, 51).addBox(-1.35F, -1F, -1.5F, 4F, 11F, 4F),
                PartPose.offset(2.5F, 6F, 5.5F));
        frontLegs.addOrReplaceChild(
                "rightArm",
                CubeListBuilder.create().texOffs(0, 51).addBox(-1.65F, -1F, -1.5F, 4F, 11F, 4F),
                PartPose.offset(-3F, 6F, 5.5F));
        PartDefinition backLegs = wildebeest.addOrReplaceChild("backLegs", CubeListBuilder.create(), PartPose.ZERO);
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
            @NotNull WildebeestEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.neck.xRot = headPitch * Mth.DEG_TO_RAD;
        this.neck.yRot = netHeadYaw * Mth.DEG_TO_RAD;

        float stride = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
        this.frontLeftLeg.xRot = stride;
        this.backRightLeg.xRot = stride;
        this.frontRightLeg.xRot = -stride;
        this.backLeftLeg.xRot = -stride;
        this.tail.zRot = Mth.sin(ageInTicks * 0.14F) * (0.15F + 0.2F * limbSwingAmount);

        boolean baby = entity.isBaby();
        this.horns.visible = !baby;
        float headScale = baby ? 1.75F : 1.0F;
        this.head.xScale = headScale;
        this.head.yScale = headScale;
        this.head.zScale = headScale;
    }

    @Override
    public @NotNull ModelPart root() {
        return this.root;
    }
}
