package atingdagat.defense;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import atingdagat.core.Constants;
import atingdagat.entities.Skiff;
import atingdagat.entities.Warship;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;

/** The blast, the chain reach, and exploding only once. */
public class MineTest {

    @Test
    public void theBlastReachesNeighboursButNotFarMines() {
        Mine a = new Mine(20, 20);
        Mine near = new Mine(22, 20);   // 20 px away: inside the blast
        Mine far = new Mine(40, 20);    // 200 px away: outside it
        assertTrue(a.reaches(near));
        assertFalse(a.reaches(far));
    }

    @Test
    public void aBlastHurtsAShipInsideItOnlyOnce() {
        Mine mine = new Mine(20, 20);
        List<Warship> ships = new ArrayList<>();
        Skiff skiff = new Skiff(mine.getX(), mine.getY(), 340, 190);
        ships.add(skiff);
        int before = skiff.getHealth();
        mine.detonate(ships);
        assertTrue(mine.hasExploded());
        assertEquals(before - Mine.BLAST_DAMAGE, skiff.getHealth());
        mine.detonate(ships);   // a second call does nothing
        assertEquals(before - Mine.BLAST_DAMAGE, skiff.getHealth());
    }

    @Test
    public void costsOneNickel() {
        assertEquals(1, Constants.MINE_COST_NICKEL);
    }
}
