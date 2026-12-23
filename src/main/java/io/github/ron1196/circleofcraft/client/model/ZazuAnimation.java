package io.github.ron1196.circleofcraft.client.model;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;

public final class ZazuAnimation {

    private ZazuAnimation() {}

    public static final AnimationDefinition IDLE = AnimationDefinition.Builder.withLength(2.8F)
            .looping()
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.7F,
                                    KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.4F,
                                    KeyframeAnimations.degreeVec(0.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.1F,
                                    KeyframeAnimations.degreeVec(-1.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.8F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.7F,
                                    KeyframeAnimations.posVec(0.0F, 0.28F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.4F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.1F,
                                    KeyframeAnimations.posVec(0.0F, 0.25F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.8F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legL",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.7F,
                                    KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.4F,
                                    KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.1F,
                                    KeyframeAnimations.degreeVec(1.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.8F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legL",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.7F,
                                    KeyframeAnimations.posVec(0.0F, -0.307F, 0.111F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.4F,
                                    KeyframeAnimations.posVec(0.0F, 0.007F, -0.025F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.1F,
                                    KeyframeAnimations.posVec(0.0F, -0.275F, 0.099F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.8F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legR",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.7F,
                                    KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.4F,
                                    KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.1F,
                                    KeyframeAnimations.degreeVec(1.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.8F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legR",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.7F,
                                    KeyframeAnimations.posVec(0.0F, -0.307F, 0.111F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.4F,
                                    KeyframeAnimations.posVec(0.0F, 0.007F, -0.025F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.1F,
                                    KeyframeAnimations.posVec(0.0F, -0.275F, 0.099F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.8F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "head",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.45F,
                                    KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(-4.0F, 16.0F, -5.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.35F,
                                    KeyframeAnimations.degreeVec(-3.0F, 15.0F, -4.5F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.65F,
                                    KeyframeAnimations.degreeVec(2.0F, -12.0F, 4.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.25F,
                                    KeyframeAnimations.degreeVec(1.5F, -11.0F, 3.5F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.55F,
                                    KeyframeAnimations.degreeVec(-1.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.8F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "jaw",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-11.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.7F,
                                    KeyframeAnimations.degreeVec(-8.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.4F,
                                    KeyframeAnimations.degreeVec(-11.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.1F,
                                    KeyframeAnimations.degreeVec(-8.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.8F,
                                    KeyframeAnimations.degreeVec(-11.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "tail",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.7F,
                                    KeyframeAnimations.degreeVec(4.5F, 1.5F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.4F,
                                    KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.1F,
                                    KeyframeAnimations.degreeVec(4.0F, -1.5F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.8F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "wingL",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.7F,
                                    KeyframeAnimations.degreeVec(1.5F, 2.5F, -1.5F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.4F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.1F,
                                    KeyframeAnimations.degreeVec(1.2F, 2.0F, -1.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.8F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "wingR",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.7F,
                                    KeyframeAnimations.degreeVec(1.5F, -2.5F, 1.5F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.4F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.1F,
                                    KeyframeAnimations.degreeVec(1.2F, -2.0F, 1.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.8F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .build();

    public static final AnimationDefinition WALK = AnimationDefinition.Builder.withLength(0.8F)
            .looping()
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(7.0F, -3.5F, 3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.degreeVec(4.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.degreeVec(7.0F, 3.5F, -3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(4.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.degreeVec(7.0F, -3.5F, 3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.75F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.posVec(0.18F, 1.25F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.posVec(0.0F, 0.75F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.posVec(-0.18F, 1.25F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.posVec(0.0F, 0.75F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legR",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.degreeVec(26.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(-8.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legR",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.4F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.posVec(0.0F, -1.05F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.posVec(0.0F, 0.3F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.posVec(0.0F, 1.1F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.posVec(0.0F, 0.4F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legL",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(26.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.degreeVec(-8.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.degreeVec(26.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legL",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.3F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.posVec(0.0F, 1.1F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.posVec(0.0F, 0.4F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.posVec(0.0F, -1.05F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.posVec(0.0F, 0.3F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "head",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(6.0F, 2.5F, -2.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.degreeVec(-9.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.degreeVec(6.0F, -2.5F, 2.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(-9.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.degreeVec(6.0F, 2.5F, -2.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "head",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.2F, -0.85F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.posVec(0.0F, 0.15F, 0.55F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.posVec(0.0F, -0.2F, -0.85F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.posVec(0.0F, 0.15F, 0.55F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.posVec(0.0F, -0.2F, -0.85F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "jaw",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.degreeVec(-12.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(-12.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "tail",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(4.0F, 6.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.degreeVec(-4.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.degreeVec(4.0F, -6.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(-4.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.degreeVec(4.0F, 6.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "wingL",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-3.0F, 5.0F, -3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.degreeVec(3.0F, 2.0F, -1.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.degreeVec(-3.0F, 5.0F, -3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(3.0F, 2.0F, -1.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.degreeVec(-3.0F, 5.0F, -3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "wingR",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-3.0F, -5.0F, 3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.degreeVec(3.0F, -2.0F, 1.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.degreeVec(-3.0F, -5.0F, 3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(3.0F, -2.0F, 1.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.degreeVec(-3.0F, -5.0F, 3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .build();

    public static final AnimationDefinition FLY = AnimationDefinition.Builder.withLength(0.6F)
            .looping()
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(22.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.15F,
                                    KeyframeAnimations.degreeVec(16.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.3F,
                                    KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.45F,
                                    KeyframeAnimations.degreeVec(26.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(22.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 4.2F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.15F,
                                    KeyframeAnimations.posVec(0.0F, 5.6F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.3F,
                                    KeyframeAnimations.posVec(0.0F, 4.8F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.45F,
                                    KeyframeAnimations.posVec(0.0F, 3.6F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.posVec(0.0F, 4.2F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "wingL",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(8.0F, 76.0F, -44.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.15F,
                                    KeyframeAnimations.degreeVec(-8.0F, 74.0F, 36.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.3F,
                                    KeyframeAnimations.degreeVec(-4.0F, 70.0F, 18.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.45F,
                                    KeyframeAnimations.degreeVec(12.0F, 68.0F, -34.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(8.0F, 76.0F, -44.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "wingR",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(8.0F, -76.0F, 44.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.15F,
                                    KeyframeAnimations.degreeVec(-8.0F, -74.0F, -36.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.3F,
                                    KeyframeAnimations.degreeVec(-4.0F, -70.0F, -18.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.45F,
                                    KeyframeAnimations.degreeVec(12.0F, -68.0F, 34.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(8.0F, -76.0F, 44.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legL",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(46.0F, 0.0F, 4.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.3F,
                                    KeyframeAnimations.degreeVec(54.0F, 0.0F, 4.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(46.0F, 0.0F, 4.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legR",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(46.0F, 0.0F, -4.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.3F,
                                    KeyframeAnimations.degreeVec(54.0F, 0.0F, -4.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(46.0F, 0.0F, -4.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "head",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-16.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.15F,
                                    KeyframeAnimations.degreeVec(-12.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.3F,
                                    KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.45F,
                                    KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(-16.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "jaw",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-7.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.3F,
                                    KeyframeAnimations.degreeVec(-5.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(-7.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "tail",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-16.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.15F,
                                    KeyframeAnimations.degreeVec(-24.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.3F,
                                    KeyframeAnimations.degreeVec(-18.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.45F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(-16.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .build();

    public static final AnimationDefinition TALK = AnimationDefinition.Builder.withLength(2.0F)
            .looping()
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(-7.0F, 4.0F, -2.5F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.55F,
                                    KeyframeAnimations.degreeVec(-2.0F, -3.0F, 2.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.95F,
                                    KeyframeAnimations.degreeVec(-8.5F, -5.0F, 3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.3F,
                                    KeyframeAnimations.degreeVec(-3.0F, 4.0F, -2.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.65F,
                                    KeyframeAnimations.degreeVec(-6.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 0.55F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.55F,
                                    KeyframeAnimations.posVec(0.0F, 0.15F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.95F,
                                    KeyframeAnimations.posVec(0.0F, 0.65F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.3F,
                                    KeyframeAnimations.posVec(0.0F, 0.15F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.65F,
                                    KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legL",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(7.0F, -4.0F, 2.5F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.55F,
                                    KeyframeAnimations.degreeVec(2.0F, 3.0F, -2.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.95F,
                                    KeyframeAnimations.degreeVec(8.5F, 5.0F, -3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.3F,
                                    KeyframeAnimations.degreeVec(3.0F, -4.0F, 2.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.65F,
                                    KeyframeAnimations.degreeVec(6.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legL",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(-0.099F, -0.708F, 0.594F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.55F,
                                    KeyframeAnimations.posVec(0.057F, -0.096F, -0.027F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.95F,
                                    KeyframeAnimations.posVec(0.098F, -0.639F, 0.292F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.3F,
                                    KeyframeAnimations.posVec(-0.054F, -0.263F, 0.326F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.65F,
                                    KeyframeAnimations.posVec(0.0F, -0.573F, 0.388F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legR",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(7.0F, -4.0F, 2.5F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.55F,
                                    KeyframeAnimations.degreeVec(2.0F, 3.0F, -2.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.95F,
                                    KeyframeAnimations.degreeVec(8.5F, 5.0F, -3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.3F,
                                    KeyframeAnimations.degreeVec(3.0F, -4.0F, 2.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.65F,
                                    KeyframeAnimations.degreeVec(6.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legR",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(-0.083F, -0.541F, 0.237F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.55F,
                                    KeyframeAnimations.posVec(0.066F, -0.255F, 0.23F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.95F,
                                    KeyframeAnimations.posVec(0.123F, -0.826F, 0.743F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.3F,
                                    KeyframeAnimations.posVec(-0.04F, -0.113F, -0.017F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.65F,
                                    KeyframeAnimations.posVec(0.0F, -0.573F, 0.388F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "head",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.2F,
                                    KeyframeAnimations.degreeVec(-10.0F, 8.0F, -5.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.4F,
                                    KeyframeAnimations.degreeVec(6.0F, 6.0F, -3.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.65F,
                                    KeyframeAnimations.degreeVec(-6.0F, -12.0F, 6.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.95F,
                                    KeyframeAnimations.degreeVec(-12.0F, -10.0F, 5.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.2F,
                                    KeyframeAnimations.degreeVec(5.0F, 10.0F, -5.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.5F,
                                    KeyframeAnimations.degreeVec(-8.0F, 8.0F, -4.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.75F,
                                    KeyframeAnimations.degreeVec(4.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "jaw",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.15F,
                                    KeyframeAnimations.degreeVec(14.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.3F,
                                    KeyframeAnimations.degreeVec(-16.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.45F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.6F,
                                    KeyframeAnimations.degreeVec(-16.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.8F,
                                    KeyframeAnimations.degreeVec(16.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(-14.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.15F,
                                    KeyframeAnimations.degreeVec(12.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.32F,
                                    KeyframeAnimations.degreeVec(-16.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.5F,
                                    KeyframeAnimations.degreeVec(15.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.7F,
                                    KeyframeAnimations.degreeVec(-16.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "wingL",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(6.0F, 36.0F, -22.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.55F,
                                    KeyframeAnimations.degreeVec(2.0F, 16.0F, -8.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.95F,
                                    KeyframeAnimations.degreeVec(10.0F, 48.0F, -30.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.3F,
                                    KeyframeAnimations.degreeVec(0.0F, 12.0F, -6.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.65F,
                                    KeyframeAnimations.degreeVec(6.0F, 32.0F, -18.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "wingR",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(6.0F, -32.0F, 18.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.55F,
                                    KeyframeAnimations.degreeVec(2.0F, -14.0F, 6.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.95F,
                                    KeyframeAnimations.degreeVec(10.0F, -48.0F, 30.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.3F,
                                    KeyframeAnimations.degreeVec(0.0F, -12.0F, 6.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.65F,
                                    KeyframeAnimations.degreeVec(6.0F, -28.0F, 16.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "tail",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(11.0F, 4.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.55F,
                                    KeyframeAnimations.degreeVec(-2.0F, -3.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.95F,
                                    KeyframeAnimations.degreeVec(14.0F, -5.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.3F,
                                    KeyframeAnimations.degreeVec(-1.0F, 3.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    1.65F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .build();

    public static final AnimationDefinition PANIC = AnimationDefinition.Builder.withLength(0.5F)
            .looping()
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(14.0F, -6.0F, 5.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(8.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(14.0F, 6.0F, -5.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(8.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(14.0F, -6.0F, 5.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 1.2F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.posVec(0.3F, 2.1F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 1.2F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.posVec(-0.3F, 2.1F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.0F, 1.2F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legR",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-42.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(38.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(-12.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-42.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legR",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.posVec(0.0F, -0.7F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 0.2F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.posVec(0.0F, 1.4F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legL",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(38.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(-12.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(-42.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(38.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "legL",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.2F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.posVec(0.0F, 1.4F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.posVec(0.0F, -0.7F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.0F, 0.2F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "wingL",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(12.0F, 62.0F, -40.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(-6.0F, 58.0F, 28.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(12.0F, 62.0F, -40.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(-6.0F, 58.0F, 28.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(12.0F, 62.0F, -40.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "wingR",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(12.0F, -62.0F, 40.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(-6.0F, -58.0F, -28.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(12.0F, -62.0F, 40.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(-6.0F, -58.0F, -28.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(12.0F, -62.0F, 40.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "head",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-14.0F, 10.0F, -6.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(-4.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(-14.0F, -10.0F, 6.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(-4.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-14.0F, 10.0F, -6.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "jaw",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(17.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(18.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(17.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "tail",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(22.0F, 10.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(14.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(22.0F, -10.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(14.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(22.0F, 10.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .build();
}
