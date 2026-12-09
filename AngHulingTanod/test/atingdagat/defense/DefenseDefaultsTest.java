package atingdagat.defense;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** The default methods in Defense: only the classes that override them answer differently. */
public class DefenseDefaultsTest {

    @Test
    public void aTorchLightsNearItAndNotFarAway() {
        Torch torch = new Torch(10, 10);
        Defense d = torch;   // asked through the interface, the way GameWorld asks
        assertTrue(d.lights(torch.getCenterX(), torch.getCenterY() - 8));
        assertFalse(d.lights(torch.getCenterX() + 500, torch.getCenterY()));
    }

    @Test
    public void aNetGivesNoLight() {
        Net net = new Net(10, 10);
        Defense d = net;
        assertFalse(d.lights(net.getCenterX(), net.getCenterY()));
    }

    @Test
    public void torchesAndPanaTowersAreTowers() {
        Defense torch = new Torch(10, 10);
        Defense pana = new PanaTower(20, 20);
        assertTrue(torch.isTower());
        assertTrue(pana.isTower());
    }

    @Test
    public void netsAndMinesAreNotTowers() {
        Defense net = new Net(10, 10);
        Defense mine = new Mine(30, 30);
        assertFalse(net.isTower());
        assertFalse(mine.isTower());
    }

    @Test
    public void everyTowerIsDurable() {
        // The Raider damages a tower through Durable, so this must stay true for every tower.
        Defense[] towers = {new Torch(10, 10), new PanaTower(20, 20)};
        for (Defense d : towers) {
            assertTrue(d.getClass().getSimpleName(), d instanceof Durable);
        }
    }
}
