package atingdagat.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Reading the waves file. test-waves.txt (next to this test) holds a few good lines and a few broken ones;
 * NetBeans copies it into the test classes, so getResourceAsStream finds it.
 */
public class WavePlanTest {

    private static final String TEST_FILE = "/atingdagat/core/test-waves.txt";

    @Test
    public void theRealFileGivesShipsOnNightOne() {
        WavePlan plan = new WavePlan(Constants.WAVES_FILE);
        assertTrue(plan.getCount(1, WavePlan.Kind.SKIFF) > 0);
    }

    @Test
    public void goodLinesAreRead() {
        WavePlan plan = new WavePlan(TEST_FILE);
        assertEquals(9, plan.getCount(1, WavePlan.Kind.SKIFF));
        assertEquals(1, plan.getCount(1, WavePlan.Kind.CUTTER));
        assertEquals(2 * Constants.TARGET_FPS, plan.getInterval(1));
    }

    @Test
    public void theOptionalColumnsAreRead() {
        WavePlan plan = new WavePlan(TEST_FILE);
        assertEquals(4, plan.getCount(2, WavePlan.Kind.RAIDER));
        assertEquals(5, plan.getCount(2, WavePlan.Kind.GHOST));
    }

    @Test
    public void brokenLinesKeepTheDefaults() {
        WavePlan defaults = new WavePlan("/no/such/file.txt");
        WavePlan plan = new WavePlan(TEST_FILE);
        // Night 3 has only a broken line, night 4 a negative count, night 5 a zero wait: all three keep the defaults.
        for (int night = 3; night <= 5; night++) {
            assertEquals("night " + night, defaults.getCount(night, WavePlan.Kind.SKIFF), plan.getCount(night, WavePlan.Kind.SKIFF));
            assertEquals("night " + night, defaults.getInterval(night), plan.getInterval(night));
        }
    }

    @Test
    public void aMissingFileStillGivesWaves() {
        WavePlan plan = new WavePlan("/no/such/file.txt");
        for (int night = 1; night <= Constants.TOTAL_NIGHTS; night++) {
            assertTrue("night " + night, plan.getCount(night, WavePlan.Kind.SKIFF) > 0);
            assertTrue("night " + night, plan.getInterval(night) > 0);
        }
    }

    @Test
    public void endlessFleetsGrowAndSpeedUpButNotTooMuch() {
        WavePlan plan = new WavePlan(Constants.WAVES_FILE);
        int last = Constants.TOTAL_NIGHTS;
        assertTrue(plan.getCount(last + 3, WavePlan.Kind.SKIFF) > plan.getCount(last, WavePlan.Kind.SKIFF));
        assertTrue(plan.getInterval(30) <= plan.getInterval(last));
        assertTrue(plan.getInterval(30) >= (int) (plan.getInterval(last) * 0.6) - 1);
    }
}
