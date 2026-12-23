package io.github.ron1196.circleofcraft.client.model;

/** Client-only neck motion. Input and output angles use GeckoLib's signs, in degrees. */
final class TermiteQueenTracking {
    private static final double FEELER_TIME = 0.036;
    private static final double HEAD_TIME = 0.073;

    private static final class Axis {
        double feeler, head;

        // Exact solution of two coupled low-pass filters for a constant input over dt.
        void follow(double aim, double dt) {
            if (dt == 0) return;
            double a = Math.exp(-dt / FEELER_TIME);
            double b = Math.exp(-dt / HEAD_TIME);
            head = aim
                    + (head - aim) * b
                    + (feeler - aim) * FEELER_TIME / (HEAD_TIME - FEELER_TIME) * (b - a);
            feeler = aim + (feeler - aim) * a;
        }
    }

    private final Axis horizontal = new Axis();
    private final Axis vertical = new Axis();
    private double lastTick = Double.NaN;
    private double releaseStart = Double.NaN;
    private double weight;

    void update(double tick, double yaw, double pitch, boolean action, boolean blending) {
        double elapsed = tick - lastTick;
        lastTick = tick;
        if (!(elapsed >= 0 && elapsed <= 5)) {
            horizontal.feeler = horizontal.head = vertical.feeler = vertical.head = 0;
            weight = elapsed = 0;
            releaseStart = Double.NaN;
        }
        if (action) {
            // Residual look may ease out during the controller crossfade only.
            if (Double.isNaN(releaseStart)) releaseStart = tick;
            weight = blending ? Math.min(weight, Math.max(0, 1 - (tick - releaseStart) / 1.5)) : 0;
            if (weight == 0) horizontal.feeler = horizontal.head = vertical.feeler = vertical.head = 0;
            return;
        }
        releaseStart = Double.NaN;
        weight = Math.min(1, weight + elapsed / 2);
        // Let the body take over when the target passes behind the queen.
        yaw = Math.IEEEremainder(yaw, 360);
        double visibility = clamp((132 - Math.abs(yaw)) / 42, 0, 1);
        horizontal.follow(visibility * 19.5 * Math.tanh(yaw / 21), elapsed / 20);
        vertical.follow(
                visibility * (pitch > 0 ? 16 : 9) * Math.tanh(pitch / (pitch > 0 ? 17 : 11)), elapsed / 20);
    }

    private double focus() {
        double amount = Math.min(1, Math.hypot(horizontal.head, vertical.head) / 12);
        return amount * amount * (3 - 2 * amount);
    }

    // Reduce the authored search while focused, retaining small breathing movements.
    double yaw(double base) {
        double tracked = base * (1 - 0.82 * focus()) + horizontal.head;
        return base + weight * (clamp(tracked, -19.5, 19.5) - base);
    }

    double pitch(double base) {
        double tracked = base * (1 - 0.50 * focus()) + vertical.head;
        return base + weight * (clamp(tracked, -10, 18) - base);
    }

    double roll(double base) {
        double bank = 0.09 * (horizontal.feeler - horizontal.head) + 0.055 * horizontal.head;
        return base + weight * (clamp(base + bank, -3.6, 3.6) - base);
    }

    double feelerYaw() {
        return weight * clamp(0.68 * (horizontal.feeler - horizontal.head), -6, 6);
    }

    double feelerPitch() {
        return weight * clamp(0.65 * (vertical.feeler - vertical.head), -4, 4);
    }

    private static double clamp(double value, double low, double high) {
        return Math.max(low, Math.min(high, value));
    }
}
