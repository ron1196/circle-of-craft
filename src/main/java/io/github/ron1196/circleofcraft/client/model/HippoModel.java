package io.github.ron1196.circleofcraft.client.model;

<<<<<<< HEAD
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
=======
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import io.github.ron1196.circleofcraft.entity.animal.HippoEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class HippoModel extends HierarchicalModel<HippoEntity> {

    private final ModelPart root;
    private final ModelPart neck;

    public HippoModel(ModelPart root) {
        this.root = root.getChild("root");
        this.neck = this.root.getChild("body").getChild("bone").getChild("neck");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();
        PartDefinition root =
                parts.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(8, 66)
                        .addBox(-11.0F, -9.5F, -16.0F, 22.0F, 19.0F, 34.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -18.5F, 7.0F));
        body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create()
                        .texOffs(111, 63)
                        .addBox(-2.0F, 0.0F, -1.0F, 4.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -6.5F, 18.0F, 0.1745F, 0.0F, 0.0F));
        PartDefinition bone =
                body.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 0.5F, -17.0F));
        PartDefinition neck = bone.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.ZERO);
        neck.addOrReplaceChild(
                "topJaw",
                CubeListBuilder.create()
                        .texOffs(76, 23)
                        .addBox(-6.5F, -6.0F, -19.0F, 13.0F, 6.0F, 10.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 0)
                        .addBox(-6.5F, -7.0F, -9.0F, 13.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                        .texOffs(35, 0)
                        .addBox(2.5F, -8.0F, -9.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(35, 31)
                        .addBox(-6.5F, -8.0F, -9.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 0)
                        .addBox(-7.5F, -9.0F, -4.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 4)
                        .addBox(5.5F, -9.0F, -4.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(68, 49)
                        .addBox(3.5F, 0.0F, -15.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(68, 49)
                        .mirror()
                        .addBox(-5.5F, 0.0F, -15.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                        .mirror(false)
                        .texOffs(39, 11)
                        .addBox(-6.5F, 0.0F, -5.0F, 13.0F, 5.0F, 5.0F, new CubeDeformation(0.02F)),
                PartPose.offset(0.0F, 0.0F, 1.0F));
        PartDefinition botJaw = neck.addOrReplaceChild(
                "botJaw",
                CubeListBuilder.create()
                        .texOffs(76, 44)
                        .addBox(-6.5F, 0.0F, -14.0F, 13.0F, 5.0F, 10.0F, new CubeDeformation(0.0F))
                        .texOffs(77, 46)
                        .addBox(2.5F, -5.0F, -13.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(77, 46)
                        .mirror()
                        .addBox(-4.5F, -5.0F, -13.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                        .mirror(false)
                        .texOffs(39, 21)
                        .addBox(-6.5F, 0.0F, -4.0F, 13.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, -4.0F));
        botJaw.addOrReplaceChild(
                "skinFlap",
                CubeListBuilder.create()
                        .texOffs(82, 7)
                        .addBox(-6.5F, -4.5F, -2.0F, 13.0F, 7.0F, 4.0F, new CubeDeformation(-0.01F)),
                PartPose.offsetAndRotation(0.0F, -1.5F, -1.0F, -0.3927F, 0.0F, 0.0F));
        root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create()
                        .texOffs(3, 68)
                        .addBox(-3.0F, -1.0F, -3.5F, 6.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)),
                PartPose.offset(7.0F, -9.0F, -3.5F));
        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(3, 68)
                        .mirror()
                        .addBox(-3.0F, -1.0F, -3.5F, 6.0F, 10.0F, 7.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(-7.0F, -9.0F, -3.5F));
        root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create()
                        .texOffs(3, 68)
                        .addBox(-3.0F, -1.0F, -3.5F, 6.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)),
                PartPose.offset(7.0F, -9.0F, 20.5F));
        root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create()
                        .texOffs(3, 68)
                        .mirror()
                        .addBox(-3.0F, -1.0F, -3.5F, 6.0F, 10.0F, 7.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(-7.0F, -9.0F, 19.5F));
        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(
            @NotNull HippoEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
<<<<<<< HEAD
        this.animate(entity.idle, HippoAnimation.HIPPO_IDLE, ageInTicks);
        this.animate(entity.swimIdle, HippoAnimation.HIPPO_SWIM_IDLE, ageInTicks);
        this.animate(entity.bite, HippoAnimation.HIPPO_BITE, ageInTicks);
=======
        this.animate(entity.landIdle, HippoAnimation.HIPPO_IDLE, ageInTicks);
        this.animate(entity.swimIdle, HippoAnimation.HIPPO_SWIM_IDLE, ageInTicks);
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        if (entity.isInWater()) {
            this.animateWalk(HippoAnimation.HIPPO_SWIM, limbSwing, limbSwingAmount, 1.1F, 1.1F);
        } else if (entity.isAggressive() || limbSwingAmount > 0.7F) {
            this.animateWalk(HippoAnimation.HIPPO_RUN, limbSwing, limbSwingAmount, 1.8F, 1.8F);
        } else {
            this.animateWalk(HippoAnimation.HIPPO_WALK, limbSwing, limbSwingAmount, 2.5F, 2.5F);
        }
<<<<<<< HEAD
=======
        this.animate(entity.bite, HippoAnimation.HIPPO_BITE, ageInTicks);
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
        this.neck.yRot += netHeadYaw * Mth.DEG_TO_RAD;
        this.neck.xRot += headPitch * Mth.DEG_TO_RAD;
    }

    @Override
<<<<<<< HEAD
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

    @Override
=======
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
    public @NotNull ModelPart root() {
        return this.root;
    }
}
