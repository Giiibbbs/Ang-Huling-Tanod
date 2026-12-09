package atingdagat.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

/** One new rule per night. */
public class TwistTest {

    @Test
    public void nightOneIsCalm() {
        assertEquals(Twist.NONE, Twist.forNight(1));
    }

    @Test
    public void everyLaterNightHasARule() {
        for (int night = 2; night <= 40; night++) {
            assertNotNull("night " + night, Twist.forNight(night));
            assertNotEquals("night " + night, Twist.NONE, Twist.forNight(night));
        }
    }
}
