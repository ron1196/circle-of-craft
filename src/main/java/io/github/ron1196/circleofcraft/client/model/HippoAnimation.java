package io.github.ron1196.circleofcraft.client.model;

<<<<<<< HEAD
=======
import static net.minecraft.client.animation.AnimationChannel.Interpolations.LINEAR;

>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;

<<<<<<< HEAD
public class HippoAnimation {
    public static final AnimationDefinition HIPPO_BABY_TRANSFORM = AnimationDefinition.Builder.withLength(0.0F)
            .looping()
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.SCALE,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.scaleVec(1.4F, 1.4F, 1.4F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .build();

    public static final AnimationDefinition HIPPO_LOOK_AT_TARGET = AnimationDefinition.Builder.withLength(0.0F)
            .looping()
            .addAnimation(
                    "melon",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 12.12F, -23.4F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "melon",
                    new AnimationChannel(
                            AnimationChannel.Targets.SCALE,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.scaleVec(0.675F, 0.675F, 0.675F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .build();

    public static final AnimationDefinition HIPPO_IDLE = AnimationDefinition.Builder.withLength(2.0F)
=======
final class HippoAnimation {
    private HippoAnimation() {}

    static final AnimationDefinition HIPPO_IDLE = AnimationDefinition.Builder.withLength(2.0F)
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .looping()
            .addAnimation(
                    "trunk",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0833F,
                                    KeyframeAnimations.degreeVec(-0.97F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 1.0F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0833F, -0.97F, 0.0F, 0.0F, LINEAR),
                            rotation(2.0F, 1.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "trunk2",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, -1.62F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(-0.71F, 0.0F, 1.98F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.6667F,
                                    KeyframeAnimations.degreeVec(0.5F, 0.0F, -1.83F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, -1.62F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 1.0F, 0.0F, -1.62F, LINEAR),
                            rotation(0.75F, -0.71F, 0.0F, 1.98F, LINEAR),
                            rotation(1.6667F, 0.5F, 0.0F, -1.83F, LINEAR),
                            rotation(2.0F, 1.0F, 0.0F, -1.62F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "trunk3",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.1667F,
                                    KeyframeAnimations.degreeVec(-0.87F, 0.0F, -1.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.625F,
                                    KeyframeAnimations.degreeVec(0.38F, 0.0F, -1.85F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 1.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5F, 0.0F, 0.0F, 2.0F, LINEAR),
                            rotation(1.1667F, -0.87F, 0.0F, -1.0F, LINEAR),
                            rotation(1.625F, 0.38F, 0.0F, -1.85F, LINEAR),
                            rotation(2.0F, 1.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "trunk4",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, -1.9F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(-0.97F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.8333F,
                                    KeyframeAnimations.degreeVec(0.87F, 0.0F, -1.96F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, -1.9F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 1.0F, 0.0F, -1.9F, LINEAR),
                            rotation(0.9167F, -0.97F, 0.0F, 2.0F, LINEAR),
                            rotation(1.8333F, 0.87F, 0.0F, -1.96F, LINEAR),
                            rotation(2.0F, 1.0F, 0.0F, -1.9F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_ear",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0833F,
                                    KeyframeAnimations.degreeVec(-0.97F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 1.0F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0833F, -0.97F, 0.0F, 0.0F, LINEAR),
                            rotation(2.0F, 1.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_ear",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0833F,
                                    KeyframeAnimations.degreeVec(-0.97F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "left_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.1F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "right_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.1F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "left_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, -0.1F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "right_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, -0.1F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .build();

    public static final AnimationDefinition HIPPO_WALK = AnimationDefinition.Builder.withLength(1.0F)
=======
                            rotation(0.0F, 1.0F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0833F, -0.97F, 0.0F, 0.0F, LINEAR),
                            rotation(2.0F, 1.0F, 0.0F, 0.0F, LINEAR)))
            .addAnimation(
                    "left_arm",
                    new AnimationChannel(AnimationChannel.Targets.POSITION, position(0.0F, 0.0F, 0.0F, 0.1F, LINEAR)))
            .addAnimation(
                    "right_arm",
                    new AnimationChannel(AnimationChannel.Targets.POSITION, position(0.0F, 0.0F, 0.0F, 0.1F, LINEAR)))
            .addAnimation(
                    "left_leg",
                    new AnimationChannel(AnimationChannel.Targets.POSITION, position(0.0F, 0.0F, 0.0F, -0.1F, LINEAR)))
            .addAnimation(
                    "right_leg",
                    new AnimationChannel(AnimationChannel.Targets.POSITION, position(0.0F, 0.0F, 0.0F, -0.1F, LINEAR)))
            .build();

    static final AnimationDefinition HIPPO_WALK = AnimationDefinition.Builder.withLength(1.0F)
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .looping()
            .addAnimation(
                    "trunk",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.25F, 0.0F, 0.0F, 2.0F, LINEAR),
                            rotation(0.75F, 0.0F, 0.0F, -2.0F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "trunk2",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.85F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.93F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.01F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.67F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.85F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, -2.85F, LINEAR),
                            rotation(0.4167F, 0.0F, 0.0F, 2.93F, LINEAR),
                            rotation(0.5833F, 0.0F, 0.0F, 2.01F, LINEAR),
                            rotation(0.875F, 0.0F, 0.0F, -2.67F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, -2.85F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "trunk3",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.18F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.99F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 1.83F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.81F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.18F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, -1.18F, LINEAR),
                            rotation(0.1667F, 0.0F, 0.0F, -1.99F, LINEAR),
                            rotation(0.5833F, 0.0F, 0.0F, 1.83F, LINEAR),
                            rotation(0.8333F, 0.0F, 0.0F, 0.81F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, -1.18F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "trunk4",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.35F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -3.98F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.63F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.95F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.24F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.35F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, -2.35F, LINEAR),
                            rotation(0.1667F, 0.0F, 0.0F, -3.98F, LINEAR),
                            rotation(0.3333F, 0.0F, 0.0F, -1.63F, LINEAR),
                            rotation(0.625F, 0.0F, 0.0F, 3.95F, LINEAR),
                            rotation(0.75F, 0.0F, 0.0F, 3.24F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, -2.35F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.5F, 0.0F, 0.0F, LINEAR),
                            rotation(0.25F, 0.0F, 0.0F, 2.0F, LINEAR),
                            rotation(0.75F, 0.0F, 0.0F, -2.0F, LINEAR),
                            rotation(1.0F, 0.5F, 0.0F, 0.0F, LINEAR)))
            .addAnimation(
                    "body",
                    new AnimationChannel(AnimationChannel.Targets.POSITION, position(0.0F, 0.0F, -0.5F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0833F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2083F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.25F, 20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2917F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4167F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5833F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.6667F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7083F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.75F, -20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7917F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.25F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.5F, 0.0F, 2.0F, 0.0F, LINEAR),
                            position(0.75F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0833F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2083F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.25F, -20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2917F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4167F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5833F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.6667F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7083F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.75F, 20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7917F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, 2.0F, 0.0F, LINEAR),
                            position(0.25F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.75F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(1.0F, 0.0F, 2.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0417F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0833F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4167F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4583F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5F, -20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5417F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5833F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.6667F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9583F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, 20.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.25F, 0.0F, 2.0F, 0.0F, LINEAR),
                            position(0.5F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, -20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0417F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0833F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4167F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4583F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5F, 20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5417F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5833F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.6667F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9583F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, -20.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.5F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.75F, 0.0F, 2.0F, 0.0F, LINEAR),
                            position(1.0F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "tail",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 2.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5F, -2.0F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, 2.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .build();

    public static final AnimationDefinition HIPPO_RUN = AnimationDefinition.Builder.withLength(1.0F)
=======
                            rotation(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.25F, 0.0F, 0.0F, -2.0F, LINEAR),
                            rotation(0.75F, 0.0F, 0.0F, 2.0F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, 0.0F, LINEAR)))
            .build();

    static final AnimationDefinition HIPPO_RUN = AnimationDefinition.Builder.withLength(1.0F)
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .looping()
            .addAnimation(
                    "tail2",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-9.4F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(10.07F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(14.94F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(15.91F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(15.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(14.62F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(9.4F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(-10.07F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(-14.94F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(-15.91F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(-15.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(-14.62F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(-9.4F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, -9.4F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2083F, 10.07F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2917F, 14.94F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, 15.91F, 0.0F, 0.0F, LINEAR),
                            rotation(0.375F, 15.8F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4167F, 14.62F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5F, 9.4F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7083F, -10.07F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7917F, -14.94F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, -15.91F, 0.0F, 0.0F, LINEAR),
                            rotation(0.875F, -15.8F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, -14.62F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, -9.4F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "tail",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(3.45F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(2.56F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(3.61F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(11.55F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(12.07F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(3.45F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 3.45F, 0.0F, 0.0F, LINEAR),
                            rotation(0.125F, 2.56F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2083F, 3.61F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5F, 11.55F, 0.0F, 0.0F, LINEAR),
                            rotation(0.6667F, 12.07F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, 3.45F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "root",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5139F,
                                    KeyframeAnimations.posVec(0.0F, 0.05F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.posVec(0.0F, 0.22F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.posVec(0.0F, -0.43F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5972F,
                                    KeyframeAnimations.posVec(0.0F, -0.41F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6389F,
                                    KeyframeAnimations.posVec(0.0F, 0.11F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.25F, 0.0F, 1.0F, 0.0F, LINEAR),
                            position(0.5139F, 0.0F, 0.05F, 0.0F, LINEAR),
                            position(0.5417F, 0.0F, 0.22F, 0.0F, LINEAR),
                            position(0.5833F, 0.0F, -0.43F, 0.0F, LINEAR),
                            position(0.5972F, 0.0F, -0.41F, 0.0F, LINEAR),
                            position(0.6389F, 0.0F, 0.11F, 0.0F, LINEAR),
                            position(0.6667F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-1.62F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-1.83F, 0.0F, 0.43F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(1.99F, 0.0F, -0.25F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(1.18F, 0.0F, -0.5F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(-1.62F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, -1.62F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, -1.83F, 0.0F, 0.43F, LINEAR),
                            rotation(0.5833F, 1.99F, 0.0F, -0.25F, LINEAR),
                            rotation(0.75F, 1.18F, 0.0F, -0.5F, LINEAR),
                            rotation(1.0F, -1.62F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.52F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.posVec(0.0F, -0.73F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.posVec(0.0F, -1.5F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.posVec(0.0F, -1.27F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.52F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, -0.52F, 0.0F, LINEAR),
                            position(0.2083F, 0.0F, -0.73F, 0.0F, LINEAR),
                            position(0.5417F, 0.0F, -1.5F, 0.0F, LINEAR),
                            position(0.7083F, 0.0F, -1.27F, 0.0F, LINEAR),
                            position(1.0F, 0.0F, -0.52F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(18.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(25.46F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(31.18F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(34.77F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(36.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(34.77F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(31.18F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(25.46F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(18.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(-18.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(-25.46F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-31.18F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(-34.77F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(-36.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(-34.77F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(-31.18F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(-25.46F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(-18.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0833F, 18.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.125F, 25.46F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, 31.18F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2083F, 34.77F, 0.0F, 0.0F, LINEAR),
                            rotation(0.25F, 36.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2917F, 34.77F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, 31.18F, 0.0F, 0.0F, LINEAR),
                            rotation(0.375F, 25.46F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4167F, 18.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5833F, -18.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.625F, -25.46F, 0.0F, 0.0F, LINEAR),
                            rotation(0.6667F, -31.18F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7083F, -34.77F, 0.0F, 0.0F, LINEAR),
                            rotation(0.75F, -36.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7917F, -34.77F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, -31.18F, 0.0F, 0.0F, LINEAR),
                            rotation(0.875F, -25.46F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, -18.0F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.posVec(0.0F, -0.33F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.1667F, 0.0F, -0.33F, 0.0F, LINEAR),
                            position(0.25F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(36.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(34.77F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(31.18F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(25.46F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(18.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(-18.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(-25.46F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(-31.18F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(-34.77F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-36.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(-34.77F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(-31.18F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(-25.46F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-18.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(18.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(25.46F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(31.18F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.degreeVec(34.77F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(36.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 36.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0417F, 34.77F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0833F, 31.18F, 0.0F, 0.0F, LINEAR),
                            rotation(0.125F, 25.46F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, 18.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, -18.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.375F, -25.46F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4167F, -31.18F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4583F, -34.77F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5F, -36.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5417F, -34.77F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5833F, -31.18F, 0.0F, 0.0F, LINEAR),
                            rotation(0.625F, -25.46F, 0.0F, 0.0F, LINEAR),
                            rotation(0.6667F, -18.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, 18.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.875F, 25.46F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, 31.18F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9583F, 34.77F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, 36.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, 2.0F, 0.0F, LINEAR),
                            position(0.25F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.75F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(1.0F, 0.0F, 2.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(29.12F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(22.66F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(5.63F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(-12.9F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(-21.16F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(-27.98F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(-32.89F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(-35.56F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(-35.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(-33.61F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-29.12F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(-22.66F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(-5.63F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(12.9F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(21.16F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(27.98F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(32.89F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(35.56F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(35.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.degreeVec(33.61F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(29.12F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 29.12F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0417F, 22.66F, 0.0F, 0.0F, LINEAR),
                            rotation(0.125F, 5.63F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2083F, -12.9F, 0.0F, 0.0F, LINEAR),
                            rotation(0.25F, -21.16F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2917F, -27.98F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, -32.89F, 0.0F, 0.0F, LINEAR),
                            rotation(0.375F, -35.56F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4167F, -35.8F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4583F, -33.61F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5F, -29.12F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5417F, -22.66F, 0.0F, 0.0F, LINEAR),
                            rotation(0.625F, -5.63F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7083F, 12.9F, 0.0F, 0.0F, LINEAR),
                            rotation(0.75F, 21.16F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7917F, 27.98F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, 32.89F, 0.0F, 0.0F, LINEAR),
                            rotation(0.875F, 35.56F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, 35.8F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9583F, 33.61F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, 29.12F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.25F, 0.0F, 1.0F, 0.0F, LINEAR),
                            position(0.5F, 0.0F, 1.0F, 0.0F, LINEAR),
                            position(0.6667F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-11.12F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(-19.61F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(-26.75F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(-32.08F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-35.21F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(-35.95F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(-34.24F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(-30.19F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(-24.09F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(-16.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(19.61F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(26.75F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(32.08F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(35.21F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(35.95F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(34.24F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(30.19F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(24.09F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(16.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(-11.12F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, -11.12F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0417F, -19.61F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0833F, -26.75F, 0.0F, 0.0F, LINEAR),
                            rotation(0.125F, -32.08F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, -35.21F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2083F, -35.95F, 0.0F, 0.0F, LINEAR),
                            rotation(0.25F, -34.24F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2917F, -30.19F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, -24.09F, 0.0F, 0.0F, LINEAR),
                            rotation(0.375F, -16.34F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5417F, 19.61F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5833F, 26.75F, 0.0F, 0.0F, LINEAR),
                            rotation(0.625F, 32.08F, 0.0F, 0.0F, LINEAR),
                            rotation(0.6667F, 35.21F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7083F, 35.95F, 0.0F, 0.0F, LINEAR),
                            rotation(0.75F, 34.24F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7917F, 30.19F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, 24.09F, 0.0F, 0.0F, LINEAR),
                            rotation(0.875F, 16.34F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, -11.12F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "legs",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.75F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.25F, 0.0F, 1.0F, 0.0F, LINEAR),
                            position(0.5F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.75F, 0.0F, 1.0F, 0.0F, LINEAR)))
            .addAnimation(
                    "legs",
                    new AnimationChannel(AnimationChannel.Targets.POSITION, position(0.0F, 0.0F, -0.75F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.31F, 0.0F, 0.31F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(0.84F, 0.0F, 0.84F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(-0.84F, 0.0F, -0.84F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.31F, 0.0F, 0.31F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.31F, 0.0F, 0.31F, LINEAR),
                            rotation(0.2917F, 0.84F, 0.0F, 0.84F, LINEAR),
                            rotation(0.7917F, -0.84F, 0.0F, -0.84F, LINEAR),
                            rotation(1.0F, 0.31F, 0.0F, 0.31F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.02F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.posVec(0.0F, -0.23F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.posVec(0.0F, -0.77F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.02F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .build();

    public static final AnimationDefinition HIPPO_SWIM = AnimationDefinition.Builder.withLength(1.0F)
=======
                            position(0.0F, 0.0F, -0.02F, 0.0F, LINEAR),
                            position(0.2083F, 0.0F, -0.23F, 0.0F, LINEAR),
                            position(0.5417F, 0.0F, -1.0F, 0.0F, LINEAR),
                            position(0.7083F, 0.0F, -0.77F, 0.0F, LINEAR),
                            position(1.0F, 0.0F, -0.02F, 0.0F, LINEAR)))
            .build();

    static final AnimationDefinition HIPPO_SWIM = AnimationDefinition.Builder.withLength(1.0F)
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .looping()
            .addAnimation(
                    "trunk",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.25F, 0.0F, 0.0F, 2.0F, LINEAR),
                            rotation(0.75F, 0.0F, 0.0F, -2.0F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "trunk2",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.85F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.93F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.01F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.67F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.85F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, -2.85F, LINEAR),
                            rotation(0.4167F, 0.0F, 0.0F, 2.93F, LINEAR),
                            rotation(0.5833F, 0.0F, 0.0F, 2.01F, LINEAR),
                            rotation(0.875F, 0.0F, 0.0F, -2.67F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, -2.85F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "trunk3",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.18F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.99F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 1.83F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.81F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.18F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, -1.18F, LINEAR),
                            rotation(0.1667F, 0.0F, 0.0F, -1.99F, LINEAR),
                            rotation(0.5833F, 0.0F, 0.0F, 1.83F, LINEAR),
                            rotation(0.8333F, 0.0F, 0.0F, 0.81F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, -1.18F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "trunk4",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.35F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -3.98F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.63F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.95F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.24F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.35F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, -2.35F, LINEAR),
                            rotation(0.1667F, 0.0F, 0.0F, -3.98F, LINEAR),
                            rotation(0.3333F, 0.0F, 0.0F, -1.63F, LINEAR),
                            rotation(0.625F, 0.0F, 0.0F, 3.95F, LINEAR),
                            rotation(0.75F, 0.0F, 0.0F, 3.24F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, -2.35F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "tail",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 2.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5F, -2.0F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, 2.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(-0.5F, 0.0F, 0.87F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-0.5F, 0.0F, -0.87F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 1.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, -0.5F, 0.0F, 0.87F, LINEAR),
                            rotation(0.6667F, -0.5F, 0.0F, -0.87F, LINEAR),
                            rotation(1.0F, 1.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, -0.5F, 0.0F, LINEAR),
                            position(0.25F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.75F, 0.0F, -1.0F, 0.0F, LINEAR),
                            position(1.0F, 0.0F, -0.5F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0833F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2083F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.25F, 20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2917F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4167F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5833F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.6667F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7083F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.75F, -20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7917F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.25F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.5F, 0.0F, 2.0F, 0.0F, LINEAR),
                            position(0.75F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0833F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2083F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.25F, -20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.2917F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4167F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5833F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.6667F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7083F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.75F, 20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.7917F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, 2.0F, 0.0F, LINEAR),
                            position(0.25F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.75F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(1.0F, 0.0F, 2.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0417F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0833F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4167F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4583F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5F, -20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5417F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5833F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.6667F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9583F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, 20.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "left_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.25F, 0.0F, 2.0F, 0.0F, LINEAR),
                            position(0.5F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(-17.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.degreeVec(-19.32F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, -20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0417F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0833F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.3333F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4167F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.4583F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5F, 20.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5417F, 19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5833F, 17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.6667F, 10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.8333F, -10.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, -17.32F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9583F, -19.32F, 0.0F, 0.0F, LINEAR),
                            rotation(1.0F, -20.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "right_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.5F, 0.0F, 0.0F, 0.0F, LINEAR),
                            position(0.75F, 0.0F, 2.0F, 0.0F, LINEAR),
                            position(1.0F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "root",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.48F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.posVec(0.0F, 0.45F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.posVec(0.0F, 0.42F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.posVec(0.0F, -0.49F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.48F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, -0.48F, 0.0F, LINEAR),
                            position(0.375F, 0.0F, 0.45F, 0.0F, LINEAR),
                            position(0.5417F, 0.0F, 0.42F, 0.0F, LINEAR),
                            position(0.9167F, 0.0F, -0.49F, 0.0F, LINEAR),
                            position(1.0F, 0.0F, -0.48F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-5.0F, 0.0F, 0.15F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(-5.0F, 0.0F, -0.48F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(-5.0F, 0.0F, 0.15F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, -5.0F, 0.0F, 0.15F, LINEAR),
                            rotation(0.75F, -5.0F, 0.0F, -0.48F, LINEAR),
                            rotation(1.0F, -5.0F, 0.0F, 0.15F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.74F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.posVec(0.0F, -0.25F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.74F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .build();

    public static final AnimationDefinition HIPPO_SWIM_IDLE = AnimationDefinition.Builder.withLength(2.0F)
=======
                            position(0.0F, 0.0F, -0.74F, 0.0F, LINEAR),
                            position(0.5417F, 0.0F, -0.25F, 0.0F, LINEAR),
                            position(1.0F, 0.0F, -0.74F, 0.0F, LINEAR)))
            .build();

    static final AnimationDefinition HIPPO_SWIM_IDLE = AnimationDefinition.Builder.withLength(2.0F)
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .looping()
            .addAnimation(
                    "trunk",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.25F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.75F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.25F, 0.0F, 0.0F, 2.0F, LINEAR),
                            rotation(0.75F, 0.0F, 0.0F, -2.0F, LINEAR),
                            rotation(1.25F, 0.0F, 0.0F, 2.0F, LINEAR),
                            rotation(1.75F, 0.0F, 0.0F, -2.0F, LINEAR),
                            rotation(2.0F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "trunk2",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.85F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.93F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.01F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.67F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0833F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.01F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.3333F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.23F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.4583F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.5833F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.01F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.8333F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.23F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.85F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, -2.85F, LINEAR),
                            rotation(0.4167F, 0.0F, 0.0F, 2.93F, LINEAR),
                            rotation(0.5833F, 0.0F, 0.0F, 2.01F, LINEAR),
                            rotation(0.875F, 0.0F, 0.0F, -2.67F, LINEAR),
                            rotation(1.0833F, 0.0F, 0.0F, -2.01F, LINEAR),
                            rotation(1.3333F, 0.0F, 0.0F, 2.23F, LINEAR),
                            rotation(1.4583F, 0.0F, 0.0F, 3.0F, LINEAR),
                            rotation(1.5833F, 0.0F, 0.0F, 2.01F, LINEAR),
                            rotation(1.8333F, 0.0F, 0.0F, -2.23F, LINEAR),
                            rotation(2.0F, 0.0F, 0.0F, -2.85F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "trunk3",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.18F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.99F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 1.83F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.81F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0833F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.83F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.3333F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -0.81F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.5833F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 1.83F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.8333F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.81F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.18F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, -1.18F, LINEAR),
                            rotation(0.1667F, 0.0F, 0.0F, -1.99F, LINEAR),
                            rotation(0.5833F, 0.0F, 0.0F, 1.83F, LINEAR),
                            rotation(0.8333F, 0.0F, 0.0F, 0.81F, LINEAR),
                            rotation(1.0833F, 0.0F, 0.0F, -1.83F, LINEAR),
                            rotation(1.3333F, 0.0F, 0.0F, -0.81F, LINEAR),
                            rotation(1.5833F, 0.0F, 0.0F, 1.83F, LINEAR),
                            rotation(1.8333F, 0.0F, 0.0F, 0.81F, LINEAR),
                            rotation(2.0F, 0.0F, 0.0F, -1.18F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "trunk4",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.35F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -3.98F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.63F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.95F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.24F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0833F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -3.65F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.25F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -3.24F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.5833F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.65F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.75F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.24F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.35F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 0.0F, 0.0F, -2.35F, LINEAR),
                            rotation(0.1667F, 0.0F, 0.0F, -3.98F, LINEAR),
                            rotation(0.3333F, 0.0F, 0.0F, -1.63F, LINEAR),
                            rotation(0.625F, 0.0F, 0.0F, 3.95F, LINEAR),
                            rotation(0.75F, 0.0F, 0.0F, 3.24F, LINEAR),
                            rotation(1.0833F, 0.0F, 0.0F, -3.65F, LINEAR),
                            rotation(1.25F, 0.0F, 0.0F, -3.24F, LINEAR),
                            rotation(1.5833F, 0.0F, 0.0F, 3.65F, LINEAR),
                            rotation(1.75F, 0.0F, 0.0F, 3.24F, LINEAR),
                            rotation(2.0F, 0.0F, 0.0F, -2.35F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "tail",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(1.73F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.1667F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.5F,
                                    KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.2F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 2.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.5F, -2.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.9167F, 1.73F, 0.0F, 0.0F, LINEAR),
                            rotation(1.1667F, 1.0F, 0.0F, 0.0F, LINEAR),
                            rotation(1.5F, -2.0F, 0.0F, 0.0F, LINEAR),
                            rotation(2.0F, 2.0F, 0.0F, 0.0F, LINEAR)))
            .addAnimation(
                    "body",
                    new AnimationChannel(AnimationChannel.Targets.ROTATION, rotation(0.0F, 0.2F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.posVec(0.0F, -0.41F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.posVec(0.0F, -0.6F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.3333F,
                                    KeyframeAnimations.posVec(0.0F, -0.41F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.7917F,
                                    KeyframeAnimations.posVec(0.0F, -0.6F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, -0.5F, 0.0F, LINEAR),
                            position(0.3333F, 0.0F, -0.41F, 0.0F, LINEAR),
                            position(0.7917F, 0.0F, -0.6F, 0.0F, LINEAR),
                            position(1.3333F, 0.0F, -0.41F, 0.0F, LINEAR),
                            position(1.7917F, 0.0F, -0.6F, 0.0F, LINEAR),
                            position(2.0F, 0.0F, -0.5F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "root",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.06F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0833F,
                                    KeyframeAnimations.posVec(0.0F, 0.04F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.06F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-2.63F, 0.0F, 0.08F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, -0.06F, 0.0F, LINEAR),
                            position(1.0833F, 0.0F, 0.04F, 0.0F, LINEAR),
                            position(2.0F, 0.0F, -0.06F, 0.0F, LINEAR)))
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION, rotation(0.0F, -2.63F, 0.0F, 0.08F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.08F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.posVec(0.0F, 0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.08F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .build();

    public static final AnimationDefinition HIPPO_BITE = AnimationDefinition.Builder.withLength(1.0F)
=======
                            position(0.0F, 0.0F, -0.08F, 0.0F, LINEAR),
                            position(0.875F, 0.0F, 0.1F, 0.0F, LINEAR),
                            position(2.0F, 0.0F, -0.08F, 0.0F, LINEAR)))
            .build();

    static final AnimationDefinition HIPPO_BITE = AnimationDefinition.Builder.withLength(1.0F)
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "botJaw",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(67.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(87.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, 67.5F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0417F, 87.5F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-22.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            rotation(0.0F, -22.5F, 0.0F, 0.0F, LINEAR),
                            rotation(0.0417F, -30.0F, 0.0F, 0.0F, LINEAR),
                            rotation(0.1667F, 0.0F, 0.0F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.posVec(0.0F, 2.0F, -1.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.posVec(0.0F, 0.43F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.posVec(0.0F, -1.29F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .build();

    public static final AnimationDefinition HIPPO_SLEEP = AnimationDefinition.Builder.withLength(8.0F)
=======
                            position(0.0F, 0.0F, 1.0F, 0.0F, LINEAR),
                            position(0.0417F, 0.0F, 2.0F, -1.0F, LINEAR),
                            position(0.0833F, 0.0F, 1.0F, 0.0F, LINEAR),
                            position(0.125F, 0.0F, 0.5F, 0.0F, LINEAR),
                            position(0.1667F, 0.0F, 0.43F, 0.0F, LINEAR),
                            position(0.2083F, 0.0F, -1.29F, 0.0F, LINEAR),
                            position(0.25F, 0.0F, -1.0F, 0.0F, LINEAR),
                            position(0.2917F, 0.0F, 0.0F, 0.0F, LINEAR)))
            .build();

    // These poses use the existing Java rig's neck joint.
    static final AnimationDefinition HIPPO_BABY_TRANSFORM = AnimationDefinition.Builder.withLength(0.0F)
            .addAnimation(
                    "neck",
                    new AnimationChannel(AnimationChannel.Targets.SCALE, scale(0.0F, 1.2F, 1.18F, 1.2F, LINEAR)))
            .build();

    static final AnimationDefinition HIPPO_LOOK_AT_TARGET = AnimationDefinition.Builder.withLength(0.0F)
            .addAnimation(
                    "neck",
                    new AnimationChannel(AnimationChannel.Targets.ROTATION, rotation(0.0F, 7.0F, 0.0F, 0.0F, LINEAR)))
            .build();

    static final AnimationDefinition HIPPO_SLEEP = AnimationDefinition.Builder.withLength(8.0F)
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .looping()
            .addAnimation(
                    "root",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -8.7F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.2083F,
                                    KeyframeAnimations.posVec(0.0F, -8.78F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    3.2083F,
                                    KeyframeAnimations.posVec(0.0F, -8.62F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    8.0F,
                                    KeyframeAnimations.posVec(0.0F, -8.7F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
=======
                            position(0.0F, 0.0F, -8.7F, 0.0F, LINEAR),
                            position(1.2083F, 0.0F, -8.78F, 0.0F, LINEAR),
                            position(3.2083F, 0.0F, -8.62F, 0.0F, LINEAR),
                            position(8.0F, 0.0F, -8.7F, 0.0F, LINEAR)))
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
            .addAnimation(
                    "root",
                    new AnimationChannel(
                            AnimationChannel.Targets.SCALE,
<<<<<<< HEAD
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.625F,
                                    KeyframeAnimations.scaleVec(1.0096F, 0.9713F, 1.0191F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    3.25F,
                                    KeyframeAnimations.scaleVec(1.0056F, 0.9833F, 1.0111F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    5.4167F,
                                    KeyframeAnimations.scaleVec(0.991F, 1.0269F, 0.9821F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    6.5F,
                                    KeyframeAnimations.scaleVec(0.9908F, 1.0277F, 0.9815F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    8.0F,
                                    KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "bone",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, -13.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "bone",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -4.3F, 1.5F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "left_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(90.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "left_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(5.3F, 3.0F, -2.4F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "right_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(87.8972F, -17.9887F, 0.6497F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "right_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(-4.6F, 3.8F, -2.7F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "left_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -80.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "left_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 3.6F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "right_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -86.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "right_leg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(-4.1F, 2.9F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .build();
=======
                            scale(0.0F, 1.0F, 1.0F, 1.0F, LINEAR),
                            scale(1.625F, 1.0096F, 0.9713F, 1.0191F, LINEAR),
                            scale(3.25F, 1.0056F, 0.9833F, 1.0111F, LINEAR),
                            scale(5.4167F, 0.991F, 1.0269F, 0.9821F, LINEAR),
                            scale(6.5F, 0.9908F, 1.0277F, 0.9815F, LINEAR),
                            scale(8.0F, 1.0F, 1.0F, 1.0F, LINEAR)))
            .addAnimation(
                    "bone",
                    new AnimationChannel(AnimationChannel.Targets.ROTATION, rotation(0.0F, 0.0F, -13.0F, 0.0F, LINEAR)))
            .addAnimation(
                    "bone",
                    new AnimationChannel(AnimationChannel.Targets.POSITION, position(0.0F, 0.0F, -4.3F, 1.5F, LINEAR)))
            .addAnimation(
                    "left_arm",
                    new AnimationChannel(AnimationChannel.Targets.ROTATION, rotation(0.0F, 90.0F, 0.0F, 0.0F, LINEAR)))
            .addAnimation(
                    "left_arm",
                    new AnimationChannel(AnimationChannel.Targets.POSITION, position(0.0F, 5.3F, 3.0F, -2.4F, LINEAR)))
            .addAnimation(
                    "right_arm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION, rotation(0.0F, 87.8972F, -17.9887F, 0.6497F, LINEAR)))
            .addAnimation(
                    "right_arm",
                    new AnimationChannel(AnimationChannel.Targets.POSITION, position(0.0F, -4.6F, 3.8F, -2.7F, LINEAR)))
            .addAnimation(
                    "left_leg",
                    new AnimationChannel(AnimationChannel.Targets.ROTATION, rotation(0.0F, 0.0F, 0.0F, -80.0F, LINEAR)))
            .addAnimation(
                    "left_leg",
                    new AnimationChannel(AnimationChannel.Targets.POSITION, position(0.0F, 0.0F, 3.6F, 0.0F, LINEAR)))
            .addAnimation(
                    "right_leg",
                    new AnimationChannel(AnimationChannel.Targets.ROTATION, rotation(0.0F, 0.0F, 0.0F, -86.0F, LINEAR)))
            .addAnimation(
                    "right_leg",
                    new AnimationChannel(AnimationChannel.Targets.POSITION, position(0.0F, -4.1F, 2.9F, 0.0F, LINEAR)))
            .build();

    private static Keyframe rotation(
            float time, float x, float y, float z, AnimationChannel.Interpolation interpolation) {
        return new Keyframe(time, KeyframeAnimations.degreeVec(x, y, z), interpolation);
    }

    private static Keyframe position(
            float time, float x, float y, float z, AnimationChannel.Interpolation interpolation) {
        return new Keyframe(time, KeyframeAnimations.posVec(x, y, z), interpolation);
    }

    private static Keyframe scale(float time, float x, float y, float z, AnimationChannel.Interpolation interpolation) {
        return new Keyframe(time, KeyframeAnimations.scaleVec(x, y, z), interpolation);
    }
>>>>>>> ef532311871fbbcbc26bc4228319efb8842f917a
}
