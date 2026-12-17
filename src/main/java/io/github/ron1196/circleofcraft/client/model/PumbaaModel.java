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

import io.github.ron1196.circleofcraft.entity.npc.PumbaaEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import org.jetbrains.annotations.NotNull;

public class PumbaaModel extends HierarchicalModel<Mob> {

    private final ModelPart root;
    private final ModelPart neck;

    public PumbaaModel(ModelPart root) {
        this.root = root.getChild("root");
        this.neck = this.root.getChild("body").getChild("neck");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root =
                partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 13.0F, 0.0F));
        PartDefinition body =
                root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        body.addOrReplaceChild(
                "body_r1",
                CubeListBuilder.create()
                        .texOffs(36, 25)
                        .addBox(0.0F, -23.0F, 4.0F, 0.0F, 16.0F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 0)
                        .addBox(-5.0F, -23.0F, -5.0F, 10.0F, 16.0F, 9.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -1.0F, 15.0F, 1.5708F, 0.0F, 0.0F));
        PartDefinition neck =
                body.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offset(0.0F, -2.0F, -9.0F));
        neck.addOrReplaceChild(
                "neck_r1",
                CubeListBuilder.create()
                        .texOffs(0, 25)
                        .addBox(-4.0F, -14.7071F, -18.2929F, 8.0F, 5.0F, 10.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 40)
                        .addBox(-4.5F, -14.4F, -14.2929F, 2.0F, 4.4F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 40)
                        .mirror()
                        .addBox(2.5F, -14.4F, -14.2929F, 2.0F, 4.4F, 4.0F, new CubeDeformation(0.0F))
                        .mirror(false)
                        .texOffs(38, 20)
                        .mirror()
                        .addBox(-5.0F, -18.2F, -9.5F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                        .mirror(false)
                        .texOffs(38, 20)
                        .addBox(2.0F, -18.2F, -9.5F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 2.8284F, 15.5564F, 0.7854F, 0.0F, 0.0F));
        PartDefinition tusks = neck.addOrReplaceChild(
                "tusks",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 3.2426F, -5.6569F, 1.5708F, 0.0F, 0.0F));
        tusks.addOrReplaceChild(
                "tusks_r1",
                CubeListBuilder.create()
                        .texOffs(38, 11)
                        .addBox(4.0F, 2.9076F, -5.1931F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                        .texOffs(38, 11)
                        .mirror()
                        .addBox(-4.0F, 2.9076F, -5.1931F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offsetAndRotation(-1.0F, 4.3424F, 1.1931F, -2.3562F, 0.0F, 0.0F));
        PartDefinition legs =
                root.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(3.0F, 5.0F, -5.0F));
        legs.addOrReplaceChild(
                "leftArm",
                CubeListBuilder.create()
                        .texOffs(38, 0)
                        .addBox(-2.0F, -1.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        legs.addOrReplaceChild(
                "rightLeg",
                CubeListBuilder.create()
                        .texOffs(38, 0)
                        .addBox(-2.0F, -1.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-6.0F, 0.0F, 12.0F));
        legs.addOrReplaceChild(
                "leftLeg",
                CubeListBuilder.create()
                        .texOffs(38, 0)
                        .addBox(-2.0F, -1.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 12.0F));
        legs.addOrReplaceChild(
                "rightArm",
                CubeListBuilder.create()
                        .texOffs(38, 0)
                        .addBox(-2.0F, -1.0F, -2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)),
                PartPose.offset(-6.0F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public @NotNull ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(
            @NotNull Mob entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        if (entity instanceof PumbaaEntity pumbaa) {
            this.animate(pumbaa.idleAnimation(), PumbaaAnimation.PUMBAA_IDLE, ageInTicks);
            this.animate(
                    pumbaa.walkAnimation(),
                    PumbaaAnimation.PUMBAA_WALK,
                    ageInTicks,
                    LionModel.playbackSpeed(entity, limbSwingAmount, 2.5F));
            this.animate(
                    pumbaa.runAnimation(),
                    PumbaaAnimation.PUMBAA_RUN,
                    ageInTicks,
                    LionModel.playbackSpeed(entity, limbSwingAmount, 2.0F));
            this.animate(pumbaa.attackAnimation(), PumbaaAnimation.PUMBAA_ATTACK, ageInTicks);
        }
        this.neck.xRot += headPitch * Mth.DEG_TO_RAD;
        this.neck.yRot += netHeadYaw * Mth.DEG_TO_RAD;
    }
}
