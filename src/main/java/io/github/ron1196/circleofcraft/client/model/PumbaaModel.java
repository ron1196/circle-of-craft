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
        joints = new ModelPart[] {
            root,
            root.getChild("body"),
            root.getChild("body").getChild("head"),
            root.getChild("body").getChild("head").getChild("pinna_l"),
            root.getChild("body").getChild("head").getChild("lid_l"),
            root.getChild("body").getChild("head").getChild("pinna_r"),
            root.getChild("body").getChild("head").getChild("lid_r"),
            root.getChild("body").getChild("head").getChild("mandible"),
            root.getChild("body").getChild("head").getChild("lining"),
            root.getChild("body").getChild("head").getChild("mane"),
            root.getChild("body").getChild("tail"),
            root.getChild("body").getChild("tail").getChild("brush"),
            root.getChild("body").getChild("forel"),
            root.getChild("body").getChild("forel").getChild("forelKnee"),
            root.getChild("body").getChild("forel").getChild("forelKnee").getChild("forelFoot"),
            root.getChild("body").getChild("hindl"),
            root.getChild("body").getChild("hindl").getChild("hindlKnee"),
            root.getChild("body").getChild("hindl").getChild("hindlKnee").getChild("hindlFoot"),
            root.getChild("body").getChild("forer"),
            root.getChild("body").getChild("forer").getChild("forerKnee"),
            root.getChild("body").getChild("forer").getChild("forerKnee").getChild("forerFoot"),
            root.getChild("body").getChild("hindr"),
            root.getChild("body").getChild("hindr").getChild("hindrKnee"),
            root.getChild("body").getChild("hindr").getChild("hindrKnee").getChild("hindrFoot")
        };
    }

    private static PartDefinition joint(PartDefinition parent, String name, float x, float y, float z) {
        return parent.addOrReplaceChild(name, CubeListBuilder.create(), PartPose.offset(x, y, z));
    }

    // Geometry is stored in joint-local block units, in depth-first joint order.
    private static final int[] DEPTH = {0, 1, 2, 3, 3, 3, 3, 3, 3, 3, 2, 3, 2, 3, 4, 2, 3, 4, 2, 3, 4, 2, 3, 4};
    private static final float[][] SURFACES = readSurfaces();
    private final ModelPart[] joints;
    private final org.joml.Vector3f point = new org.joml.Vector3f();
    private final org.joml.Vector3f normal = new org.joml.Vector3f();

    private static float[][] readSurfaces() {
        var source = PumbaaModel.class.getResourceAsStream("/assets/circleofcraft/models/entity/pumbaa.mesh.gz");
        if (source == null) throw new IllegalStateException("Pumbaa mesh missing");
        try (source;
                var in = new java.io.DataInputStream(new java.util.zip.GZIPInputStream(source))) {
            if (in.readInt() != 0x50554D33 || in.readInt() != DEPTH.length) {
                throw new java.io.IOException("Invalid Pumbaa mesh header");
            }
            var vertices = new float[DEPTH.length][];
            for (int i = 0; i < vertices.length; i++) {
                int count = in.readInt();
                if (count < 0 || count > 32768 || count % 4 != 0) throw new java.io.IOException("Invalid quad count");
                vertices[i] = new float[count * 8];
                for (int j = 0; j < vertices[i].length; j++) vertices[i][j] = in.readFloat();
            }
            if (in.read() != -1) throw new java.io.IOException("Trailing mesh data");
            return vertices;
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = joint(mesh.getRoot(), "root", 0F, 24F, 0F);
        PartDefinition body = joint(root, "body", 0F, -11F, 1F);
        PartDefinition head = joint(body, "head", 0F, -3F, -6.3F);
        PartDefinition tail = joint(body, "tail", 0F, -2F, 9.4F);
        PartDefinition forel = joint(body, "forel", 4.1F, 2.4F, -5.47F);
        PartDefinition hindl = joint(body, "hindl", 4.33F, 2.4F, 7.13F);
        PartDefinition pinna_l = joint(head, "pinna_l", 4.9F, -5.55F, -1.3F);
        PartDefinition lid_l = joint(head, "lid_l", 3F, -4.45F, -5.56F);
        PartDefinition forer = joint(body, "forer", -4.1F, 2.4F, -5.47F);
        PartDefinition hindr = joint(body, "hindr", -4.33F, 2.4F, 7.13F);
        PartDefinition pinna_r = joint(head, "pinna_r", -4.9F, -5.55F, -1.3F);
        PartDefinition lid_r = joint(head, "lid_r", -3F, -4.45F, -5.56F);
        PartDefinition mandible = joint(head, "mandible", 0F, 1.6F, -3.68F);
        PartDefinition lining = joint(head, "lining", 0F, 1.3F, -4.05F);
        PartDefinition mane = joint(head, "mane", 0F, -6.4F, -1.95F);
        PartDefinition brush = joint(tail, "brush", 0.46F, -7.65F, 3.76F);
        PartDefinition forelKnee = joint(forel, "forelKnee", 0F, 2.95F, 0F);
        PartDefinition forelFoot = joint(forelKnee, "forelFoot", 0F, 4.65F, -0.36F);
        PartDefinition hindrKnee = joint(hindr, "hindrKnee", 0F, 2.95F, 0F);
        PartDefinition hindrFoot = joint(hindrKnee, "hindrFoot", 0F, 4.65F, -0.36F);
        PartDefinition forerKnee = joint(forer, "forerKnee", 0F, 2.95F, 0F);
        PartDefinition forerFoot = joint(forerKnee, "forerFoot", 0F, 4.65F, -0.36F);
        PartDefinition hindlKnee = joint(hindl, "hindlKnee", 0F, 2.95F, 0F);
        PartDefinition hindlFoot = joint(hindlKnee, "hindlFoot", 0F, 4.65F, -0.36F);
        return LayerDefinition.create(mesh, 128, 96);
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
        int depth = 0;
        int hidden = Integer.MAX_VALUE;
        for (int j = 0; j < joints.length; j++) {
            while (depth > DEPTH[j]) {
                poseStack.popPose();
                depth--;
            }
            if (DEPTH[j] <= hidden) hidden = Integer.MAX_VALUE;
            var part = joints[j];
            poseStack.pushPose();
            depth++;
            if (!part.visible) hidden = Math.min(hidden, DEPTH[j]);
            if (hidden != Integer.MAX_VALUE) continue;
            // Reach forward for the last part of the downward head pitch.
            // Compensate for torso pitch so this adds no ground penetration.
            if (j == 2) {
                float reach = Math.max(0F, Math.min(3F, (part.xRot - 0.4537856F) * 9.6F));
                poseStack.translate(
                        0F,
                        -reach * (float) Math.sin(joints[1].xRot) / 16F,
                        -reach * (float) Math.cos(joints[1].xRot) / 16F);
            }
            part.translateAndRotate(poseStack);
            if (part.skipDraw) continue;
            // Keep the deep two-piece belly above the ground when folded
            // asleep. Recess a compressed shin into its upper mount. These
            // mesh-only offsets never alter the children's pivots or poses.
            float inset = j == 1 ? Math.max(0F, part.y + 7.24F) : 0F;
            if (j == 13 || j == 16 || j == 19 || j == 22) inset = Math.max(0F, 4.65F - joints[j + 1].y) * 0.77F;
            if (inset > 0F) {
                poseStack.pushPose();
                poseStack.translate(0F, -inset / 16F, 0F);
            }
            var pose = poseStack.last();
            float[] data = SURFACES[j];
            for (int k = 0; k < data.length; k += 8) {
                pose.pose().transformPosition(data[k], data[k + 1], data[k + 2], point);
                normal.set(data[k + 5], data[k + 6], data[k + 7])
                        .mul(pose.normal())
                        .normalize();
                buffer.vertex(
                        point.x,
                        point.y,
                        point.z,
                        red,
                        green,
                        blue,
                        alpha,
                        data[k + 3],
                        data[k + 4],
                        packedOverlay,
                        packedLight,
                        normal.x,
                        normal.y,
                        normal.z);
            }
            if (inset > 0F) poseStack.popPose();
        }
        while (depth-- > 0) poseStack.popPose();
    }
}
