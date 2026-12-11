package atingdagat.core;

import atingdagat.defense.LapuLapuStone;
import atingdagat.economy.Inventory;
import atingdagat.economy.ResourceType;
import atingdagat.entities.KaInday;
import atingdagat.entities.LapuLapu;
import atingdagat.entities.Manananggal;
import atingdagat.entities.Post;
import atingdagat.entities.Punso;
import atingdagat.entities.Radio;
import atingdagat.entities.Survivor;
import atingdagat.map.TileMap;
import atingdagat.ui.Popup;
import java.awt.Color;
import java.util.List;
import java.util.Random;
import java.util.function.ToIntFunction;

/**
 * FolkloreEvents.java
 *
 * The allies from the old stories, and the story events that bring them in at dawn:
 * - the Lapu-Lapu stone on the northeast islet: after night 3 he listens; throw him 3 gold (with Ka Inday,
 *   a babaylan, at the post to speak to the spirit) and at the next dawn he wakes and walks the shore,
 * - the duwende in the punso on the west shore (leave him a gift of bamboo, and he leaves you one every morning),
 * - the manananggal (she joins after an early night and hunts ships in the dark).
 *
 * GameWorld owns the rules of a night. It tells this class when it is morning (morningGift), when it is dawn
 * (dawnEvent), and when the player has held the mouse on the punso (giveGift) or the stone (offerCoins). Everything about
 * the folklore lives here, so a new ally or a new story event is added in this file, not in GameWorld.
 *
 * Moved out of GameWorld on Dec 9, 2026.
 */
public class FolkloreEvents {

    private static final int STORY_SECONDS = 8;

    // The two landmarks this class owns
    private final LapuLapuStone statue = new LapuLapuStone(Constants.STATUE_COL, Constants.STATUE_ROW);
    private final Punso punso = new Punso(Constants.PUNSO_COL, Constants.PUNSO_ROW);
    private int giftDay = 0;   // which gift the duwende leaves next (a four-day rotation)
    private boolean lapuStoryWaiting = false;   // Lapu-Lapu woke at dawn; tell his story when the day starts

    // Things that belong to the world, shared with this class (it reads and adds to them)
    private final TileMap map;
    private final Post post;
    private final Radio radio;
    private final Inventory inventory;
    private final SeaLife sea;
    private final Announcer announcer;
    private final List<Survivor> survivors;
    private final List<Popup> popups;
    private final Random random;
    private final ToIntFunction<ResourceType> oreLeftOnMap;   // how much of an ore is still on the island (for crates)

    public FolkloreEvents(TileMap map, Post post, Radio radio, Inventory inventory, SeaLife sea, Announcer announcer,
            List<Survivor> survivors, List<Popup> popups, Random random, ToIntFunction<ResourceType> oreLeftOnMap) {
        this.map = map;
        this.post = post;
        this.radio = radio;
        this.inventory = inventory;
        this.sea = sea;
        this.announcer = announcer;
        this.survivors = survivors;
        this.popups = popups;
        this.random = random;
        this.oreLeftOnMap = oreLeftOnMap;
    }

    public LapuLapuStone getStatue() {
        return statue;
    }

    public Punso getPunso() {
        return punso;
    }

    /** Dawn after a night: the story event for that night, if there is one. */
    public void dawnEvent(int night) {
        if (statue.isOffered()) {   // the coins were thrown yesterday: at dawn, at low tide, he wakes
            wakeLapuLapu();
            popups.add(new Popup(statue.getX(), statue.getY() - 40, "The stone is empty...", new Color(255, 215, 120)));
            lapuStoryWaiting = true;   // his story card comes in the morning, so it never hides tonight's other story
        }
        if (night == Constants.DUWENDE_NIGHT) {
            punso.stir();
            tellStory("A small mound on the west shore",
                    "Tabi-tabi po. Something tiny watches from the punso. Hold the mouse on it to leave a gift: "
                            + Constants.DUWENDE_GIFT_BAMBOO + " bamboo.");
        }
        if (night == Constants.STATUE_NIGHT) {
            statue.listen();
            tellStory("The stone on the northeast islet",
                    "Lapu-Lapu stopped the invaders once. The old people say he turned to stone, and still guards the sea. "
                            + "Fishermen throw coins at him to ask his leave. With a babaylan to speak for you, he might answer: hold the mouse on the stone from the shore ("
                            + Constants.LAPU_COST_GOLD + " gold).");
        } else if (night == Constants.MANANANGGAL_NIGHT && !hasManananggal()) {
            Survivor she = newManananggal(-30, post.getY() - 50);
            survivors.add(she);
            tellStory(she.getArrivalTitle(), she.getArrivalLine());
        }
    }

    /** The hold on the punso is full: pay the gift of bamboo. Not enough bamboo: nothing is taken. */
    public void giveGift() {
        if (!punso.isAvailable()) {
            return;
        }
        if (!inventory.spend(ResourceType.BAMBOO, Constants.DUWENDE_GIFT_BAMBOO)) {
            popups.add(new Popup(punso.getX(), punso.getY() - 26,
                    "He wants " + Constants.DUWENDE_GIFT_BAMBOO + " bamboo", new Color(255, 160, 130)));
            return;
        }
        punso.wake();
        popups.add(new Popup(punso.getX(), punso.getY() - 26, "The duwende smiles", new Color(255, 215, 120)));
        tellStory("The duwende is pleased", "\"Salamat sa paggalang. Every morning I will leave you something from under the earth.\"");
    }

