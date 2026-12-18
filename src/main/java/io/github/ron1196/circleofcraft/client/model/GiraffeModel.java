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

public class GiraffeModel<T extends LivingEntity> extends HierarchicalModel<T> {

    private static final float BODY_BIND_Y = -6.0F;
    private static final float SEAT_LOCAL_Y = -12.3826F;
    private static final float SEAT_LOCAL_Z = -3.6415F;

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart saddle;

    public GiraffeModel(ModelPart root) {
        this.root = root.getChild("root");
        this.body = this.root.getChild("hips").getChild("shoulders").getChild("body");
        ModelPart neck = this.body.getChild("neck");
        this.head = neck.getChild("head");
        this.saddle = neck.getChild("saddle");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root =
                partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 26.0F, 0.0F));
        PartDefinition hips =
                root.addOrReplaceChild("hips", CubeListBuilder.create(), PartPose.offset(0.0F, -33.6174F, 12.6415F));
        PartDefinition shoulders =
                hips.addOrReplaceChild("shoulders", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, -23.0F));
        PartDefinition body = shoulders.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(1, 0)
                        .addBox(-7.5F, -14.3826F, -14.6415F, 15.0F, 20.0F, 28.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -6.0F, 10.0F));
        PartDefinition seat =
                body.addOrReplaceChild("seat", CubeListBuilder.create(), PartPose.offset(0.0F, -12.3826F, -3.6415F));
        PartDefinition neck =
                body.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offset(0.0F, -7.2347F, -3.717F));
        PartDefinition neck_r1 = neck.addOrReplaceChild(
                "neck_r1",
                CubeListBuilder.create()
                        .texOffs(1, 49)
                        .addBox(-4.5F, -54.8521F, -14.0755F, 9.0F, 17.0F, 20.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 38.9545F, 20.5467F, 0.3927F, 0.0F, 0.0F));
        PartDefinition head = neck.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(17, 15)
                        .addBox(1.0F, -37.5573F, -12.5922F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(17, 8)
                        .addBox(1.0F, -37.5573F, -12.5922F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.25F))
                        .texOffs(17, 15)
                        .mirror()
                        .addBox(-3.0F, -37.5573F, -12.5922F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                        .mirror(false)
                        .texOffs(17, 8)
                        .mirror()
                        .addBox(-3.0F, -37.5573F, -12.5922F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.25F))
                        .mirror(false),
                PartPose.offset(0.0F, -4.8079F, -9.2977F));
        PartDefinition head_r1 = head.addOrReplaceChild(
                "head_r1",
                CubeListBuilder.create()
                        .texOffs(0, 4)
                        .addBox(3.5F, -86.8521F, -6.8255F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 0)
                        .addBox(-8.5F, -86.8521F, -6.8255F, 5.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                        .texOffs(36, 90)
                        .addBox(-1.5F, -86.8521F, -4.8255F, 3.0F, 33.0F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(62, 49)
                        .addBox(-3.5F, -86.8521F, -13.8255F, 7.0F, 33.0F, 9.0F, new CubeDeformation(0.0F))
                        .texOffs(31, 52)
                        .addBox(-1.5F, -86.8521F, -16.8255F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 43.7624F, 29.8444F, 0.3927F, 0.0F, 0.0F));
        PartDefinition snout = head.addOrReplaceChild(
                "snout",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .addBox(-2.5F, -4.0F, -7.0F, 5.0F, 4.0F, 7.0F, new CubeDeformation(0.0F))
                        .texOffs(63, 16)
                        .addBox(-2.5F, -4.0F, -7.0F, 5.0F, 4.0F, 7.0F, new CubeDeformation(0.25F)),
                PartPose.offsetAndRotation(0.0F, -25.6445F, -13.8695F, 0.3927F, 0.0F, 0.0F));
        PartDefinition saddle = neck.addOrReplaceChild(
                "saddle",
                CubeListBuilder.create()
                        .texOffs(69, 91)
                        .addBox(-4.5F, -54.8521F, -14.0755F, 9.0F, 17.0F, 20.0F, new CubeDeformation(0.5F)),
                PartPose.offsetAndRotation(0.0F, 38.9545F, 20.5467F, 0.3927F, 0.0F, 0.0F));
        PartDefinition tail =
                body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -9.3826F, 13.3585F));
        PartDefinition tail_r1 = tail.addOrReplaceChild(
                "tail_r1",
                CubeListBuilder.create()
                        .texOffs(58, 0)
                        .addBox(-2.5F, 0.0F, -32.0F, 5.0F, 0.0F, 32.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 1.9635F, 0.0F, 0.0F));
        PartDefinition legs =
                root.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(6.0F, -34.0F, 12.5F));
        PartDefinition back_legs =
                legs.addOrReplaceChild("back_legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        PartDefinition leftFoot =
                back_legs.addOrReplaceChild("leftFoot", CubeListBuilder.create(), PartPose.offset(-1.0F, 32.0F, -2.5F));
        PartDefinition left_leg = leftFoot.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create()
                        .texOffs(0, 90)
                        .addBox(-2.0F, 0.0F, -2.5F, 4.0F, 32.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -32.0F, 2.5F));
        PartDefinition rightFoot = back_legs.addOrReplaceChild(
                "rightFoot", CubeListBuilder.create(), PartPose.offset(-11.0F, 32.0F, -2.5F));
        PartDefinition right_leg = rightFoot.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create()
                        .texOffs(0, 90)
                        .addBox(-2.0F, 0.0F, -2.5F, 4.0F, 32.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -32.0F, 2.5F));
        PartDefinition front_legs =
                legs.addOrReplaceChild("front_legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -23.0F));
        PartDefinition leftHand = front_legs.addOrReplaceChild(
                "leftHand", CubeListBuilder.create(), PartPose.offset(-1.0F, 32.0F, -2.5F));
        PartDefinition left_arm = leftHand.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create()
                        .texOffs(0, 90)
                        .addBox(-2.0F, 0.0F, -2.5F, 4.0F, 32.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -32.0F, 2.5F));
        PartDefinition rightHand = front_legs.addOrReplaceChild(
                "rightHand", CubeListBuilder.create(), PartPose.offset(-11.0F, 32.0F, -2.5F));
        PartDefinition right_arm = rightHand.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(0, 90)
                        .mirror()
                        .addBox(-2.0F, 0.0F, -2.5F, 4.0F, 32.0F, 5.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(0.0F, -32.0F, 2.5F));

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
        boolean saddled = entity instanceof io.github.ron1196.circleofcraft.entity.animal.GiraffeEntity giraffe
                && giraffe.isSaddled();
        this.saddle.visible = saddled;

        if (entity instanceof io.github.ron1196.circleofcraft.entity.animal.GiraffeEntity giraffe) {
            var animation = giraffe.animations();
            this.animate(animation.idle, GiraffeAnimation.GIRAFFE_IDLE, ageInTicks);
            this.animate(
                    animation.walk,
                    GiraffeAnimation.GIRAFFE_WALK,
                    ageInTicks,
                    LionModel.playbackSpeed(entity, limbSwingAmount, 1.3F));
            this.animate(
                    animation.run,
                    GiraffeAnimation.GIRAFFE_RUN,
                    ageInTicks,
                    LionModel.playbackSpeed(entity, limbSwingAmount, 1.43F));
            giraffe.setSaddleVisualOffset(seatDrop(this.body));
        }

        this.head.xRot += headPitch * Mth.DEG_TO_RAD;
        this.head.yRot += netHeadYaw * Mth.DEG_TO_RAD;
    }

    /** How far the shoulder seat has moved from its bind pose, in blocks. Negative when the gallop drops the body. */
    private static double seatDrop(ModelPart body) {
        float y = SEAT_LOCAL_Y;
        float z = SEAT_LOCAL_Z;
        float xRot = body.xRot;
        float y1 = y * Mth.cos(xRot) - z * Mth.sin(xRot);
        float modelY = body.y + y1;
        float bindModelY = BODY_BIND_Y + SEAT_LOCAL_Y;
        return -(modelY - bindModelY) / 16.0F;
    }
}
