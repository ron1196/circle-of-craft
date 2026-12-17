package io.github.ron1196.circleofcraft.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Tail swish from the gemsbok and wildebeest, played over the shared herd gait. */
final class HerdTails {

    private static final int[] LINEAR = {0, 0, 0, 0, 0, 0, 0, 0};
    private static final int EASE_IN_SINE = 1;
    private static final int EASE_OUT_SINE = 2;
    private static final int EASE_IN_OUT_SINE = 3;
    private static final int EASE_IN_OUT_QUAD = 6;

    private static final float[] GEMSBOK_IDLE_TAIL_T = {0.0F, 1.25F, 1.5F, 1.6667F, 1.8333F, 2.0F, 2.0833F, 2.5F};
    private static final float[] GEMSBOK_IDLE_TAIL_V = {
        -80.0F, 0.0F, 0.0F,
        -75.0F, 0.0F, 0.0F,
        -77.62039F, 8.53726F, -34.0724F,
        -71.26261F, 12.2403F, -54.06134F,
        -41.72038F, -13.34824F, 51.38919F,
        -28.40127F, -4.15063F, 14.54852F,
        -80.43021F, 0.95388F, -2.2026F,
        -80.0F, 0.0F, 0.0F
    };
    private static final float[] GEMSBOK_IDLE_TIP_T = {0.0F, 1.25F, 1.5F, 1.75F, 2.0F, 2.0833F, 2.5F};
    private static final float[] GEMSBOK_IDLE_TIP_V = {
        0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -17.5F, -27.5F, 0.0F, -10.0F, 55.0F, 0.0F, 0.0F, -60.0F, 0.0F, 0.0F, -15.0F,
        0.0F, 0.0F, 0.0F, 0.0F
    };
    private static final float[] GEMSBOK_WALK_T = {0.0F, 0.5F, 1.0F};
    private static final float[] GEMSBOK_WALK_TAIL_V = {
        -62.58385F, 1.29876F, -7.38733F, -62.53729F, -0.86717F, 4.92442F, -62.58385F, 1.29876F, -7.38733F
    };
    private static final float[] GEMSBOK_WALK_TIP_V = {0.0F, -7.5F, 0.0F, 0.0F, 5.0F, 0.0F, 0.0F, -7.5F, 0.0F};

    private static final float[] WILDEBEEST_IDLE_ROT_T = {1.0F, 1.25F, 1.5833F, 1.75F};
    private static final float[] WILDEBEEST_IDLE_ROT_V = {
        0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -20.0F, 0.0F, 0.0F, 17.5F, 0.0F, 0.0F, 0.0F
    };
    private static final int[] WILDEBEEST_IDLE_ROT_E = {0, EASE_IN_OUT_SINE, EASE_IN_OUT_SINE, EASE_IN_OUT_QUAD};
    private static final float[] WILDEBEEST_IDLE_POS_T = {0.0F, 1.0F, 2.0F, 3.0F, 4.0F};
    private static final float[] WILDEBEEST_IDLE_POS_V = {
        0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.55F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.55F, 0.0F, 0.0F, 0.0F
    };
    private static final float[] WILDEBEEST_WALK_T = {0.0F, 0.25F, 0.75F, 1.0F};
    private static final float[] WILDEBEEST_WALK_V = {
        0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -12.0F, 0.0F, 0.0F, 12.0F, 0.0F, 0.0F, 0.0F
    };
    private static final int[] WILDEBEEST_WALK_E = {0, EASE_OUT_SINE, EASE_IN_OUT_SINE, EASE_IN_SINE};

    private HerdTails() {}

    static void gemsbok(ModelPart tail, ModelPart tip, float seconds, float idle, float moving) {
        clear(tail);
        clear(tip);
        ClipSampler.addRotation(tail, seconds, 2.5F, idle, GEMSBOK_IDLE_TAIL_T, GEMSBOK_IDLE_TAIL_V, LINEAR);
        ClipSampler.addRotation(tip, seconds, 2.5F, idle, GEMSBOK_IDLE_TIP_T, GEMSBOK_IDLE_TIP_V, LINEAR);
        ClipSampler.addRotation(tail, seconds, 1.0F, moving, GEMSBOK_WALK_T, GEMSBOK_WALK_TAIL_V, LINEAR);
        ClipSampler.addRotation(tip, seconds, 1.0F, moving, GEMSBOK_WALK_T, GEMSBOK_WALK_TIP_V, LINEAR);
    }

    static void wildebeest(ModelPart tail, float seconds, float idle, float moving) {
        clear(tail);
        ClipSampler.addRotation(
                tail, seconds, 4.0F, idle, WILDEBEEST_IDLE_ROT_T, WILDEBEEST_IDLE_ROT_V, WILDEBEEST_IDLE_ROT_E);
        ClipSampler.addPosition(tail, seconds, 4.0F, idle, WILDEBEEST_IDLE_POS_T, WILDEBEEST_IDLE_POS_V, LINEAR);
        ClipSampler.addRotation(tail, seconds, 1.0F, moving, WILDEBEEST_WALK_T, WILDEBEEST_WALK_V, WILDEBEEST_WALK_E);
    }

    private static void clear(ModelPart part) {
        part.xRot = 0.0F;
        part.yRot = 0.0F;
        part.zRot = 0.0F;
    }
}
