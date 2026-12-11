package atingdagat.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import atingdagat.economy.Inventory;
import atingdagat.economy.ResourceType;
import atingdagat.defense.LapuLapuStone;
import atingdagat.entities.KaInday;
import atingdagat.entities.LapuLapu;
import atingdagat.entities.Manananggal;
import atingdagat.entities.Post;
import atingdagat.entities.Radio;
import atingdagat.entities.Survivor;
import atingdagat.map.TileMap;
import atingdagat.ui.Popup;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.Before;
import org.junit.Test;

/** The duwende's gift and his morning gifts, the dawn story events, and the manananggal joining once. */
public class FolkloreEventsTest {

    private Post post;
    private Radio radio;
    private Inventory inventory;
    private Announcer announcer;
    private List<Survivor> survivors;
    private List<Popup> popups;
    private FolkloreEvents folklore;

    @Before
    public void setUp() {
        Random random = new Random(1);
        post = new Post(Constants.POST_COL, Constants.POST_ROW);
        radio = new Radio();
        inventory = new Inventory();
        announcer = new Announcer();
        survivors = new ArrayList<>();
        popups = new ArrayList<>();
        TileMap map = new TileMap(Constants.MAP_FILE);
        SeaLife sea = new SeaLife(map, random);
        folklore = new FolkloreEvents(map, post, radio, inventory, sea, announcer, survivors, popups, random, type -> 5);
    }

    private int manananggals() {
        int n = 0;
        for (Survivor sv : survivors) {
            if (sv instanceof Manananggal) {
                n++;
            }
        }
        return n;
    }

    @Test
    public void theDuwendeStirsAfterHisNight() {
        assertFalse(folklore.getPunso().isAvailable());
        folklore.dawnEvent(Constants.DUWENDE_NIGHT);
        assertTrue("the punso can now take a gift", folklore.getPunso().isAvailable());
        assertEquals("A small mound on the west shore", announcer.getStoryTitle());
    }

    @Test
    public void aGiftWithoutEnoughBambooTakesNothing() {
        folklore.dawnEvent(Constants.DUWENDE_NIGHT);
        inventory.add(ResourceType.BAMBOO, Constants.DUWENDE_GIFT_BAMBOO - 1);
        folklore.giveGift();
        assertFalse(folklore.getPunso().isAwake());
        assertEquals(Constants.DUWENDE_GIFT_BAMBOO - 1, inventory.get(ResourceType.BAMBOO));
        assertEquals("a popup says what he wants", 1, popups.size());
    }

    @Test
    public void aGiftWithEnoughBambooWakesHim() {
        folklore.dawnEvent(Constants.DUWENDE_NIGHT);
        inventory.add(ResourceType.BAMBOO, Constants.DUWENDE_GIFT_BAMBOO + 2);
        folklore.giveGift();
        assertTrue(folklore.getPunso().isAwake());
        assertEquals(2, inventory.get(ResourceType.BAMBOO));
        assertEquals("The duwende is pleased", announcer.getStoryTitle());
    }

    @Test
    public void noGiftBeforeHeStirs() {
        inventory.add(ResourceType.BAMBOO, 10);
        folklore.giveGift();   // night 1 has not ended yet: the mound is quiet
        assertFalse(folklore.getPunso().isAwake());
        assertEquals(10, inventory.get(ResourceType.BAMBOO));
    }

    @Test
    public void noMorningGiftWhileHeSleeps() {
        folklore.morningGift();
        assertEquals(0, popups.size());
    }

    @Test
    public void morningGiftsRotateOreFruitCrateMend() {
        folklore.testAllies();   // wakes him
        popups.clear();
        survivors.clear();

        folklore.morningGift();   // day 1: one ore
        int ore = inventory.get(ResourceType.NICKEL) + inventory.get(ResourceType.COPPER)
                + inventory.get(ResourceType.CHROMITE) + inventory.get(ResourceType.GOLD);
        assertEquals("one ore", 1, ore);

        folklore.morningGift();   // day 2: two fruits
        assertEquals(2, inventory.get(ResourceType.FRUIT));

        folklore.morningGift();   // day 3: a crate (only a popup to check here)
        post.damage(10);
        radio.weaken(10);
        int health = post.getHealth();
        int signal = radio.getSignal();
        folklore.morningGift();   // day 4: the post and radio are mended
        assertTrue(post.getHealth() > health);
        assertTrue(radio.getSignal() > signal);
        assertEquals("one popup per morning", 4, popups.size());
    }

