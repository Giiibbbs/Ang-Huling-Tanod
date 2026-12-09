package atingdagat.defense;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** Durability: wear, repair and plating. */
public class NetTest {

    @Test
    public void wearLowersDurability() {
        Net net = new Net(10, 10);
        int max = net.getMaxDurability();
        net.wear(1);
        assertEquals(max - 1, net.getDurability());
    }

    @Test
    public void restoreNeverGoesAboveTheMaximum() {
        Net net = new Net(10, 10);
        int max = net.getMaxDurability();
        net.wear(1);
        net.restore(5);
        assertEquals(max, net.getDurability());
    }

    @Test
    public void platingRaisesTheMaximum() {
        Net net = new Net(10, 10);
        int max = net.getMaxDurability();
        net.setPlating(2);
        assertEquals(max + 2, net.getMaxDurability());
    }
}
