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
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.NotNull;

public class PumbaaModel extends EntityModel<Mob> {
    private final ModelPart root;
    final PumbaaMotion motion;

    private final ModelPart body, head;
    private final ModelPart[] trunk, shanks, feet;

    public PumbaaModel(ModelPart bakedRoot) {
        root = bakedRoot.getChild("root");
        motion = new PumbaaMotion(root);
        body = root.getChild("body");
        head = body.getChild("head");
        trunk = new ModelPart[] {
            body.getChild("barrel"),
            body.getChild("brisket"),
            body.getChild("croup"),
            body.getChild("belly"),
            body.getChild("neck"),
            body.getChild("crest2"),
            body.getChild("crest3")
        };
        shanks = new ModelPart[4];
        feet = new ModelPart[4];
        int i = 0;
        for (String leg : new String[] {"forel", "forer", "hindl", "hindr"}) {
            ModelPart knee = body.getChild(leg).getChild(leg + "Knee");
            shanks[i] = knee.getChild(leg + "Leg");
            feet[i++] = knee.getChild(leg + "Foot");
        }
    }

    private static PartDefinition joint(PartDefinition parent, String name, float x, float y, float z) {
        return parent.addOrReplaceChild(name, CubeListBuilder.create(), PartPose.offset(x, y, z));
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = joint(mesh.getRoot(), "root", 0F, 24F, 0F);
        PartDefinition body = joint(root, "body", 0F, -11F, 1F);
        body.addOrReplaceChild(
                "barrel",
                CubeListBuilder.create()
                        .texOffs(72, 0)
                        .addBox(-7.5F, -5.5F, -6F, 15, 11, 12, new CubeDeformation(0.04F, -0.14F, 0.195F)),
                PartPose.offsetAndRotation(0F, 0.06F, 0.13F, -0.066322512F, 0F, 0F));
        body.addOrReplaceChild(
                "brisket",
                CubeListBuilder.create()
                        .texOffs(72, 23)
                        .addBox(-7F, -5.5F, -3F, 14, 11, 6, new CubeDeformation(0.225F, -0.01F, 0.09F)),
                PartPose.offsetAndRotation(0F, -0.95F, -4.95F, -0.27925268F, 0F, 0F));
        body.addOrReplaceChild(
                "neck",
                CubeListBuilder.create()
                        .texOffs(0, 43)
                        .addBox(-5.5F, -4.5F, -3F, 11, 9, 6, new CubeDeformation(0.045F, 0.13F, 0.02F)),
                PartPose.offsetAndRotation(0F, -4.35F, -6.19F, -0.558505361F, 0F, 0F));
        body.addOrReplaceChild(
                "croup",
                CubeListBuilder.create()
                        .texOffs(0, 27)
                        .addBox(-6.5F, -4.5F, -3.5F, 13, 9, 7, new CubeDeformation(0.07F, -0.215F, 0.1F)),
                PartPose.offsetAndRotation(0F, 0.3F, 7.06F, -0.191986218F, 0F, 0F));
        body.addOrReplaceChild(
                "belly",
                CubeListBuilder.create()
                        .texOffs(34, 55)
                        .addBox(-6.5F, -2.5F, -5F, 13, 5, 10, new CubeDeformation(-0.04F, -0.165F, 0.17F)),
                PartPose.offsetAndRotation(0F, 4.55F, 0.79F, 0.02268928F, 0F, 0F));
        body.addOrReplaceChild(
                "crest2",
                CubeListBuilder.create()
                        .texOffs(46, 81)
                        .addBox(-4.5F, -1.5F, -4F, 9, 3, 8, new CubeDeformation(-1.34F, -0.56F, -0.99F)),
                PartPose.offsetAndRotation(0F, -8.37F, -3.74F, -0.715584993F, 0F, 0F));
        body.addOrReplaceChild(
                "crest3",
                CubeListBuilder.create()
                        .texOffs(80, 83)
                        .addBox(-2.5F, -1F, -4F, 5, 2, 8, new CubeDeformation(-0.47F, -0.44F, -1.185F)),
                PartPose.offsetAndRotation(0F, -5.89F, 0.42F, -0.226892803F, 0F, 0F));
        PartDefinition head = joint(body, "head", 0F, -3F, -6.3F);
        head.addOrReplaceChild(
                "skull",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-14F, -9.5F, -4F, 28, 19, 8, new CubeDeformation(-8.19F, -5.42F, -1.11F)),
                PartPose.offsetAndRotation(0F, -3.45F, -2.82F, 0F, 0F, 0F));
        head.addOrReplaceChild(
                "jowls",
                CubeListBuilder.create()
                        .texOffs(80, 55)
                        .addBox(-5.5F, -4F, -3F, 11, 8, 6, new CubeDeformation(0.14F, -0.07F, 0.055F)),
                PartPose.offsetAndRotation(0F, 1.73F, -3.91F, 0.122173048F, 0F, 0F));
        head.addOrReplaceChild(
                "cheek_l",
                CubeListBuilder.create()
                        .texOffs(40, 27)
                        .addBox(-3.5F, -4F, -3.5F, 7, 8, 7, new CubeDeformation(-1.51F, -1.475F, -0.835F)),
                PartPose.offsetAndRotation(4.59F, -0.06F, -5.98F, -0.13962634F, -0.191986218F, 0.06981317F));
        head.addOrReplaceChild(
                "wart_l",
                CubeListBuilder.create()
                        .texOffs(82, 93)
                        .addBox(-2.5F, -1.5F, -2F, 5, 3, 4, new CubeDeformation(-0.94F, -0.665F, -0.84F)),
                PartPose.offsetAndRotation(6.26F, -2.64F, -5.68F, 0F, -0.226892803F, -0.296705973F));
        head.addOrReplaceChild(
                "brow_l",
                CubeListBuilder.create()
                        .texOffs(28, 113)
                        .addBox(-3F, -1F, -0.5F, 6, 2, 1, new CubeDeformation(-1.525F, -0.675F, -0.205F)),
                PartPose.offsetAndRotation(3F, -7.06F, -5.8F, 0F, 0F, 0.052359878F));
        head.addOrReplaceChild(
                "cheek_r",
                CubeListBuilder.create()
                        .texOffs(68, 40)
                        .addBox(-3.5F, -4F, -3.5F, 7, 8, 7, new CubeDeformation(-1.51F, -1.475F, -0.835F)),
                PartPose.offsetAndRotation(-4.59F, -0.06F, -5.98F, -0.13962634F, 0.191986218F, -0.06981317F));
        head.addOrReplaceChild(
                "wart_r",
                CubeListBuilder.create()
                        .texOffs(100, 99)
                        .addBox(-2.5F, -1.5F, -2F, 5, 3, 4, new CubeDeformation(-0.94F, -0.665F, -0.84F)),
                PartPose.offsetAndRotation(-6.26F, -2.64F, -5.68F, 0F, 0.226892803F, 0.296705973F));
        head.addOrReplaceChild(
                "brow_r",
                CubeListBuilder.create()
                        .texOffs(42, 113)
                        .addBox(-3F, -1F, -0.5F, 6, 2, 1, new CubeDeformation(-1.525F, -0.675F, -0.205F)),
                PartPose.offsetAndRotation(-3F, -6.93F, -5.8F, 0F, 0F, -0.052359878F));
        head.addOrReplaceChild(
                "bridge",
                CubeListBuilder.create()
                        .texOffs(80, 69)
                        .addBox(-5F, -3F, -4F, 10, 6, 8, new CubeDeformation(-2.095F, -1.19F, -1.195F)),
                PartPose.offsetAndRotation(0F, -1.14F, -7.83F, 0.261799388F, 0F, 0F));
        head.addOrReplaceChild(
                "nose",
                CubeListBuilder.create()
                        .texOffs(0, 70)
                        .addBox(-9F, -4.5F, -2.5F, 18, 9, 5, new CubeDeformation(-5.2F, -2.59F, -1.43F)),
                PartPose.offsetAndRotation(0F, -0.41F, -11.12F, 0F, 0F, 0F));
        head.addOrReplaceChild(
                "tusk0_l",
                CubeListBuilder.create()
                        .texOffs(18, 100)
                        .addBox(-2.5F, -2F, -1.5F, 5, 4, 3, new CubeDeformation(-1.30916285F, -1.14F, -0.7002F)),
                PartPose.offsetAndRotation(5.555F, 0.485F, -8.855F, 0F, 0.384058437F, 0.222760098F));
        head.addOrReplaceChild(
                "tusk1_l",
                CubeListBuilder.create()
                        .texOffs(0, 107)
                        .addBox(-2F, -1.5F, -1.5F, 4, 3, 3, new CubeDeformation(-0.822478916F, -0.84F, -0.8862F)),
                PartPose.offsetAndRotation(7.1F, -0.095F, -9.455F, 0F, 0.218599907F, -0.886803528F));
        head.addOrReplaceChild(
                "tusk2_l",
                CubeListBuilder.create()
                        .texOffs(0, 113)
                        .addBox(-2.5F, -1F, -1F, 5, 2, 2, new CubeDeformation(-1.277288395F, -0.58F, -0.6094F)),
                PartPose.offsetAndRotation(7.325F, -1.9F, -9.8F, 0F, 0.108544464F, -1.957204828F));
        head.addOrReplaceChild(
                "tusk0_r",
                CubeListBuilder.create()
                        .texOffs(34, 100)
                        .addBox(-2.5F, -2F, -1.5F, 5, 4, 3, new CubeDeformation(-1.30916285F, -1.14F, -0.7002F)),
                PartPose.offsetAndRotation(-5.555F, 0.485F, -8.855F, 0F, -0.384058437F, -0.222760098F));
        head.addOrReplaceChild(
                "tusk1_r",
                CubeListBuilder.create()
                        .texOffs(30, 107)
                        .addBox(-2F, -1.5F, -1.5F, 4, 3, 3, new CubeDeformation(-0.822478916F, -0.84F, -0.8862F)),
                PartPose.offsetAndRotation(-7.1F, -0.095F, -9.455F, 0F, -0.218599907F, 0.886803528F));
        head.addOrReplaceChild(
                "tusk2_r",
                CubeListBuilder.create()
                        .texOffs(14, 113)
                        .addBox(-2.5F, -1F, -1F, 5, 2, 2, new CubeDeformation(-1.277288395F, -0.58F, -0.6094F)),
                PartPose.offsetAndRotation(-7.325F, -1.9F, -9.8F, 0F, -0.108544464F, 1.957204828F));
        PartDefinition tail = joint(body, "tail", 0F, -2F, 9.4F);
        tail.addOrReplaceChild(
                "switch",
                CubeListBuilder.create()
                        .texOffs(46, 70)
                        .addBox(-0.5F, -5F, -0.5F, 1, 10, 1, new CubeDeformation(0.015F, -0.19F, 0.07F)),
                PartPose.offsetAndRotation(0.16F, -3.08F, 1.77F, -0.41887902F, 0F, 0.052359878F));
        PartDefinition forel = joint(body, "forel", 4.1F, 2.4F, -5.47F);
        PartDefinition hindl = joint(body, "hindl", 4.33F, 2.4F, 7.13F);
        PartDefinition pinna_l = joint(head, "pinna_l", 4.9F, -5.55F, -1.3F);
        pinna_l.addOrReplaceChild(
                "ear_l",
                CubeListBuilder.create()
                        .texOffs(0, 101)
                        .addBox(-3F, -2F, -1F, 6, 4, 2, new CubeDeformation(-1.625F, -1.09F, -0.435F)),
                PartPose.offsetAndRotation(1.16F, -0.24F, -0.18F, 0.104719755F, -0.366519143F, -0.296705973F));
        pinna_l.addOrReplaceChild(
                "fold_l",
                CubeListBuilder.create()
                        .texOffs(92, 112)
                        .addBox(-2F, -1.5F, -1F, 4, 3, 2, new CubeDeformation(-1.065F, -0.95F, -0.565F)),
                PartPose.offsetAndRotation(2.67F, -0.99F, 0.69F, 0.104719755F, -0.488692191F, -0.558505361F));
        PartDefinition lid_l = joint(head, "lid_l", 3F, -4.45F, -5.56F);
        lid_l.addOrReplaceChild(
                "blink_l",
                CubeListBuilder.create()
                        .texOffs(106, 83)
                        .addBox(-3.5F, -3.5F, -0.5F, 7, 7, 1, new CubeDeformation(-1.955F, -1.98F, -0.426F)),
                PartPose.offsetAndRotation(0F, -0.35F, 0.065F, 0F, 0F, 0F));
        PartDefinition forer = joint(body, "forer", -4.1F, 2.4F, -5.47F);
        PartDefinition hindr = joint(body, "hindr", -4.33F, 2.4F, 7.13F);
        PartDefinition pinna_r = joint(head, "pinna_r", -4.9F, -5.55F, -1.3F);
        pinna_r.addOrReplaceChild(
                "ear_r",
                CubeListBuilder.create()
                        .texOffs(14, 107)
                        .addBox(-3F, -2F, -1F, 6, 4, 2, new CubeDeformation(-1.625F, -1.09F, -0.435F)),
                PartPose.offsetAndRotation(-1.16F, -0.24F, -0.18F, 0.104719755F, 0.366519143F, 0.296705973F));
        pinna_r.addOrReplaceChild(
                "fold_r",
                CubeListBuilder.create()
                        .texOffs(104, 112)
                        .addBox(-2F, -1.5F, -1F, 4, 3, 2, new CubeDeformation(-1.065F, -0.95F, -0.565F)),
                PartPose.offsetAndRotation(-2.67F, -0.99F, 0.69F, 0.104719755F, 0.488692191F, 0.558505361F));
        PartDefinition lid_r = joint(head, "lid_r", -3F, -4.45F, -5.56F);
        lid_r.addOrReplaceChild(
                "blink_r",
                CubeListBuilder.create()
                        .texOffs(48, 92)
                        .addBox(-3.5F, -3.5F, -0.5F, 7, 7, 1, new CubeDeformation(-1.955F, -1.98F, -0.426F)),
                PartPose.offsetAndRotation(0F, -0.35F, 0.065F, 0F, 0F, 0F));
        PartDefinition mandible = joint(head, "mandible", 0F, 1.6F, -3.68F);
        mandible.addOrReplaceChild(
                "mandibular",
                CubeListBuilder.create()
                        .texOffs(0, 84)
                        .addBox(-4.5F, -1.5F, -3F, 9, 3, 6, new CubeDeformation(-0.035F, 0.06F, 0.13F)),
                PartPose.offsetAndRotation(0F, 2.38F, -3.43F, -0.191986218F, 0F, 0F));
        mandible.addOrReplaceChild(
                "lip",
                CubeListBuilder.create()
                        .texOffs(44, 108)
                        .addBox(-5.5F, -1F, -1.5F, 11, 2, 3, new CubeDeformation(-1.975F, -0.52F, -0.43F)),
                PartPose.offsetAndRotation(0F, 1.35F, -6.45F, -0.087266463F, 0F, 0F));
        mandible.addOrReplaceChild(
                "tooth_l",
                CubeListBuilder.create()
                        .texOffs(120, 99)
                        .addBox(-1F, -1F, -1F, 2, 2, 2, new CubeDeformation(-0.48F, -0.53F, -0.605F)),
                PartPose.offsetAndRotation(0.571F, 0.64F, -6.96F, 0F, 0F, -0.034906585F));
        mandible.addOrReplaceChild(
                "smile_l",
                CubeListBuilder.create()
                        .texOffs(72, 108)
                        .addBox(-0.5F, -0.5F, -2F, 1, 1, 4, new CubeDeformation(-0.065F, -0.095F, 0.105F)),
                PartPose.offsetAndRotation(3.8F, 0.51F, -4.87F, 0.366519143F, 0.174532925F, 0F));
        mandible.addOrReplaceChild(
                "tooth_r",
                CubeListBuilder.create()
                        .texOffs(120, 103)
                        .addBox(-1F, -1F, -1F, 2, 2, 2, new CubeDeformation(-0.48F, -0.53F, -0.605F)),
                PartPose.offsetAndRotation(-0.571F, 0.54F, -6.96F, 0F, 0F, 0.034906585F));
        mandible.addOrReplaceChild(
                "smile_r",
                CubeListBuilder.create()
                        .texOffs(82, 108)
                        .addBox(-0.5F, -0.5F, -2F, 1, 1, 4, new CubeDeformation(-0.065F, -0.095F, 0.105F)),
                PartPose.offsetAndRotation(-3.8F, 0.51F, -4.87F, 0.366519143F, -0.174532925F, 0F));
        PartDefinition lining = joint(head, "lining", 0F, 1.3F, -4.05F);
        lining.addOrReplaceChild(
                "palate",
                CubeListBuilder.create()
                        .texOffs(96, 106)
                        .addBox(-4F, -1F, -2F, 8, 2, 4, new CubeDeformation(-0.125F, -0.15F, 0.05F)),
                PartPose.offsetAndRotation(0F, 0.68F, -4.06F, 0.104719755F, 0F, 0F));
        PartDefinition mane = joint(head, "mane", 0F, -6.4F, -1.95F);
        mane.addOrReplaceChild(
                "crest0",
                CubeListBuilder.create()
                        .texOffs(50, 101)
                        .addBox(-2.5F, -1F, -2.5F, 5, 2, 5, new CubeDeformation(-0.62F, -0.155F, -0.775F)),
                PartPose.offsetAndRotation(0F, -1.61F, -0.63F, 0.331612558F, 0F, 0F));
        mane.addOrReplaceChild(
                "crest1",
                CubeListBuilder.create()
                        .texOffs(70, 101)
                        .addBox(-4F, -1F, -2.5F, 8, 2, 5, new CubeDeformation(-1.19F, -0.1F, -0.765F)),
                PartPose.offsetAndRotation(0F, -1.57F, 1.85F, -0.331612558F, 0F, 0F));
        PartDefinition brush = joint(tail, "brush", 0.46F, -7.65F, 3.76F);
        brush.addOrReplaceChild(
                "brush_base",
                CubeListBuilder.create()
                        .texOffs(116, 112)
                        .addBox(-1.5F, -1F, -1F, 3, 2, 2, new CubeDeformation(-0.515F, -0.165F, -0.26F)),
                PartPose.offsetAndRotation(-0.02F, -0.1F, 0.01F, -0.104719755F, 0F, 0F));
        brush.addOrReplaceChild(
                "brush_tip",
                CubeListBuilder.create()
                        .texOffs(56, 113)
                        .addBox(-1F, -1F, -0.5F, 2, 2, 1, new CubeDeformation(-0.38F, -0.29F, 0.055F)),
                PartPose.offsetAndRotation(0.16F, -1.49F, 0.19F, -0.06981317F, 0F, 0.104719755F));
        PartDefinition forelKnee = joint(forel, "forelKnee", 0F, 2.95F, 0F);
        forelKnee.addOrReplaceChild(
                "forelLeg",
                CubeListBuilder.create()
                        .texOffs(116, 23)
                        .addBox(-1.5F, -4.5F, -1.5F, 3, 9, 3, new CubeDeformation(-0.38F, -0.77F, -0.33F)),
                PartPose.offsetAndRotation(0F, 0.975F, -0.19F, 0.04712389F, 0F, 0F));
        PartDefinition forelFoot = joint(forelKnee, "forelFoot", 0F, 4.65F, -0.36F);
        forelFoot.addOrReplaceChild(
                "forelHoof",
                CubeListBuilder.create()
                        .texOffs(106, 91)
                        .addBox(-2F, -1.5F, -2.5F, 4, 3, 5, new CubeDeformation(-0.725F, -0.5F, -1.03F)),
                PartPose.offsetAndRotation(0F, -0F, 0F, 0F, 0F, 0F));
        PartDefinition hindrKnee = joint(hindr, "hindrKnee", 0F, 2.95F, 0F);
        hindrKnee.addOrReplaceChild(
                "hindrLeg",
                CubeListBuilder.create()
                        .texOffs(116, 59)
                        .addBox(-1.5F, -4.5F, -1.5F, 3, 9, 3, new CubeDeformation(-0.285F, -0.77F, -0.22F)),
                PartPose.offsetAndRotation(0F, 0.975F, -0.19F, 0.04712389F, 0F, 0F));
        PartDefinition hindrFoot = joint(hindrKnee, "hindrFoot", 0F, 4.65F, -0.36F);
        hindrFoot.addOrReplaceChild(
                "hindrHoof",
                CubeListBuilder.create()
                        .texOffs(64, 93)
                        .addBox(-2F, -1.5F, -2.5F, 4, 3, 5, new CubeDeformation(-0.725F, -0.5F, -1.03F)),
                PartPose.offsetAndRotation(0F, -0F, 0F, 0F, 0F, 0F));
        PartDefinition forerKnee = joint(forer, "forerKnee", 0F, 2.95F, 0F);
        forerKnee.addOrReplaceChild(
                "forerLeg",
                CubeListBuilder.create()
                        .texOffs(116, 47)
                        .addBox(-1.5F, -4.5F, -1.5F, 3, 9, 3, new CubeDeformation(-0.38F, -0.77F, -0.33F)),
                PartPose.offsetAndRotation(0F, 0.975F, -0.19F, 0.04712389F, 0F, 0F));
        PartDefinition forerFoot = joint(forerKnee, "forerFoot", 0F, 4.65F, -0.36F);
        forerFoot.addOrReplaceChild(
                "forerHoof",
                CubeListBuilder.create()
                        .texOffs(0, 93)
                        .addBox(-2F, -1.5F, -2.5F, 4, 3, 5, new CubeDeformation(-0.725F, -0.5F, -1.03F)),
                PartPose.offsetAndRotation(0F, -0F, 0F, 0F, 0F, 0F));
        PartDefinition hindlKnee = joint(hindl, "hindlKnee", 0F, 2.95F, 0F);
        hindlKnee.addOrReplaceChild(
                "hindlLeg",
                CubeListBuilder.create()
                        .texOffs(116, 35)
                        .addBox(-1.5F, -4.5F, -1.5F, 3, 9, 3, new CubeDeformation(-0.285F, -0.77F, -0.22F)),
                PartPose.offsetAndRotation(0F, 0.975F, -0.19F, 0.04712389F, 0F, 0F));
        PartDefinition hindlFoot = joint(hindlKnee, "hindlFoot", 0F, 4.65F, -0.36F);
        hindlFoot.addOrReplaceChild(
                "hindlHoof",
                CubeListBuilder.create()
                        .texOffs(30, 92)
                        .addBox(-2F, -1.5F, -2.5F, 4, 3, 5, new CubeDeformation(-0.725F, -0.5F, -1.03F)),
                PartPose.offsetAndRotation(0F, -0F, 0F, 0F, 0F, 0F));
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
        // Keep the chin clear of the forefeet during deep head pitches.
        float y = head.y, z = head.z;
        float reach = Math.max(0F, Math.min(3F, (head.xRot - 0.4537856F) * 9.6F));
        head.y -= reach * (float) Math.sin(body.xRot);
        head.z -= reach * (float) Math.cos(body.xRot);
        // Only move the solids when the body and knees compress during sleep.
        float lift = Math.max(0F, body.y + 7.24F);
        for (int i = 0; i < trunk.length; i++) {
            // The feet fold under the dropped belly. Raise the inset underside
            // farther than the rib cage, leaving neck and crest with the head.
            float factor = i == 3 ? 4.25F : (i < 3 ? 1.75F : 1F);
            trunk[i].y = trunk[i].getInitialPose().y - lift * factor;
        }
        // Tuck the shoulder back while the left ear folds against the neck.
        trunk[1].z = trunk[1].getInitialPose().z + lift * 3.8F;
        for (int i = 0; i < shanks.length; i++) {
            shanks[i].y = shanks[i].getInitialPose().y - Math.max(0F, 4.65F - feet[i].y) * 0.77F;
        }
        try {
            root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        } finally {
            head.y = y;
            head.z = z;
            for (ModelPart part : trunk) part.resetPose();
            for (ModelPart part : shanks) part.resetPose();
        }
    }
}
