package io.github.ron1196.circleofcraft.client.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TermiteQueenTrackingTest {

    @Test
    void frameRateIndependenceAndQueenIsolation() {
        double expectedYaw = Double.NaN;
        for (int hz : new int[] {20, 30, 60, 144}) {
            TermiteQueenTracking queenA = new TermiteQueenTracking();
            TermiteQueenTracking queenB = new TermiteQueenTracking();

            for (int i = 0; i <= hz / 2; i++) {
                double tick = i * 20.0 / hz;
                queenA.update(tick, 35, 22, false, false);
                double yawBeforeDuplicate = queenA.yaw(0);
                // Repeated timestamp must hold without advancing filters.
                queenA.update(tick, -35, -22, false, false);
                assertEquals(yawBeforeDuplicate, queenA.yaw(0), 1e-12);

                queenB.update(tick, -35, -22, false, false);
                assertEquals(-yawBeforeDuplicate, queenB.yaw(0), 1e-6);
                if (i == 1) {
                    assertTrue(queenA.feelerYaw() > 0, "Antennae should lead head on initial turn");
                }
            }

            if (!Double.isNaN(expectedYaw)) {
                assertEquals(expectedYaw, queenA.yaw(0), 1e-6, "Yaw should be frame-rate independent at " + hz + " Hz");
            }
            expectedYaw = queenA.yaw(0);
            assertTrue(expectedYaw > 17.0 && expectedYaw <= 19.5);
            assertTrue(queenA.pitch(0) > 12.0 && queenA.pitch(0) <= 18.0);
        }
    }

    @Test
    void respectsAngleLimitsAndRearFade() {
        TermiteQueenTracking tracking = new TermiteQueenTracking();
        for (int i = 0; i <= 40; i++) {
            tracking.update(i * 0.5, 85, 80, false, false);
        }
        assertTrue(Math.abs(tracking.yaw(10)) <= 19.5);
        assertTrue(tracking.pitch(10) <= 18.0 && tracking.pitch(10) >= -10.0);
        assertTrue(Math.abs(tracking.roll(2)) <= 3.6);
        assertTrue(Math.abs(tracking.feelerYaw()) <= 6.0);
        assertTrue(Math.abs(tracking.feelerPitch()) <= 4.0);

        TermiteQueenTracking downward = new TermiteQueenTracking();
        for (int i = 0; i <= 40; i++) {
            downward.update(i * 0.5, 0, -80, false, false);
        }
        assertTrue(downward.pitch(-5) >= -10.0 && downward.pitch(-5) < -5.0);

        // Target behind the queen (>= 132 deg) must fade back to neutral.
        for (int i = 1; i <= 30; i++) {
            tracking.update(20 + i, 181, 30, false, false);
        }
        assertTrue(Math.abs(tracking.yaw(0)) < 1e-5, "Rear target should return head to neutral");
    }

    @Test
    void actionCrossfadeReleasesWithinOnePointFiveTicksAndClearsOnGap() {
        TermiteQueenTracking tracking = new TermiteQueenTracking();
        for (int i = 0; i <= 30; i++) {
            tracking.update(i * 0.5, 35, 22, false, false);
        }
        double focusedYaw = tracking.yaw(0);
        assertTrue(focusedYaw > 17.0);

        // Blending into an action eases out over <= 1.5 ticks.
        tracking.update(15.5, 35, 22, true, true);
        tracking.update(16.0, 35, 22, true, true);
        double midBlendYaw = tracking.yaw(0);
        assertTrue(midBlendYaw > 0 && midBlendYaw < focusedYaw);

        // Active non-blending action leaves authored poses untouched.
        tracking.update(17.5, 35, 22, true, false);
        assertEquals(5.0, tracking.yaw(5.0), 1e-12);
        assertEquals(-15.0, tracking.pitch(-15.0), 1e-12);
        assertEquals(12.0, tracking.roll(12.0), 1e-12);
        assertEquals(0.0, tracking.feelerYaw(), 1e-12);
        assertEquals(0.0, tracking.feelerPitch(), 1e-12);

        // Resuming free state re-engages tracking; gap > 5 ticks resets cleanly.
        tracking.update(18.0, -30, -45, false, false);
        assertTrue(tracking.yaw(0) < 0);
        tracking.update(28.0, 10, 20, false, false);
        assertEquals(0.0, tracking.yaw(0), 1e-12);
    }
}
