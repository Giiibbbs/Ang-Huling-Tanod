package atingdagat.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Day, dusk, night and dawn, the end of the run, and endless mode. */
public class DayCycleTest {

    /** Day, dusk, night, dawn: one full night. */
    private void advanceOneNight(DayCycle cycle) {
        for (int i = 0; i < 4; i++) {
            cycle.advance();
        }
    }

    @Test
    public void startsOnDayOne() {
        DayCycle cycle = new DayCycle();
        assertEquals(1, cycle.getNight());
        assertEquals(Phase.DAY, cycle.getPhase());
    }

    @Test
    public void theDayLastsDayFramesThenDuskFollows() {
        DayCycle cycle = new DayCycle();
        int frames = 0;
        while (cycle.getPhase() == Phase.DAY && frames < Constants.DAY_FRAMES + 10) {
            cycle.update();
            frames++;
        }
        assertEquals(Constants.DAY_FRAMES, frames);
        assertEquals(Phase.DUSK, cycle.getPhase());
    }

    @Test
    public void endsAfterTheLastNight() {
        DayCycle cycle = new DayCycle();
        cycle.setNight(Constants.TOTAL_NIGHTS);
        advanceOneNight(cycle);
        assertTrue(cycle.isFinished());
    }

    @Test
    public void endlessModeKeepsGoing() {
        DayCycle cycle = new DayCycle();
        cycle.setNight(Constants.TOTAL_NIGHTS);
        advanceOneNight(cycle);
        cycle.continueEndless();
        assertEquals(Constants.TOTAL_NIGHTS + 1, cycle.getNight());
        assertEquals(Phase.DAY, cycle.getPhase());
        assertTrue(cycle.isEndless());
        assertFalse(cycle.isFinished());
        advanceOneNight(cycle);
        assertEquals(Constants.TOTAL_NIGHTS + 2, cycle.getNight());
        assertFalse(cycle.isFinished());
    }
}
