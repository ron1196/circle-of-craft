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

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;

public class WarthogAnimation {
    public static final AnimationDefinition WARTHOG_IDLE = AnimationDefinition.Builder.withLength(2.0F)
            .looping()
            .addAnimation(
                    "leftEar",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(1.62F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(1.83F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.1667F,
                                    KeyframeAnimations.degreeVec(-1.99F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.4583F,
                                    KeyframeAnimations.degreeVec(-1.38F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(1.62F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "rightEar",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(1.62F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(1.83F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.1667F,
                                    KeyframeAnimations.degreeVec(-1.99F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.4583F,
                                    KeyframeAnimations.degreeVec(-1.38F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    2.0F,
                                    KeyframeAnimations.degreeVec(1.62F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .build();

    public static final AnimationDefinition WARTHOG_WALK = AnimationDefinition.Builder.withLength(1.0F)
            .looping()
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "leftArm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(9.27F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(16.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(22.29F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(26.73F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(29.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(29.96F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(28.53F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(25.16F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(20.07F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(6.24F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(-16.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(-22.29F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(-26.73F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-29.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(-29.96F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(-28.53F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(-25.16F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(-20.07F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(-6.24F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(9.27F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "leftArm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.posVec(-0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.posVec(-0.25F, 1.31F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.posVec(-0.25F, 1.83F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.posVec(-0.25F, 1.83F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.posVec(-0.25F, 0.9F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.posVec(-0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "rightArm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-9.27F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(-16.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(-22.29F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(-26.73F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-29.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(-29.96F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(-28.53F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(-25.16F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(-20.07F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(-6.24F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(16.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(22.29F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(26.73F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(29.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(29.96F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(28.53F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(25.16F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(20.07F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(6.24F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(-9.27F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "rightArm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.25F, 1.63F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.posVec(0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.posVec(0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.posVec(0.25F, 1.31F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.posVec(0.25F, 1.83F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.posVec(0.25F, 1.83F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(0.25F, 1.63F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "leftLeg",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-28.53F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(-25.16F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(-20.07F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-6.24F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(16.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(22.29F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(26.73F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(29.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(29.96F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(28.53F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(25.16F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(20.07F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(6.24F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(-16.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(-22.29F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(-26.73F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(-29.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.degreeVec(-29.96F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(-28.53F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "leftLeg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(-0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.posVec(-0.25F, 1.31F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.posVec(-0.25F, 1.83F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.posVec(-0.25F, 1.83F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.posVec(-0.25F, 1.31F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(-0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "rightLeg",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(28.53F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(25.16F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(20.07F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(6.24F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(-16.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(-22.29F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(-26.73F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(-29.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(-29.96F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-28.53F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(-25.16F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(-20.07F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-6.24F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(16.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(22.29F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(26.73F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(29.34F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.degreeVec(29.96F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(28.53F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "rightLeg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.posVec(0.25F, 1.31F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.posVec(0.25F, 1.83F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.posVec(0.25F, 1.83F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.posVec(0.25F, 0.9F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "tail",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-7.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-11.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(-7.5F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "rightEar",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(5.0F, 0.0F, 5.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(2.5F, 0.0F, 2.5F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(-4.33F, 0.0F, -4.33F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(-4.83F, 0.0F, -4.83F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-2.5F, 0.0F, -2.5F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(4.33F, 0.0F, 4.33F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(5.0F, 0.0F, 5.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "leftEar",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(4.05F, 0.0F, 4.05F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(4.94F, 0.0F, 4.94F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(3.89F, 0.0F, 3.89F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-4.05F, 0.0F, -4.05F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(-4.94F, 0.0F, -4.94F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(-2.94F, 0.0F, -2.94F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(4.05F, 0.0F, 4.05F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .build();

    public static final AnimationDefinition WARTHOG_RUN = AnimationDefinition.Builder.withLength(1.0F)
            .looping()
            .addAnimation(
                    "body",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(2.0F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(1.73F, 0.0F, -1.93F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(1.0F, 0.0F, -1.73F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(-2.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(2.0F, 0.0F, 2.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "leftArm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(13.91F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(24.51F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(33.44F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(40.1F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(44.02F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(44.94F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(42.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(37.74F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(30.11F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(20.43F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-13.91F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(-24.51F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(-33.44F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(-40.1F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-44.02F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(-44.94F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(-42.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(-37.74F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(-30.11F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(-20.43F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(13.91F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "leftArm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.posVec(-0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.posVec(-0.25F, 2.02F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.posVec(-0.25F, 2.8F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.posVec(-0.25F, 2.9F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(-0.25F, 2.5F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.posVec(-0.25F, 1.4F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.posVec(-0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "rightArm",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-13.91F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(-24.51F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(-33.44F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(-40.1F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-44.02F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(-44.94F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(-42.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(-37.74F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(-30.11F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(-20.43F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(13.91F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(24.51F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(33.44F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(40.1F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(44.02F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(44.94F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(42.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(37.74F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(30.11F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(20.43F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(-13.91F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "rightArm",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.25F, 2.5F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.posVec(0.25F, 1.4F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.posVec(0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.posVec(0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.posVec(0.25F, 2.02F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.posVec(0.25F, 2.8F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.posVec(0.25F, 2.9F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.posVec(0.25F, 2.8F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(0.25F, 2.5F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "leftLeg",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(-42.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(-37.74F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(-30.11F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(-20.43F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(13.91F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(24.51F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(33.44F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(40.1F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(44.02F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(44.94F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(42.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(37.74F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(30.11F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(20.43F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(-13.91F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(-24.51F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(-33.44F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(-40.1F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(-44.02F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.degreeVec(-44.94F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(-42.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "leftLeg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(-0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.posVec(-0.25F, 2.02F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.posVec(-0.25F, 2.8F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.posVec(-0.25F, 2.9F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.posVec(-0.25F, 2.5F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.posVec(-0.25F, 1.4F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.posVec(-0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "rightLeg",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(42.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0417F,
                                    KeyframeAnimations.degreeVec(37.74F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(30.11F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(20.43F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(-13.91F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(-24.51F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(-33.44F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(-40.1F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(-44.02F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(-44.94F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.degreeVec(-42.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(-37.74F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(-30.11F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(-20.43F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(13.91F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(24.51F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(33.44F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(40.1F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(44.02F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.degreeVec(44.94F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(42.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "rightLeg",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.posVec(0.25F, 2.02F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.posVec(0.25F, 2.8F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.25F, 2.9F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.posVec(0.25F, 2.8F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.posVec(0.25F, 2.02F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5F,
                                    KeyframeAnimations.posVec(0.25F, -0.1F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "skullRot",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.5F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-0.87F, 0.0F, -0.25F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(0.87F, 0.0F, 0.25F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-0.87F, 0.0F, -0.25F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(0.87F, 0.0F, 0.25F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.5F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "tail",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(19.94F, 0.0F, 4.94F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(26.89F, 0.0F, -3.33F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(30.65F, 0.0F, -10.71F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(30.98F, 0.0F, -13.42F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(30.22F, 0.0F, -15.22F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(28.42F, 0.0F, -15.98F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(25.71F, 0.0F, -15.65F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(18.33F, 0.0F, -11.89F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(6.29F, 0.0F, -0.84F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(0.74F, 0.0F, 7.26F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-0.65F, 0.0F, 10.71F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(-0.98F, 0.0F, 13.42F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.75F,
                                    KeyframeAnimations.degreeVec(-0.22F, 0.0F, 15.22F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(1.58F, 0.0F, 15.98F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(4.29F, 0.0F, 15.65F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(11.67F, 0.0F, 11.89F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(19.94F, 0.0F, 4.94F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "rightEar",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(2.16F, 0.0F, 2.16F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(-4.68F, 0.0F, -4.68F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(-6.66F, 0.0F, -6.66F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-6.85F, 0.0F, -6.85F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(-5.2F, 0.0F, -5.2F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(4.68F, 0.0F, 4.68F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(6.66F, 0.0F, 6.66F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(6.85F, 0.0F, 6.85F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(5.2F, 0.0F, 5.2F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(-4.68F, 0.0F, -4.68F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(-6.66F, 0.0F, -6.66F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-6.85F, 0.0F, -6.85F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(-5.2F, 0.0F, -5.2F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(4.68F, 0.0F, 4.68F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(6.66F, 0.0F, 6.66F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(6.85F, 0.0F, 6.85F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.degreeVec(5.2F, 0.0F, 5.2F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(2.16F, 0.0F, 2.16F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "leftEar",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(2.16F, 0.0F, 2.16F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(-4.68F, 0.0F, -4.68F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.125F,
                                    KeyframeAnimations.degreeVec(-6.66F, 0.0F, -6.66F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-6.85F, 0.0F, -6.85F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2083F,
                                    KeyframeAnimations.degreeVec(-5.2F, 0.0F, -5.2F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(4.68F, 0.0F, 4.68F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.375F,
                                    KeyframeAnimations.degreeVec(6.66F, 0.0F, 6.66F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(6.85F, 0.0F, 6.85F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4583F,
                                    KeyframeAnimations.degreeVec(5.2F, 0.0F, 5.2F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5833F,
                                    KeyframeAnimations.degreeVec(-4.68F, 0.0F, -4.68F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.625F,
                                    KeyframeAnimations.degreeVec(-6.66F, 0.0F, -6.66F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-6.85F, 0.0F, -6.85F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7083F,
                                    KeyframeAnimations.degreeVec(-5.2F, 0.0F, -5.2F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.8333F,
                                    KeyframeAnimations.degreeVec(4.68F, 0.0F, 4.68F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.875F,
                                    KeyframeAnimations.degreeVec(6.66F, 0.0F, 6.66F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(6.85F, 0.0F, 6.85F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9583F,
                                    KeyframeAnimations.degreeVec(5.2F, 0.0F, 5.2F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(2.16F, 0.0F, 2.16F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(1.62F, 0.0F, -2.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-1.83F, 0.0F, -1.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.2917F,
                                    KeyframeAnimations.degreeVec(-0.81F, 0.0F, 0.52F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.4167F,
                                    KeyframeAnimations.degreeVec(1.83F, 0.0F, 1.73F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.5417F,
                                    KeyframeAnimations.degreeVec(0.81F, 0.0F, 1.93F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.6667F,
                                    KeyframeAnimations.degreeVec(-1.83F, 0.0F, 1.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.7917F,
                                    KeyframeAnimations.degreeVec(-0.81F, 0.0F, -0.52F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.9167F,
                                    KeyframeAnimations.degreeVec(1.83F, 0.0F, -1.73F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    1.0F,
                                    KeyframeAnimations.degreeVec(1.62F, 0.0F, -2.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, -0.04F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .build();

    public static final AnimationDefinition WARTHOG_ATTACK = AnimationDefinition.Builder.withLength(0.3333F)
            .addAnimation(
                    "skullRot",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(45.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-28.28F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.degreeVec(-30.8F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.LINEAR)))
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.ROTATION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.degreeVec(-90.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.3333F,
                                    KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation(
                    "neck",
                    new AnimationChannel(
                            AnimationChannel.Targets.POSITION,
                            new Keyframe(
                                    0.0F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.0833F,
                                    KeyframeAnimations.posVec(0.0F, -1.3927F, 0.2456F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.1667F,
                                    KeyframeAnimations.posVec(0.0F, 2.8284F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM),
                            new Keyframe(
                                    0.25F,
                                    KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F),
                                    AnimationChannel.Interpolations.CATMULLROM)))
            .build();
}
