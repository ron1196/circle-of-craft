package io.github.ron1196.circleofcraft.client.model;

import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

final class ClipSampler {

    private ClipSampler() {}

    static void play(
            Map<String, ModelPart> bones,
            String bone,
            float time,
            float length,
            boolean loop,
            float blend,
            float[] rotT,
            float[] rotV,
            int[] rotE,
            float[] posT,
            float[] posV,
            int[] posE,
            float[] sclT,
            float[] sclV,
            int[] sclE) {
        ModelPart part = bones.get(bone);
        if (part == null || blend <= 0.0F) {
            return;
        }
        if (rotT != null) {
            part.xRot = Mth.lerp(blend, part.xRot, sample(time, length, loop, rotT, rotV, rotE, 0) * Mth.DEG_TO_RAD);
            part.yRot = Mth.lerp(blend, part.yRot, sample(time, length, loop, rotT, rotV, rotE, 1) * Mth.DEG_TO_RAD);
            part.zRot = Mth.lerp(blend, part.zRot, sample(time, length, loop, rotT, rotV, rotE, 2) * Mth.DEG_TO_RAD);
        }
        if (posT != null) {
            part.x += sample(time, length, loop, posT, posV, posE, 0) * blend;
            part.y -= sample(time, length, loop, posT, posV, posE, 1) * blend;
            part.z += sample(time, length, loop, posT, posV, posE, 2) * blend;
        }
        if (sclT != null) {
            part.xScale = Mth.lerp(blend, part.xScale, sample(time, length, loop, sclT, sclV, sclE, 0));
            part.yScale = Mth.lerp(blend, part.yScale, sample(time, length, loop, sclT, sclV, sclE, 1));
            part.zScale = Mth.lerp(blend, part.zScale, sample(time, length, loop, sclT, sclV, sclE, 2));
        }
    }

    static void addRotation(
            ModelPart part, float time, float length, float weight, float[] times, float[] values, int[] eases) {
        if (part == null || weight <= 0.0F || times == null) {
            return;
        }
        part.xRot += sample(time, length, true, times, values, eases, 0) * Mth.DEG_TO_RAD * weight;
        part.yRot += sample(time, length, true, times, values, eases, 1) * Mth.DEG_TO_RAD * weight;
        part.zRot += sample(time, length, true, times, values, eases, 2) * Mth.DEG_TO_RAD * weight;
    }

    static void addPosition(
            ModelPart part, float time, float length, float weight, float[] times, float[] values, int[] eases) {
        if (part == null || weight <= 0.0F || times == null) {
            return;
        }
        part.x += sample(time, length, true, times, values, eases, 0) * weight;
        part.y -= sample(time, length, true, times, values, eases, 1) * weight;
        part.z += sample(time, length, true, times, values, eases, 2) * weight;
    }

    private static float sample(
            float time, float length, boolean loop, float[] times, float[] values, int[] eases, int component) {
        int count = times.length;
        float current = values[component];
        if (count == 1) {
            return current;
        }
        float t = time;
        if (loop && length > 0.0F) {
            t = time % length;
            if (t < 0.0F) {
                t += length;
            }
        }
        int prev = -1;
        for (int i = 0; i < count; i++) {
            if (times[i] <= t) {
                prev = i;
            }
        }
        if (prev < 0) {
            return current;
        }
        float start = times[prev];
        float from = values[prev * 3 + component];
        float end;
        float to;
        int ease;
        if (prev + 1 < count) {
            end = times[prev + 1];
            to = values[(prev + 1) * 3 + component];
            ease = eases[prev + 1];
        } else if (loop) {
            end = times[0] + length;
            to = values[component];
            ease = eases[0];
        } else {
            return from;
        }
        if (end <= start) {
            return to;
        }
        float u = Mth.clamp((t - start) / (end - start), 0.0F, 1.0F);
        return from + (to - from) * applyEase(ease, u);
    }

    private static float applyEase(int ease, float u) {
        return switch (ease) {
            case 1 -> 1.0F - Mth.cos(u * Mth.HALF_PI);
            case 2 -> Mth.sin(u * Mth.HALF_PI);
            case 3 -> (1.0F - Mth.cos(Mth.PI * u)) * 0.5F;
            case 4 -> u * u;
            case 5 -> 1.0F - (1.0F - u) * (1.0F - u);
            case 6 -> u < 0.5F ? 2.0F * u * u : 1.0F - (float) Math.pow(-2.0F * u + 2.0F, 2.0) * 0.5F;
            case 7 -> u * u * u;
            case 8 -> 1.0F - (float) Math.pow(1.0F - u, 4.0);
            default -> u;
        };
    }
}
