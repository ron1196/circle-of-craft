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

import io.github.ron1196.circleofcraft.entity.AnimatedLion;
import io.github.ron1196.circleofcraft.entity.LionAnimations;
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
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.NotNull;

public class LionBabyModel<T extends LivingEntity> extends HierarchicalModel<T> {

    private final ModelPart root;
    private final ModelPart neck;
    private final ModelPart awake;
    private final ModelPart asleep;

    public LionBabyModel(ModelPart root) {
        this.root = root.getChild("root");
        ModelPart body = this.root.getChild("body");
        this.neck = body.getChild("neck");
        this.awake = this.neck.getChild("awake");
        this.asleep = this.neck.getChild("asleep");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root =
                partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));
        PartDefinition legs =
                root.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        legs.addOrReplaceChild(
                "leftArm",
                CubeListBuilder.create()
                        .texOffs(88, 70)
                        .addBox(-1.0F, -1.0F, -1.5F, 2.0F, 10.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(2.5F, -1.0F, -4.5F));
        legs.addOrReplaceChild(
                "rightArm",
                CubeListBuilder.create()
                        .texOffs(88, 70)
                        .mirror()
                        .addBox(-1.0F, -1.0F, -1.5F, 2.0F, 10.0F, 3.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(-2.5F, -1.0F, -4.5F));
        legs.addOrReplaceChild(
                "leftLeg",
                CubeListBuilder.create()
                        .texOffs(100, 70)
                        .addBox(-1.0F, 0.5F, -1.5F, 2.0F, 7.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offset(2.0F, 0.5F, 5.5F));
        legs.addOrReplaceChild(
                "rightLeg",
                CubeListBuilder.create()
                        .texOffs(100, 70)
                        .mirror()
                        .addBox(-1.0F, 0.5F, -1.5F, 2.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(-2.0F, 0.5F, 5.5F));
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(40, 100)
                        .addBox(-3.0F, -4.0F, -8.0F, 6.0F, 7.0F, 15.0F, new CubeDeformation(0.026F)),
                PartPose.offset(0.0F, -2.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild(
                "neck",
                CubeListBuilder.create()
                        .texOffs(88, 28)
                        .addBox(-2.5F, -2.3F, -6.4F, 5.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -1.7F, -6.6F));
        neck.addOrReplaceChild(
                "awake",
                CubeListBuilder.create()
                        .texOffs(88, 0)
                        .addBox(-4.0F, -17.0F, -11.0F, 8.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 11.7F, 6.6F));
        neck.addOrReplaceChild(
                "leftEar",
                CubeListBuilder.create()
                        .texOffs(104, 28)
                        .addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(3.5F, -4.8F, 0.1F));
        neck.addOrReplaceChild(
                "rightEar",
                CubeListBuilder.create()
                        .texOffs(104, 28)
                        .mirror()
                        .addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(-3.5F, -4.8F, 0.1F));
        neck.addOrReplaceChild(
                "asleep",
                CubeListBuilder.create()
                        .texOffs(88, 14)
                        .addBox(-4.0F, -17.0F, -11.0F, 8.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 11.7F, 6.6F));
        body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create()
                        .texOffs(88, 86)
                        .addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.0F))
                        .texOffs(88, 98)
                        .addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.25F)),
                PartPose.offset(0.0F, -3.5F, 7.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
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

        boolean resting = false;
        boolean sitting = false;
        if (entity instanceof AnimatedLion animated) {
            resting = animated.lionResting();
            sitting = animated.lionSitting();
            LionAnimations animation = animated.lionAnimations();
            if (sitting) {
                this.animate(animation.sit, LionBabyAnimation.LION_SIT_IDLE, ageInTicks);
            }
            this.animate(animation.sleep, LionBabyAnimation.LION_SLEEP, ageInTicks);
            this.animate(animation.idle, LionBabyAnimation.LION_IDLE, ageInTicks);
            this.animate(
                    animation.walk,
                    LionBabyAnimation.LION_WALK,
                    ageInTicks,
                    LionModel.playbackSpeed(entity, limbSwingAmount, 1.0F));
            this.animate(
                    animation.run,
                    LionBabyAnimation.LION_RUN,
                    ageInTicks,
                    LionModel.playbackSpeed(entity, limbSwingAmount, 2.5F));
        }

        boolean asleep = resting && !(entity instanceof Mob mob && mob.isAggressive());
        this.awake.visible = !asleep;
        this.asleep.visible = asleep;

        if (!resting) {
            this.neck.xRot += headPitch * Mth.DEG_TO_RAD;
            this.neck.yRot += netHeadYaw * Mth.DEG_TO_RAD;
        }
    }
}
