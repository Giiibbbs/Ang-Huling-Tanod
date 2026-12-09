package atingdagat.entities;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** angleDiff: the shortest turn from one angle to another, in radians. */
public class BeamTest {

    private static final double EPS = 1e-9;

    @Test
    public void aSmallDifferenceIsUnchanged() {
        assertEquals(0.5, Beam.angleDiff(1.0, 0.5), EPS);
        assertEquals(-0.5, Beam.angleDiff(0.5, 1.0), EPS);
    }

    @Test
    public void itTurnsTheShortWayAcrossZero() {
        // From 350 degrees to 10 degrees is a 20 degree turn, not 340.
        double a = Math.toRadians(10);
        double b = Math.toRadians(350);
        assertEquals(Math.toRadians(20), Beam.angleDiff(a, b), EPS);
        assertEquals(Math.toRadians(-20), Beam.angleDiff(b, a), EPS);
    }

    @Test
    public void theAnswerIsAlwaysBetweenMinusPiAndPi() {
        for (double a = -20; a <= 20; a += 0.37) {
            for (double b = -20; b <= 20; b += 0.53) {
                double d = Beam.angleDiff(a, b);
                assertEquals(true, d >= -Math.PI && d <= Math.PI);
            }
        }
    }
}
