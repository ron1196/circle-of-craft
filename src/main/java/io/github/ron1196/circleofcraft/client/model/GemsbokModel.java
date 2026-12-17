package io.github.ron1196.circleofcraft.client.model;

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
    private final ModelPart body;
    private final ModelPart neck;
    private final ModelPart leftEar;
    private final ModelPart rightEar;
    private final ModelPart tail;
    private final ModelPart tailTip;
    private final ModelPart frontLeftLeg;
    private final ModelPart frontRightLeg;
    private final ModelPart backLeftLeg;
    private final ModelPart backRightLeg;

    public GemsbokModel(ModelPart baked) {
        this.root = baked.getChild("Root");
        this.body = this.root.getChild("body");
        this.neck = this.body.getChild("neck");
        ModelPart headBone = this.neck.getChild("bone");
        this.leftEar = headBone.getChild("leftEar");
        this.rightEar = headBone.getChild("rightEar");
        this.tail = this.body.getChild("tail");
        this.tailTip = this.tail.getChild("Tail2");
        ModelPart frontLegs = this.root.getChild("frontLegs");
        this.frontLeftLeg = frontLegs.getChild("leftArm");
        this.frontRightLeg = frontLegs.getChild("rightArm");
        ModelPart backLegs = this.root.getChild("backLegs");
        this.backLeftLeg = backLegs.getChild("leftLeg");
        this.backRightLeg = backLegs.getChild("rightLeg");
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
        p_bone.addOrReplaceChild(
                "leftEar",
                CubeListBuilder.create().texOffs(54, 18).addBox(-1F, -2F, -1F, 4F, 3F, 1F),
                PartPose.offset(4F, -7F, 0F));
        p_bone.addOrReplaceChild(
                "rightEar",
                CubeListBuilder.create().texOffs(54, 22).addBox(-3F, -2F, -1F, 4F, 3F, 1F),
                PartPose.offset(-4F, -7F, 0F));
        PartDefinition p_Tail1 = p_Body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create().texOffs(1, 53).addBox(-1F, -1.5F, 0F, 2F, 2F, 7F),
                PartPose.offset(0F, -5.25F, 10.5F));
        p_Tail1.addOrReplaceChild(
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
        float idle = 1.0F;
        float walk = 0.0F;
        float run = 0.0F;
        if (entity instanceof GemsbokEntity gemsbok) {
            var animation = gemsbok.animations();
            idle = animation.idleWeight;
            walk = animation.walkWeight;
            run = animation.runWeight;
            float sum = idle + walk + run;
            if (sum > 1.0E-4F) {
                idle /= sum;
                walk /= sum;
                run /= sum;
            }
        } else {
            walk = Mth.clamp(limbSwingAmount * 2.0F, 0.0F, 1.0F);
            idle = 1.0F - walk;
        }

        float timeSec = ageInTicks / 20.0F;

        if (idle > 0.001F) {
            float breath = Mth.sin(timeSec * 2.1F);
            this.body.y += breath * 0.22F * idle;
            this.body.xRot += breath * 0.018F * idle;
            this.neck.xRot += (-0.03F + Mth.sin(timeSec * 1.4F + 0.6F) * 0.045F) * idle;
            this.neck.yRot += Mth.sin(timeSec * 0.85F) * 0.04F * idle;
            float earCycle = timeSec % 3.2F;
            if (earCycle < 0.35F) {
                float flick = Mth.sin((earCycle / 0.35F) * Mth.PI);
                this.leftEar.zRot += -0.28F * flick * idle;
                this.rightEar.zRot += 0.16F * flick * idle;
            }
        }

        if (walk > 0.001F) {
            float phase = ageInTicks * 0.34F;
            float fl = Mth.sin(phase);
            float fr = Mth.sin(phase + Mth.PI);
            float br = Mth.sin(phase + 0.45F);
            float bl = Mth.sin(phase + Mth.PI + 0.45F);
            float stride = 0.56F * walk;

            this.frontLeftLeg.xRot += fl * stride;
            this.frontRightLeg.xRot += fr * stride;
            this.backRightLeg.xRot += br * stride;
            this.backLeftLeg.xRot += bl * stride;

            this.frontLeftLeg.y -= Math.max(0.0F, Mth.cos(phase)) * 0.75F * walk;
            this.frontRightLeg.y -= Math.max(0.0F, Mth.cos(phase + Mth.PI)) * 0.75F * walk;
            this.backRightLeg.y -= Math.max(0.0F, Mth.cos(phase + 0.45F)) * 0.75F * walk;
            this.backLeftLeg.y -= Math.max(0.0F, Mth.cos(phase + Mth.PI + 0.45F)) * 0.75F * walk;

            float doubleBob = Mth.sin(phase * 2.0F);
            this.body.y += doubleBob * 0.38F * walk;
            this.body.zRot += Mth.sin(phase) * 0.032F * walk;
            this.neck.xRot += (0.05F - doubleBob * 0.075F) * walk;
            this.leftEar.zRot += doubleBob * 0.06F * walk;
            this.rightEar.zRot -= doubleBob * 0.06F * walk;
        }

        if (run > 0.001F) {
            float gallop = ageInTicks * 0.62F;
            float frontA = Mth.sin(gallop);
            float frontB = Mth.sin(gallop + 0.5F);
            float hindA = Mth.sin(gallop + Mth.PI);
            float hindB = Mth.sin(gallop + Mth.PI + 0.5F);
            float amp = 0.88F * run;

            this.frontLeftLeg.xRot += frontA * amp;
            this.frontRightLeg.xRot += frontB * amp;
            this.backLeftLeg.xRot += hindA * amp;
            this.backRightLeg.xRot += hindB * amp;

            this.frontLeftLeg.y -= Math.max(0.0F, Mth.cos(gallop)) * 1.4F * run;
            this.frontRightLeg.y -= Math.max(0.0F, Mth.cos(gallop + 0.5F)) * 1.4F * run;
            this.backLeftLeg.y -= Math.max(0.0F, Mth.cos(gallop + Mth.PI)) * 1.4F * run;
            this.backRightLeg.y -= Math.max(0.0F, Mth.cos(gallop + Mth.PI + 0.5F)) * 1.4F * run;

            this.body.xRot += Mth.cos(gallop) * 0.16F * run;
            this.body.y += (-0.5F + Mth.sin(gallop - 0.5F) * 1.15F) * run;
            this.neck.xRot += (0.18F - Mth.cos(gallop) * 0.14F) * run;
            this.leftEar.xRot -= 0.25F * run;
            this.rightEar.xRot -= 0.25F * run;
        }

        HerdTails.gemsbok(this.tail, this.tailTip, timeSec, idle, walk + run);
        this.neck.xRot += headPitch * Mth.DEG_TO_RAD;
        this.neck.yRot += netHeadYaw * Mth.DEG_TO_RAD;
    }

    @Override
    public @NotNull ModelPart root() {
        return this.root;
    }
}
