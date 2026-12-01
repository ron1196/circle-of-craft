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
import io.github.ron1196.circleofcraft.entity.animal.LionEntity;
import io.github.ron1196.circleofcraft.entity.hostile.OutlanderEntity;
import io.github.ron1196.circleofcraft.entity.npc.TicketLionEntity;
import io.github.ron1196.circleofcraft.entity.npc.ZiraEntity;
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
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.jetbrains.annotations.NotNull;

public class LionModel<T extends LivingEntity> extends HierarchicalModel<T> {

    private final ModelPart root;
    private final ModelPart neck;
    private final ModelPart awake;
    private final ModelPart angry;
    private final ModelPart asleep;
    private final ModelPart mane;
    private final ModelPart glasses;

    public LionModel(ModelPart root) {
        this.root = root.getChild("root");
        ModelPart body = this.root.getChild("body");
        this.neck = body.getChild("neck");
        this.awake = this.neck.getChild("awake");
        this.angry = this.neck.getChild("angry");
        this.asleep = this.neck.getChild("asleep");
        this.mane = this.neck.getChild("mane");
        this.glasses = this.neck.getChild("glasses");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root =
                partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-5.0F, -6.0F, -11.0F, 10.0F, 12.0F, 24.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, -17.0F, -3.0F));
        PartDefinition tail = body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create()
                        .texOffs(72, 73)
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, -5.0F, 13.0F, 1.5708F, 0.0F, 0.0F));
        tail.addOrReplaceChild(
                "tail2",
                CubeListBuilder.create()
                        .texOffs(80, 73)
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                        .texOffs(80, 80)
                        .addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F, new CubeDeformation(0.3F)),
                PartPose.offset(0.0F, 8.0F, 0.0F));
        PartDefinition neck = body.addOrReplaceChild(
                "neck",
                CubeListBuilder.create()
                        .texOffs(68, 19)
                        .addBox(-2.4F, -1.8F, -10.0F, 5.0F, 4.0F, 3.0F, new CubeDeformation(0.0F))
                        .texOffs(72, 66)
                        .addBox(-1.4F, -0.8F, -10.0F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.1F)),
                PartPose.offset(-0.1F, -1.2F, -12.0F));
        neck.addOrReplaceChild(
                "awake",
                CubeListBuilder.create()
                        .texOffs(0, 66)
                        .addBox(-5.0F, -25.0F, -22.0F, 10.0F, 10.0F, 8.0F, new CubeDeformation(0.02F)),
                PartPose.offset(0.1F, 18.2F, 15.0F));
        neck.addOrReplaceChild(
                "angry",
                CubeListBuilder.create()
                        .texOffs(0, 104)
                        .addBox(-5.0F, -25.0F, -22.0F, 10.0F, 10.0F, 8.0F, new CubeDeformation(0.02F)),
                PartPose.offset(0.1F, 18.2F, 15.0F));
        neck.addOrReplaceChild(
                "asleep",
                CubeListBuilder.create()
                        .texOffs(0, 85)
                        .addBox(-5.0F, -25.0F, -22.0F, 10.0F, 10.0F, 8.0F, new CubeDeformation(0.02F)),
                PartPose.offset(0.1F, 18.2F, 15.0F));
        neck.addOrReplaceChild(
                "jaw",
                CubeListBuilder.create()
                        .texOffs(68, 26)
                        .addBox(-2.5F, 0.0F, -3.0F, 5.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                        .texOffs(68, 31)
                        .addBox(-1.5F, -1.0F, -3.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)),
                PartPose.offset(0.1F, 2.2F, -7.0F));
        PartDefinition ears =
                neck.addOrReplaceChild("ears", CubeListBuilder.create(), PartPose.offset(0.1F, -5.8F, -4.5F));
        ears.addOrReplaceChild(
                "leftEar",
                CubeListBuilder.create()
                        .texOffs(80, 31)
                        .addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offset(4.5F, -0.5F, 0.0F));
        ears.addOrReplaceChild(
                "rightEar",
                CubeListBuilder.create()
                        .texOffs(80, 31)
                        .mirror()
                        .addBox(-1.5F, -2.5F, -0.5F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(-4.5F, -0.5F, 0.0F));
        neck.addOrReplaceChild(
                "mane",
                CubeListBuilder.create()
                        .texOffs(0, 36)
                        .addBox(-7.9F, -9.8F, -5.0F, 16.0F, 16.0F, 14.0F, new CubeDeformation(0.0F))
                        .texOffs(60, 36)
                        .addBox(-7.9F, -9.8F, -5.0F, 16.0F, 16.0F, 14.0F, new CubeDeformation(0.5F))
                        .texOffs(36, 66)
                        .addBox(-4.9F, -5.8F, -8.5F, 10.0F, 10.0F, 8.0F, new CubeDeformation(0.5F)),
                PartPose.offset(0.0F, -1.0F, 1.0F));
        // Same shell as the head, inflated just enough to sit on the face. The old ticket lion
        // drew its glasses as a few black pixels on a head overlay, not as a solid bar.
        neck.addOrReplaceChild(
                "glasses",
                CubeListBuilder.create()
                        .texOffs(88, 0)
                        .addBox(-5.0F, -25.0F, -22.0F, 10.0F, 10.0F, 8.0F, new CubeDeformation(0.2F)),
                PartPose.offset(0.1F, 18.2F, 15.0F));
        PartDefinition legs =
                root.addOrReplaceChild("legs", CubeListBuilder.create(), PartPose.offset(0.0F, -22.0F, -15.0F));
        PartDefinition frontLegs =
                legs.addOrReplaceChild("front_legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.1F, 1.0F));
        frontLegs.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create()
                        .texOffs(68, 0)
                        .addBox(-3.0F, 0.1F, -1.5F, 4.0F, 14.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offset(3.75F, 7.9F, 4.5F));
        frontLegs.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(68, 0)
                        .mirror()
                        .addBox(-1.0F, 0.1F, -1.5F, 4.0F, 14.0F, 5.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(-3.75F, 7.9F, 4.5F));
        PartDefinition backLegs =
                legs.addOrReplaceChild("back_legs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 5.0F));
        backLegs.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create()
                        .texOffs(68, 0)
                        .addBox(-2.0F, -1.5F, -1.5F, 4.0F, 14.0F, 5.0F, new CubeDeformation(0.0F)),
                PartPose.offset(3.1F, 9.5F, 18.5F));
        backLegs.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create()
                        .texOffs(68, 0)
                        .mirror()
                        .addBox(-2.0F, -1.5F, -1.5F, 4.0F, 14.0F, 5.0F, new CubeDeformation(0.0F))
                        .mirror(false),
                PartPose.offset(-3.1F, 9.5F, 18.5F));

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
        if (entity instanceof AnimatedLion animated) {
            resting = animated.lionResting();
            LionAnimations animation = animated.lionAnimations();
            this.animate(animation.attack, LionAnimation.LION_ATTACK, ageInTicks);
            this.animate(animation.sleep, LionAnimation.LION_SLEEP, ageInTicks);
            this.animate(animation.sleepAlt, LionAnimation.LION_SLEEP2, ageInTicks);
            this.animate(animation.idle, LionAnimation.LION_IDLE, ageInTicks);
            this.animate(
                    animation.walk, LionAnimation.LION_WALK, ageInTicks, playbackSpeed(entity, limbSwingAmount, 2.0F));
            this.animate(
                    animation.prey, LionAnimation.LION_PREY, ageInTicks, playbackSpeed(entity, limbSwingAmount, 0.8F));
            this.animate(
                    animation.run, LionAnimation.LION_RUN, ageInTicks, playbackSpeed(entity, limbSwingAmount, 2.5F));
        }

        boolean angry = entity instanceof Mob mob && mob.isAggressive();
        boolean asleep = resting && !angry;
        this.awake.visible = !asleep && !angry;
        this.asleep.visible = asleep;
        this.angry.visible = angry;
        this.mane.visible = showMane(entity);
        this.glasses.visible = entity instanceof TicketLionEntity;

        if (!resting) {
            this.neck.xRot += headPitch * Mth.DEG_TO_RAD;
            this.neck.yRot += netHeadYaw * Mth.DEG_TO_RAD;
        }
    }

    static boolean showMane(LivingEntity entity) {
        if (entity.isBaby()) {
            return false;
        }
        if (entity instanceof LionEntity lion) {
            return lion.shouldShowMane();
        }
        if (entity instanceof OutlanderEntity outlander) {
            return !outlander.isFemale();
        }
        return !(entity instanceof ZiraEntity);
    }

    static float playbackSpeed(LivingEntity entity, float limbSwingAmount, float base) {
        var movement = entity.getAttribute(Attributes.MOVEMENT_SPEED);
        double blocksPerTick = movement == null ? 0.25D : movement.getValue();
        double gait = Math.min(8.64D * blocksPerTick, 1.0D) * 0.65D;
        return base * Mth.clamp(limbSwingAmount / (float) Math.max(gait, 0.05D), 0.4F, 2.0F);
    }
}
