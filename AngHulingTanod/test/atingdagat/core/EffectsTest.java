package atingdagat.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.awt.Color;
import org.junit.Test;

/** Popups, explosions, shots and the screen shake appear, last a while, and go away on their own. */
public class EffectsTest {

    private static void run(Effects fx, int frames) {
        for (int i = 0; i < frames; i++) {
            fx.update();
            fx.updateTracers();
        }
    }

    @Test
    public void aPopupFadesAway() {
        Effects fx = new Effects();
        fx.popup(10, 10, "+1", Color.WHITE);
        assertEquals(1, fx.getPopups().size());
        run(fx, 60 * 10);
        assertEquals(0, fx.getPopups().size());
    }

    @Test
    public void anExplosionFinishes() {
        Effects fx = new Effects();
        fx.explode(50, 50);
        assertEquals(1, fx.getExplosions().size());
        run(fx, 60 * 10);
        assertEquals(0, fx.getExplosions().size());
    }

    @Test
    public void theGunshotLineLastsSixFrames() {
        Effects fx = new Effects();
        fx.gunshot(100, 80);
        assertEquals(6, fx.getShotTimer());
        assertEquals(100, fx.getShotX(), 0);
        assertEquals(80, fx.getShotY(), 0);
        run(fx, 6);
        assertEquals(0, fx.getShotTimer());
    }

    @Test
    public void aTracerLastsEightFrames() {
        Effects fx = new Effects();
        fx.tracer(0, 0, 30, 40);
        fx.updateTracers();
        assertEquals("still there after 1 frame", 1, fx.getTracers().size());
        for (int i = 0; i < 7; i++) {
            fx.updateTracers();
        }
        assertEquals("gone after 8 frames", 0, fx.getTracers().size());
    }

    @Test
    public void noShakeMeansNoOffset() {
        Effects fx = new Effects();
        double[] offset = fx.getShakeOffset();
        assertEquals(0, offset[0], 0);
        assertEquals(0, offset[1], 0);
    }

    @Test
    public void aShakeStaysInsideItsPowerAndEnds() {
        Effects fx = new Effects();
        fx.shake(4, 10);
        for (int i = 0; i < 10; i++) {
            double[] offset = fx.getShakeOffset();
            assertTrue(Math.abs(offset[0]) <= 4 && Math.abs(offset[1]) <= 4);
            fx.update();
        }
        double[] after = fx.getShakeOffset();
        assertEquals(0, after[0], 0);
        assertEquals(0, after[1], 0);
    }

    @Test
    public void aSmallShakeDoesNotCutABigOneShort() {
        Effects fx = new Effects();
        fx.shake(5, 20);
        fx.shake(1, 2);   // weaker: ignored
        run(fx, 5);
        boolean moved = false;
        for (int i = 0; i < 20; i++) {
            double[] o = fx.getShakeOffset();
            if (o[0] != 0 || o[1] != 0) {
                moved = true;
            }
        }
        assertTrue("the big shake is still going after the small one would have ended", moved);
    }

    @Test
    public void theListsHandedToTheRendererAreReadOnly() {
        Effects fx = new Effects();
        fx.popup(1, 1, "x", Color.WHITE);
        try {
            fx.getPopups().clear();
            fail("getPopups() should be read-only");
        } catch (UnsupportedOperationException expected) {
            // good
        }
        assertEquals(1, fx.popupList().size());
    }
}