    /**
     * The hold on the stone is full: the tanod throws the coins. It only works with Ka Inday (a babaylan)
     * at the post to speak to the spirit, and with enough gold. If either is missing, nothing is taken.
     */
    public void offerCoins() {
        if (!statue.isAvailable()) {
            return;
        }
        if (!hasKaInday()) {
            popups.add(new Popup(statue.getX(), statue.getY() - 40,
                    "Only a babaylan can speak to him", new Color(255, 190, 150)));
            return;
        }
        if (!inventory.spend(ResourceType.GOLD, Constants.LAPU_COST_GOLD)) {
            popups.add(new Popup(statue.getX(), statue.getY() - 40,
                    "He asks for " + Constants.LAPU_COST_GOLD + " gold", new Color(255, 190, 150)));
            return;
        }
        statue.offer();
        popups.add(new Popup(statue.getX(), statue.getY() - 40, "The coins sink at his feet", new Color(255, 215, 120)));
        tellStory("The pag-anito",
                "Ka Inday kneels on the sand and speaks to the stone, the old way, for all of us. "
                        + "\"At dawn, when the tide goes out,\" she says. \"That is when he always came.\"");
    }

    /** The stone empties and Lapu-Lapu steps down, wading across the low tide to his beach. */
    private void wakeLapuLapu() {
        statue.empty();
        double guardX = Constants.LAPU_GUARD_COL * Constants.TILE_SIZE + Constants.TILE_SIZE / 2.0;
        double guardY = Constants.LAPU_GUARD_ROW * Constants.TILE_SIZE + Constants.TILE_SIZE / 2.0;
        survivors.add(new LapuLapu(statue.getX(), statue.getY(), guardX, guardY, map));
    }

    private boolean hasKaInday() {
        for (Survivor sv : survivors) {
            if (sv instanceof KaInday) {
                return true;
            }
        }
        return false;
    }

    /**
     * Every morning an awake duwende leaves a different gift, in a four-day rotation, so he is useful at every stage:
     * ore (the one you have least of, sometimes gold), two fruits (meals), a supply crate, or a mended post and radio.
     */
    public void morningGift() {
        if (lapuStoryWaiting) {
            lapuStoryWaiting = false;
            tellStory("The stone is empty",
                    "At low tide a figure of stone walked across from the islet. Now it keeps watch on the beach, "
                            + "and any ship that comes into the shallows has to face it, as at Mactan.");
        }
        if (!punso.isAwake()) {
            return;
        }
        String text;
        Color color = new Color(255, 225, 140);
        switch (giftDay++ % 4) {
            case 0:
                ResourceType gift;
                if (random.nextInt(100) < 15) {
                    gift = ResourceType.GOLD;
                } else {
                    gift = ResourceType.COPPER;
                    ResourceType[] ores = {ResourceType.NICKEL, ResourceType.CHROMITE};
                    for (ResourceType ore : ores) {
                        if (inventory.get(ore) < inventory.get(gift)) {
                            gift = ore;
                        }
                    }
                }
                inventory.add(gift, 1);
                text = "+1 " + gift.getLabel();
                color = gift.getColor();
                break;
            case 1:
                inventory.add(ResourceType.FRUIT, 2);
                text = "+2 Fruit (meals)";
                color = ResourceType.FRUIT.getColor();
                break;
            case 2:
                sea.spawnCrate(oreLeftOnMap);
                text = "A crate washes ashore";
                break;
            default:
                post.repair(4);
                radio.restore(3);
                text = "Post and radio mended";
                color = new Color(160, 230, 160);
                break;
        }
        popups.add(new Popup(punso.getX(), punso.getY() - 26, text + " (duwende)", color));
    }

    public LapuLapu getLapuLapu() {
        for (Survivor sv : survivors) {
            if (sv instanceof LapuLapu) {
                return (LapuLapu) sv;
            }
        }
        return null;
    }

    /** Test key H: wake the duwende, bring the manananggal, and wake Lapu-Lapu, right now. */
    public void testAllies() {
        punso.wake();
        if (!hasManananggal()) {
            survivors.add(newManananggal(post.getX() + 30, post.getY() - 26));
        }
        if (getLapuLapu() == null) {
            wakeLapuLapu();
        }
        tellStory("Allies of the old stories", "The duwende gives gifts. The manananggal hunts at night. Lapu-Lapu walks the shore.");
    }

    private boolean hasManananggal() {
        for (Survivor sv : survivors) {
            if (sv instanceof Manananggal) {
                return true;
            }
        }
        return false;
    }

    /** She flies in from (startX, startY) to her roost just above the post. */
    private Manananggal newManananggal(double startX, double startY) {
        return new Manananggal(startX, startY, post.getX() + 30, post.getY() - 26);
    }

    private void tellStory(String title, String text) {
        announcer.story(title, text, STORY_SECONDS);
    }
}
