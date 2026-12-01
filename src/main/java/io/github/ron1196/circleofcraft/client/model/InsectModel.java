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
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.NotNull;

/**
 * Leafcutter ant mesh. The leaf is left off. Walk, antenna sway, and the bite are the ant's gait,
 * written against vanilla parts.
 */
public class InsectModel<T extends Mob> extends EntityModel<T> {

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart legFrontLeft;
    private final ModelPart legFrontRight;
    private final ModelPart legMidLeft;
    private final ModelPart legMidRight;
    private final ModelPart legBackLeft;
    private final ModelPart legBackRight;
    private final ModelPart abdomen;
    private final ModelPart head;
    private final ModelPart antennaLeft;
    private final ModelPart antennaRight;

    public InsectModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("body");
        this.legFrontLeft = this.body.getChild("legfront_left");
        this.legFrontRight = this.body.getChild("legfront_right");
        this.legMidLeft = this.body.getChild("legmid_left");
        this.legMidRight = this.body.getChild("legmid_right");
        this.legBackLeft = this.body.getChild("legback_left");
        this.legBackRight = this.body.getChild("legback_right");
        this.abdomen = this.body.getChild("abdomen");
        this.head = this.body.getChild("head");
        this.antennaLeft = this.head.getChild("antenna_left");
        this.antennaRight = this.head.getChild("antenna_right");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition parts = mesh.getRoot();

