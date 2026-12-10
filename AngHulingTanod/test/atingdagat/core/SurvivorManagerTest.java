package atingdagat.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import atingdagat.defense.Defense;
import atingdagat.defense.Net;
import atingdagat.economy.Inventory;
import atingdagat.economy.ResourceNode;
import atingdagat.economy.ResourceType;
import atingdagat.entities.Migo;
import atingdagat.entities.Post;
import atingdagat.entities.Radio;
import atingdagat.entities.Survivor;
import atingdagat.entities.Tonyo;
import atingdagat.entities.Warship;
import atingdagat.map.TileMap;
import atingdagat.ui.Popup;
import java.util.ArrayList;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

/** Arrivals by bangka, wages, the crate boost, the test key, and Tonyo's free mending. */
public class SurvivorManagerTest {

    private Post post;
    private Inventory inventory;
    private Announcer announcer;
    private List<Popup> popups;
    private SurvivorManager crew;

    @Before
    public void setUp() {
        TileMap map = new TileMap(Constants.MAP_FILE);
        List<ResourceNode> nodes = ResourceNode.load(Constants.NODES_FILE, map);
        post = new Post(Constants.POST_COL, Constants.POST_ROW);
        inventory = new Inventory();
        announcer = new Announcer();
        popups = new ArrayList<>();
        crew = new SurvivorManager(map, nodes, post, new Radio(), inventory, announcer, popups);
    }

    private int countOf(Class<?> kind) {
        int n = 0;
        for (Survivor sv : crew.getSurvivors()) {
            if (kind.isInstance(sv)) {
                n++;
            }
        }
        return n;
    }

    @Test
    public void aBangkaComesOnlyAfterNightsTwoFourAndSix() {
        for (int night = 1; night <= Constants.TOTAL_NIGHTS; night++) {
            crew.sendBangka(night);
        }
        assertEquals(3, crew.getBoats().size());
    }

    @Test
    public void theBangkaDropsItsPassengerAtTheShore() {
        crew.sendBangka(2);
        List<Warship> noShips = new ArrayList<>();
        for (int f = 0; f < 60 * 60 && crew.getSurvivors().isEmpty(); f++) {
            crew.update(true, noShips, f);
        }
        assertEquals("one survivor landed", 1, crew.getSurvivors().size());
        assertEquals(crew.getSurvivors().get(0).getArrivalTitle(), announcer.getStoryTitle());
    }

    @Test
    public void testKeyBringsTheThreeOnlyOnce() {
        crew.testSurvivors();
        crew.testSurvivors();
        assertEquals(3, crew.getSurvivors().size());
    }

    @Test
    public void workersArePaidInMealsOrRest() {
        crew.testSurvivors();
        inventory.add(ResourceType.TAMBAN, 2);   // 2 meals for 3 workers
        crew.payCrew();
        assertEquals("the meals are used up", 0, inventory.getMeals());
        assertEquals("one popup per worker (working or resting)", 3, popups.size());
    }

    @Test
    public void withNoMealsNobodyIsPaidAndNothingBreaks() {
        crew.testSurvivors();
        crew.payCrew();
        assertEquals(0, inventory.getMeals());
        assertEquals(3, popups.size());
    }

    @Test
    public void migoMakesCratesComeFaster() {
        assertFalse(crew.boostsCrates());
        crew.testSurvivors();
        assertEquals(1, countOf(Migo.class));
        assertTrue(crew.boostsCrates());
    }

    @Test
    public void noMendingWithoutTonyo() {
        Net net = new Net(10, 10);
        net.wear(2);
        List<Defense> defenses = new ArrayList<>();
        defenses.add(net);
        for (int f = 0; f < Constants.MENDER_INTERVAL * 2; f++) {
            crew.updateMenders(defenses);
        }
        assertEquals(net.getMaxDurability() - 2, net.getDurability());
    }

    @Test
    public void tonyoMendsTheMostWornDefense() {
        crew.testSurvivors();
        assertEquals(1, countOf(Tonyo.class));
        Net lightlyWorn = new Net(10, 10);
        Net badlyWorn = new Net(12, 10);
        lightlyWorn.wear(1);
        badlyWorn.wear(3);
        List<Defense> defenses = new ArrayList<>();
        defenses.add(lightlyWorn);
        defenses.add(badlyWorn);
        for (int f = 0; f < Constants.MENDER_INTERVAL; f++) {
            crew.updateMenders(defenses);
        }
        assertEquals("the worst one got one point back", badlyWorn.getMaxDurability() - 2, badlyWorn.getDurability());
        assertEquals("the other was not touched", lightlyWorn.getMaxDurability() - 1, lightlyWorn.getDurability());
    }
}
