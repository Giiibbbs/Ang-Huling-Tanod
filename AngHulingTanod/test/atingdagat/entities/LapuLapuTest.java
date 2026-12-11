package atingdagat.entities;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import atingdagat.core.Constants;
import atingdagat.map.TileMap;
import java.util.ArrayList;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

/** Lapu-Lapu walks the shore and fights only ships in the shallows, like at Mactan. */
public class LapuLapuTest {

    private static final int T = Constants.TILE_SIZE;
    private TileMap map;
    private Post post;
    private Radio radio;
    private LapuLapu lapu;
    private double guardX;
    private double guardY;

    @Before
    public void setUp() {
        map = new TileMap(Constants.MAP_FILE);
        post = new Post(Constants.POST_COL, Constants.POST_ROW);
        radio = new Radio();
        guardX = Constants.LAPU_GUARD_COL * T + T / 2.0;
        guardY = Constants.LAPU_GUARD_ROW * T + T / 2.0;
        lapu = new LapuLapu(guardX, guardY, guardX, guardY, map);
    }

    /** The centre of the first water tile east of his beach that is shallow (or deep, if deep is true). */
    private double[] waterNearBeach(boolean deep) {
        int row = Constants.LAPU_GUARD_ROW;
        for (int col = Constants.LAPU_GUARD_COL; col < Constants.MAP_COLS; col++) {
            if (map.isWater(row, col)) {
                int depth = map.getDepth(row, col);
                if (deep ? depth > Constants.LAPU_WADE_DEPTH : depth <= Constants.LAPU_WADE_DEPTH) {
                    return new double[]{col * T + T / 2.0, row * T + T / 2.0};
                }
            }
        }
        throw new AssertionError("no such water east of his beach");
    }

    private void run(List<Warship> ships, int frames) {
        for (int f = 0; f < frames; f++) {
            lapu.act(post, radio, ships, f);
            lapu.update(map);
        }
    }

    /** Runs until his first strike (or gives up after 10 seconds). */
    private void runUntilFirstStrike(List<Warship> ships) {
        for (int f = 0; f < 600 && lapu.getStrikes() == 0; f++) {
            lapu.act(post, radio, ships, f);
            lapu.update(map);
        }
    }

    @Test
    public void heIsASpiritAndWorksForNoWage() {
        assertTrue(!lapu.needsWage());
    }

    @Test
    public void heIgnoresShipsInDeepWater() {
        double[] deep = waterNearBeach(true);
        List<Warship> ships = new ArrayList<>();
        Skiff skiff = new Skiff(deep[0], deep[1], post.getX(), post.getY());
        ships.add(skiff);
        run(ships, 600);
        assertNull(lapu.getPrey());
        assertEquals(3, skiff.getHealth());
        assertTrue("he stayed on his beach", lapu.isHome());
    }

    @Test
    public void heWadesOutAndStrikesAShipInTheShallows() {
        double[] shallow = waterNearBeach(false);
        List<Warship> ships = new ArrayList<>();
        Skiff skiff = new Skiff(shallow[0], shallow[1], post.getX(), post.getY());
        ships.add(skiff);
        runUntilFirstStrike(ships);
        assertEquals(1, lapu.getStrikes());
        assertEquals(3 - Constants.LAPU_DAMAGE, skiff.getHealth());
    }

    @Test
    public void bargesTakeMoreDamage() {
        double[] shallow = waterNearBeach(false);
        List<Warship> ships = new ArrayList<>();
        Barge barge = new Barge(shallow[0], shallow[1], post.getX(), post.getY());
        int before = barge.getHealth();
        ships.add(barge);
        runUntilFirstStrike(ships);
        assertEquals(before - Constants.LAPU_BARGE_DAMAGE, barge.getHealth());
    }

    @Test
    public void heRestsBetweenStrikes() {
        double[] shallow = waterNearBeach(false);
        List<Warship> ships = new ArrayList<>();
        Barge barge = new Barge(shallow[0], shallow[1], post.getX(), post.getY());
        ships.add(barge);
        runUntilFirstStrike(ships);
        run(ships, Constants.LAPU_COOLDOWN - 1);
        assertEquals("no second strike before the rest is over", 1, lapu.getStrikes());
        run(ships, 2);
        assertEquals(2, lapu.getStrikes());
    }

    @Test
    public void heGoesBackToHisBeachWhenTheShipIsGone() {
        double[] shallow = waterNearBeach(false);
        List<Warship> ships = new ArrayList<>();
        ships.add(new Skiff(shallow[0], shallow[1], post.getX(), post.getY()));
        run(ships, 120);
        ships.clear();   // sunk or landed
        run(ships, 600);
        assertNull(lapu.getPrey());
        assertTrue(lapu.isHome());
    }
}