    @Test
    public void theStatueStoryIsTold() {
        folklore.dawnEvent(Constants.STATUE_NIGHT);
        assertEquals("The stone on the northeast islet", announcer.getStoryTitle());
    }

    @Test
    public void theManananggalJoinsOnlyOnce() {
        folklore.dawnEvent(Constants.MANANANGGAL_NIGHT);
        folklore.dawnEvent(Constants.MANANANGGAL_NIGHT);
        folklore.testAllies();
        assertEquals(1, manananggals());
    }

    // ------------------------------------------------------------------
    // Waking Lapu-Lapu
    // ------------------------------------------------------------------

    private int lapus() {
        int n = 0;
        for (Survivor sv : survivors) {
            if (sv instanceof LapuLapu) {
                n++;
            }
        }
        return n;
    }

    private void kaIndayArrives() {
        survivors.add(new KaInday(post.getX(), post.getY(), post.getX() - 22, post.getY() + 10));
    }

    @Test
    public void theStoneSleepsUntilHisStoryIsTold() {
        assertEquals(LapuLapuStone.State.SLEEPING, folklore.getStatue().getState());
        assertFalse(folklore.getStatue().isAvailable());
        folklore.dawnEvent(Constants.STATUE_NIGHT);
        assertEquals(LapuLapuStone.State.LISTENING, folklore.getStatue().getState());
        assertTrue(folklore.getStatue().isAvailable());
    }

    @Test
    public void noBabaylanNoOffering() {
        folklore.dawnEvent(Constants.STATUE_NIGHT);
        inventory.add(ResourceType.GOLD, Constants.LAPU_COST_GOLD);
        folklore.offerCoins();
        assertEquals("the gold is kept", Constants.LAPU_COST_GOLD, inventory.get(ResourceType.GOLD));
        assertEquals(LapuLapuStone.State.LISTENING, folklore.getStatue().getState());
        assertEquals("a popup says why", 1, popups.size());
    }

    @Test
    public void notEnoughGoldNoOffering() {
        folklore.dawnEvent(Constants.STATUE_NIGHT);
        kaIndayArrives();
        inventory.add(ResourceType.GOLD, Constants.LAPU_COST_GOLD - 1);
        folklore.offerCoins();
        assertEquals(Constants.LAPU_COST_GOLD - 1, inventory.get(ResourceType.GOLD));
        assertEquals(LapuLapuStone.State.LISTENING, folklore.getStatue().getState());
    }

    @Test
    public void theOfferingWakesHimAtTheNextDawn() {
        folklore.dawnEvent(Constants.STATUE_NIGHT);
        kaIndayArrives();
        inventory.add(ResourceType.GOLD, Constants.LAPU_COST_GOLD);
        folklore.offerCoins();
        assertEquals("the gold is thrown", 0, inventory.get(ResourceType.GOLD));
        assertEquals(LapuLapuStone.State.OFFERED, folklore.getStatue().getState());
        assertEquals("The pag-anito", announcer.getStoryTitle());
        assertEquals("not awake before dawn", 0, lapus());

        folklore.dawnEvent(Constants.STATUE_NIGHT + 1);
        assertEquals(LapuLapuStone.State.EMPTY, folklore.getStatue().getState());
        assertEquals(1, lapus());
        folklore.morningGift();
        assertEquals("his story is told in the morning", "The stone is empty", announcer.getStoryTitle());
    }

    @Test
    public void wakingHimDoesNotSkipTheManananggal() {
        folklore.dawnEvent(Constants.STATUE_NIGHT);
        kaIndayArrives();
        inventory.add(ResourceType.GOLD, Constants.LAPU_COST_GOLD);
        folklore.offerCoins();
        folklore.dawnEvent(Constants.MANANANGGAL_NIGHT);   // the same dawn she comes
        assertEquals(1, lapus());
        assertEquals(1, manananggals());
    }

    @Test
    public void theTestKeyWakesHimOnlyOnce() {
        folklore.testAllies();
        folklore.testAllies();
        assertEquals(1, lapus());
        assertEquals(LapuLapuStone.State.EMPTY, folklore.getStatue().getState());
    }

    @Test
    public void otherDawnsAreQuiet() {
        folklore.dawnEvent(Constants.TOTAL_NIGHTS + 5);
        assertEquals(0, survivors.size());
        assertFalse(folklore.getPunso().isAvailable());
    }
}