        PartDefinition root =
                parts.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(14, 5).addBox(-1.0F, -0.4F, -2.125F, 2.0F, 2.0F, 5.0F),
                PartPose.offset(0.0F, -4.0F, 0.125F));
        body.addOrReplaceChild(
                "legfront_left",
                CubeListBuilder.create().texOffs(0, 19).addBox(0.0F, -1.0F, 0.0F, 4.0F, 4.0F, 0.0F),
                PartPose.offsetAndRotation(1.0F, 1.0F, -1.125F, 0.0F, 0.2618F, 0.0F));
        body.addOrReplaceChild(
                "legfront_right",
                CubeListBuilder.create().texOffs(0, 19).addBox(-4.0F, -1.0F, 0.0F, 4.0F, 4.0F, 0.0F, true),
                PartPose.offsetAndRotation(-1.0F, 1.0F, -1.125F, 0.0F, -0.2618F, 0.0F));
        body.addOrReplaceChild(
                "legmid_left",
                CubeListBuilder.create().texOffs(0, 19).addBox(0.0F, -1.0F, 0.0F, 4.0F, 4.0F, 0.0F),
                PartPose.offset(1.0F, 1.0F, 0.875F));
        body.addOrReplaceChild(
                "legmid_right",
                CubeListBuilder.create().texOffs(0, 19).addBox(-4.0F, -1.0F, 0.0F, 4.0F, 4.0F, 0.0F, true),
                PartPose.offset(-1.0F, 1.0F, 0.875F));
        body.addOrReplaceChild(
                "legback_left",
                CubeListBuilder.create().texOffs(0, 19).addBox(0.0F, -1.0F, 0.0F, 4.0F, 4.0F, 0.0F),
                PartPose.offsetAndRotation(1.0F, 1.0F, 2.875F, 0.0F, -0.3491F, 0.0F));
        body.addOrReplaceChild(
                "legback_right",
                CubeListBuilder.create().texOffs(0, 19).addBox(-4.0F, -1.0F, 0.0F, 4.0F, 4.0F, 0.0F, true),
                PartPose.offsetAndRotation(-1.0F, 1.0F, 2.875F, 0.0F, 0.3491F, 0.0F));
        body.addOrReplaceChild(
                "abdomen",
                CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 4.0F, 5.0F),
                PartPose.offset(0.0F, 0.0F, 2.875F));
        PartDefinition head = body.addOrReplaceChild(
                "head",
                CubeListBuilder.create().texOffs(0, 10).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 3.0F, 5.0F),
                PartPose.offset(0.0F, -0.5F, -2.125F));
        head.addOrReplaceChild(
                "antenna_left",
                CubeListBuilder.create().texOffs(12, 13).addBox(0.0F, 0.0F, -6.0F, 5.0F, 0.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, -4.0F, -0.3927F, -0.2618F, 0.1745F));
        head.addOrReplaceChild(
                "antenna_right",
                CubeListBuilder.create().texOffs(12, 13).addBox(-5.0F, 0.0F, -6.0F, 5.0F, 0.0F, 6.0F, true),
                PartPose.offsetAndRotation(0.0F, -2.0F, -4.0F, -0.3927F, 0.2618F, -0.1745F));
        head.addOrReplaceChild(
                "fangs",
                CubeListBuilder.create().texOffs(14, 0).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 2.0F),
                PartPose.offset(0.0F, 1.0F, -5.0F));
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
        float idleSpeed = 0.25F;
        float idleDegree = 0.25F;
        float walkSpeed = 1.0F;
        float walkDegree = 1.0F;
        swing(this.antennaLeft, idleSpeed, idleDegree, true, 1.0F, 0.1F, ageInTicks, 1.0F);
        swing(this.antennaRight, idleSpeed, idleDegree, false, 1.0F, 0.1F, ageInTicks, 1.0F);
        walk(this.antennaLeft, idleSpeed, idleDegree * 0.25F, false, -1.0F, -0.05F, ageInTicks, 1.0F);
        walk(this.antennaRight, idleSpeed, idleDegree * 0.25F, false, -1.0F, -0.05F, ageInTicks, 1.0F);
        swing(this.legBackRight, walkSpeed, walkDegree * 1.2F, false, 0.0F, 0.2F, limbSwing, limbSwingAmount);
        flap(this.legBackRight, walkSpeed, walkDegree * 0.8F, false, -1.5F, 0.4F, limbSwing, limbSwingAmount);
        swing(this.legFrontRight, walkSpeed, walkDegree, false, 0.0F, -0.3F, limbSwing, limbSwingAmount);
        flap(this.legFrontRight, walkSpeed, walkDegree * 0.8F, false, -1.5F, 0.4F, limbSwing, limbSwingAmount);
        swing(this.legMidLeft, walkSpeed, walkDegree, false, 0.0F, 0.0F, limbSwing, limbSwingAmount);
        flap(this.legMidLeft, walkSpeed, walkDegree * 0.8F, false, -1.5F, -0.4F, limbSwing, limbSwingAmount);
        bob(this.body, walkSpeed * 2.0F, walkDegree * -0.6F, limbSwing, limbSwingAmount);
        float offsetLeft = 2.0F;
        swing(this.legBackLeft, walkSpeed, -walkDegree * 1.2F, false, offsetLeft, -0.2F, limbSwing, limbSwingAmount);
        flap(
                this.legBackLeft,
                walkSpeed,
                walkDegree * 0.8F,
                false,
                offsetLeft - 1.5F,
                -0.4F,
                limbSwing,
                limbSwingAmount);
        swing(this.legFrontLeft, walkSpeed, -walkDegree, false, offsetLeft, 0.3F, limbSwing, limbSwingAmount);
        flap(
                this.legFrontLeft,
                walkSpeed,
                walkDegree * 0.8F,
                false,
                offsetLeft + 1.5F,
                -0.4F,
                limbSwing,
                limbSwingAmount);
        swing(this.legMidRight, walkSpeed, -walkDegree, false, offsetLeft, 0.0F, limbSwing, limbSwingAmount);
        flap(
                this.legMidRight,
                walkSpeed,
                walkDegree * 0.8F,
                false,
                offsetLeft - 1.5F,
                0.4F,
                limbSwing,
                limbSwingAmount);
        swing(this.abdomen, walkSpeed, walkDegree * 0.2F, false, 3.0F, 0.0F, limbSwing, limbSwingAmount);
        this.head.yRot += netHeadYaw * Mth.DEG_TO_RAD / 1.2F;
        this.head.xRot += headPitch * Mth.DEG_TO_RAD / 1.2F;
        bite(entity.getAttackAnim(ageInTicks - entity.tickCount));
    }

    /** Lunge, then snap the head down. Matches the ant's bite clip. */
    private void bite(float attack) {
        if (attack <= 0.0F) {
            return;
        }
        float lunge;
        float snap;
        if (attack < 0.4F) {
            lunge = attack / 0.4F;
            snap = 0.0F;
        } else if (attack < 0.75F) {
            float along = (attack - 0.4F) / 0.35F;
            lunge = 1.0F - along;
            snap = along;
        } else {
            lunge = 0.0F;
            snap = 1.0F - (attack - 0.75F) / 0.25F;
        }
        this.body.z += -5.0F * lunge + 2.0F * snap;
        this.head.xRot += (-25.0F * lunge + 25.0F * snap) * Mth.DEG_TO_RAD;
        this.abdomen.xRot += 25.0F * lunge * Mth.DEG_TO_RAD;
        this.antennaLeft.xRot += -25.0F * lunge * Mth.DEG_TO_RAD;
        this.antennaLeft.yRot += -25.0F * lunge * Mth.DEG_TO_RAD;
        this.antennaRight.xRot += -25.0F * lunge * Mth.DEG_TO_RAD;
        this.antennaRight.yRot += 25.0F * lunge * Mth.DEG_TO_RAD;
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

    private static float rotation(
            float speed, float degree, boolean invert, float offset, float weight, float time, float amount) {
        float value = Mth.cos(time * speed + offset) * degree * amount + weight * amount;
        return invert ? -value : value;
    }

    private static void walk(
            ModelPart part,
            float speed,
            float degree,
            boolean invert,
            float offset,
            float weight,
            float time,
            float amount) {
        part.xRot += rotation(speed, degree, invert, offset, weight, time, amount);
    }

    private static void flap(
            ModelPart part,
            float speed,
            float degree,
            boolean invert,
            float offset,
            float weight,
            float time,
            float amount) {
        part.zRot += rotation(speed, degree, invert, offset, weight, time, amount);
    }

    private static void swing(
            ModelPart part,
            float speed,
            float degree,
            boolean invert,
            float offset,
            float weight,
            float time,
            float amount) {
        part.yRot += rotation(speed, degree, invert, offset, weight, time, amount);
    }

    private static void bob(ModelPart part, float speed, float degree, float time, float amount) {
        part.y += Mth.sin(time * speed) * amount * degree - amount * degree;
    }
}
