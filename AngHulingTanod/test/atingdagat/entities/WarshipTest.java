package atingdagat.entities;

import static org.junit.Assert.assertNull;

import org.junit.Test;

/** takeShot(): only ships with a gun ever answer something other than null. */
public class WarshipTest {

    @Test
    public void aSkiffHasNoGun() {
        Warship skiff = new Skiff(0, 0, 100, 100);
        assertNull(skiff.takeShot());
    }

    @Test
    public void aRaiderThatHasNotFiredHasNoShot() {
        Warship raider = new Raider(0, 0, 100, 100);
        assertNull(raider.takeShot());
    }
}
