package io.github.ron1196.circleofcraft.client.model;

final class HyenaAnimation {

    static final float[] IDLE_BOB_TIME = {0.0F, 1.75F, 3.75F};
    static final float[] IDLE_BOB = {0.0F, 0.25F, 0.0F};

    static final float[] WALK_LEG4_TIME = {0.0F, 0.5833F, 1.25F};
    static final float[] WALK_LEG4 = {25.0F, -25.0F, 25.0F};
    static final float[] WALK_LEG4_POS_TIME = {0.0F, 0.25F, 0.5833F};
    static final float[] WALK_LEG4_POS = {0.0F, 0.5F, 0.0F};

    static final float[] WALK_LEG3_TIME = {0.0F, 0.5833F, 1.25F};
    static final float[] WALK_LEG3 = {-25.0F, 25.0F, -25.0F};
    static final float[] WALK_LEG3_POS_TIME = {0.5833F, 0.9167F, 1.25F};
    static final float[] WALK_LEG3_POS = {0.0F, 0.5F, 0.0F};

    static final float[] WALK_LEG1_TIME = {0.0F, 0.5833F, 1.25F};
    static final float[] WALK_LEG1 = {-25.0F, 30.0F, -25.0F};

    static final float[] WALK_TAIL_TIME = {0.0F, 0.25F, 0.5833F, 0.9167F, 1.25F};
    static final float[] WALK_TAIL = {0.0F, 7.5F, 0.0F, -5.0F, 0.0F};

    static final float[] WALK_BODY_TIME = {0.0F, 0.25F, 0.5833F, 0.875F, 1.25F};
    static final float[] WALK_BODY_ROLL = {0.0F, 2.5F, 0.0F, -2.5F, 0.0F};
    static final float[] WALK_BODY_POS_TIME = {0.0F, 0.25F, 0.5833F, 0.875F, 1.25F};
    static final float[] WALK_BODY_POS = {0.0F, 0.25F, 0.0F, 0.25F, 0.0F};

    static final float[] RUN_TIME = {0.0F, 0.12F, 0.24F, 0.36F, 0.48F};
    static final float[] RUN_BODY = {0.0F, 2.5F, 11.25F, 3.75F, 0.0F};
    static final float[] RUN_BODY_Y = {0.0F, -0.35F, 0.0F, 1.0F, 0.0F};
    static final float[] RUN_TAIL = {0.0F, -12.5F, -15.0F, -2.5F, 0.0F};
    static final float[] RUN_NECK = {0.0F, 5.0F, -8.75F, -3.75F, 0.0F};
    static final float[] RUN_HEAD = {0.0F, -5.0F, -7.5F, -5.0F, 0.0F};
    static final float[] RUN_LEG1_TIME = {0.0F, 0.12F, 0.24F, 0.48F};
    static final float[] RUN_LEG1 = {-32.5F, -10.0F, 32.5F, -32.5F};
    static final float[] RUN_LEG1_Y = {0.45F, 0.15F, 0.08F, 0.7F, 0.0F};
    static final float[] RUN_LEG2 = {-16.0F, -34.0F, 1.0F, 30.0F, -16.0F};
    static final float[] RUN_LEG2_Y = {0.25F, 0.3F, 0.0F, 0.9F, 0.25F};
    static final float[] RUN_LEG3 = {1.5F, 44.0F, 31.0F, -24.0F, 1.5F};
    static final float[] RUN_LEG4 = {-19.5F, 6.5F, 51.0F, -6.0F, -19.5F};
    static final float[] RUN_HIND_POS_TIME = {0.0F, 0.36F, 0.48F};
    static final float[] RUN_HIND_Y = {0.0F, 0.55F, 0.0F};

    private HyenaAnimation() {}

    static float sample(float time, float length, float[] times, float[] values) {
        float t = time % length;
        if (t < 0.0F) {
            t += length;
        }
        if (t <= times[0]) {
            return values[0];
        }
        for (int i = 0; i < times.length - 1; i++) {
            if (t <= times[i + 1]) {
                float span = times[i + 1] - times[i];
                float u = span == 0.0F ? 0.0F : (t - times[i]) / span;
                return values[i] + (values[i + 1] - values[i]) * u;
            }
        }
        return values[values.length - 1];
    }
}
