package atingdagat.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Random;
import org.junit.Test;

/**
 * The fixed timestep. Each test hands the clock made-up times, as if a computer called it at a
 * certain speed, and checks that one minute of real time always gives one minute of game (3600 updates).
 */
public class FrameClockTest {

    private static final long MS = 1_000_000L;            // one millisecond in nanoseconds
    private static final long MINUTE = 60_000 * MS;

    /** Calls the clock every "everyMs" milliseconds for one minute and counts the updates. */
    private static int updatesInAMinute(double everyMs) {
        FrameClock clock = new FrameClock(60, 5);
        long start = 5_000 * MS;   // any starting time works
        int total = clock.stepsFor(start);
        long t = start;
        while (t < start + MINUTE) {
            t += (long) (everyMs * MS);
            total += clock.stepsFor(t);
        }
        return total;
    }

    @Test
    public void theFirstCallOnlyStartsTheClock() {
        assertEquals(0, new FrameClock(60, 5).stepsFor(123_456_789L));
    }

    @Test
    public void oneSixtiethOfASecondIsOneUpdate() {
        FrameClock clock = new FrameClock(60, 5);
        clock.stepsFor(0);
        assertEquals(0, clock.stepsFor(10 * MS));        // not yet
        assertEquals(1, clock.stepsFor(17 * MS));        // 1/60 s = 16.7 ms has passed
    }

    @Test
    public void aFastComputerGetsSixtyUpdatesASecond() {
        int n = updatesInAMinute(5);   // the timer ticks every 5 ms
        assertTrue("got " + n, Math.abs(n - 3600) <= 1);
    }

    @Test
    public void aSlowComputerStillGetsSixtyUpdatesASecond() {
        int n = updatesInAMinute(25);   // only 40 pictures a second
        assertTrue("got " + n, Math.abs(n - 3600) <= 1);
    }

    @Test
    public void unevenTicksStillAddUp() {
        FrameClock clock = new FrameClock(60, 5);
        Random random = new Random(3);
        long t = 0;
        int total = clock.stepsFor(t);
        while (t < MINUTE) {
            t += (1 + random.nextInt(60)) * MS;   // anywhere from 1 to 60 ms between ticks
            total += clock.stepsFor(t);
        }
        assertTrue("got " + total, Math.abs(total - t * 60 / 1_000_000_000L) <= 1);
    }

    @Test
    public void aLongFreezeDoesNotFastForwardTheGame() {
        FrameClock clock = new FrameClock(60, 5);
        clock.stepsFor(0);
        assertEquals("two seconds frozen: only 5 updates, not 120", 5, clock.stepsFor(2_000 * MS));
        assertEquals("then back to normal", 1, clock.stepsFor(2_000 * MS + 17 * MS));
    }
}
