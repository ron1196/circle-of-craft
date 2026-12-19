/*
 * Copyright (c) 2022 Starfish Studios, Inc.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package io.github.ron1196.circleofcraft.client.model;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class GiraffeBabyModel<T extends LivingEntity> extends HierarchicalModel<T> {

    private final ModelPart root;
    private final ModelPart neck;

    public GiraffeBabyModel(ModelPart root) {
        this.root = root.getChild("root");
        this.neck = this.root.getChild("neck");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root =
                partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 7.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-3.5F, -4.0F, -6.5F, 7.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -1.0F, 0.5F));
        PartDefinition tail =
                body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, 6.5F));
        PartDefinition tail_r1 = tail.addOrReplaceChild(
                "tail_r1",
                CubeListBuilder.create()
                        .texOffs(-13, 41)
                        .addBox(-3.5F, -22.0F, 7.0F, 7.0F, 0.0F, 13.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -2.0724F, -22.9936F, -1.3526F, 0.0F, 0.0F));
        PartDefinition neck = root.addOrReplaceChild(
                "neck",
                CubeListBuilder.create()
                        .texOffs(0, 21)
                        .addBox(-1.5F, -13.0F, -3.5F, 3.0F, 15.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -3.0F, -4.5F));
        PartDefinition bone = neck.addOrReplaceChild(
                "bone",
                CubeListBuilder.create()
                        .texOffs(16, 32)
                        .addBox(-0.5F, -37.0F, -3.0F, 1.0F, 15.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 20.0F, 4.5F));
        PartDefinition skull2 = neck.addOrReplaceChild(
                "skull2",
                CubeListBuilder.create()
                        .texOffs(36, 32)
                        .addBox(-2.0F, -3.0F, -9.5F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
                        .texOffs(40, 0)
                        .addBox(-2.0F, -3.0F, -9.5F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.25F))
                        .texOffs(16, 21)
                        .addBox(-3.0F, -5.0F, -4.5F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.025F))
                        .texOffs(40, 11)
                        .addBox(-3.0F, -8.0F, -0.5F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(40, 16)
                        .addBox(-3.0F, -8.0F, -0.5F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.25F))
                        .texOffs(40, 11)
                        .mirror()
                        .addBox(1.0F, -8.0F, -0.5F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                        .mirror(false)
                        .texOffs(40, 16)
                        .mirror()
                        .addBox(1.0F, -8.0F, -0.5F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.25F))
                        .mirror(false),
                PartPose.offset(0.0F, -12.0F, 0.0F));
        PartDefinition rightEar = skull2.addOrReplaceChild(
                "rightEar",
                CubeListBuilder.create()
                        .texOffs(40, 8)
                        .addBox(-4.0F, -1.0F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-3.0F, -4.0F, 0.0F));
        PartDefinition leftEar = skull2.addOrReplaceChild(
                "leftEar",
                CubeListBuilder.create()
                        .texOffs(40, 8)
                        .mirror()
                        .addBox(0.5F, -1.0F, -0.5F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(2.5F, -4.0F, 0.0F));
        PartDefinition legs =
                root.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(-1.5F, 2.0F, 0.5F));
        PartDefinition backLegs =
                legs.addOrReplaceChild("backLegs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 5.0F));
        PartDefinition rightLeg = backLegs.addOrReplaceChild(
                "rightLeg",
                CubeListBuilder.create()
                        .texOffs(26, 32)
                        .addBox(-1.5F, 1.0F, -1.5F, 2.0F, 14.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition leftLeg = backLegs.addOrReplaceChild(
                "leftLeg",
                CubeListBuilder.create()
                        .texOffs(26, 32)
                        .mirror()
                        .addBox(-0.5F, 1.0F, -1.5F, 2.0F, 14.0F, 3.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(3.0F, 0.0F, 0.0F));
        PartDefinition frontLegs =
                legs.addOrReplaceChild("frontLegs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -5.0F));
        PartDefinition rightArm = frontLegs.addOrReplaceChild(
                "rightArm",
                CubeListBuilder.create()
                        .texOffs(26, 32)
                        .addBox(-1.5F, 1.0F, -1.5F, 2.0F, 14.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition leftArm = frontLegs.addOrReplaceChild(
                "leftArm",
                CubeListBuilder.create()
                        .texOffs(26, 32)
                        .mirror()
                        .addBox(-0.5F, 1.0F, -1.5F, 2.0F, 14.0F, 3.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(3.0F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public @NotNull ModelPart root() {
        return this.root;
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
        if (entity instanceof io.github.ron1196.circleofcraft.entity.animal.GiraffeEntity giraffe) {
            var animation = giraffe.animations();
            this.animate(animation.idle, GiraffeBabyAnimation.GIRAFFE_IDLE, ageInTicks);
            this.animate(
                    animation.walk,
                    GiraffeBabyAnimation.GIRAFFE_WALK,
                    ageInTicks,
                    LionModel.playbackSpeed(entity, limbSwingAmount, 1.56F));
            this.animate(
                    animation.run,
                    GiraffeBabyAnimation.GIRAFFE_RUN,
                    ageInTicks,
                    LionModel.playbackSpeed(entity, limbSwingAmount, 1.56F));
        }

        this.neck.xRot += headPitch * Mth.DEG_TO_RAD;
        this.neck.yRot += netHeadYaw * Mth.DEG_TO_RAD;
    }
}
