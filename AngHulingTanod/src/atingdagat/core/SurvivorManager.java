package atingdagat.core;

import atingdagat.defense.Defense;
import atingdagat.defense.Durable;
import atingdagat.economy.Inventory;
import atingdagat.economy.ResourceNode;
import atingdagat.economy.ResourceType;
import atingdagat.entities.Bangka;
import atingdagat.entities.KaInday;
import atingdagat.entities.Manananggal;
import atingdagat.entities.Migo;
import atingdagat.entities.Post;
import atingdagat.entities.Radio;
import atingdagat.entities.Survivor;
import atingdagat.entities.Tonyo;
import atingdagat.entities.Warship;
import atingdagat.map.TileMap;
import atingdagat.ui.Popup;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * SurvivorManager.java
 *
 * The people who join the post, and everything about them:
 * - a bangka brings Ka Inday, Migo and Tonyo at dawn after nights 2, 4 and 6,
 * - every morning each worker asks for a wage in meals (no meals: they rest that day),
 * - by day they gather and deliver; at night each one does their own job (act()),
 * - a mender (Tonyo) fixes the most worn defense for free, one point every few seconds.
 *
 * The survivors list is shared: FolkloreEvents adds the manananggal to the same list,
 * and the renderer draws everyone in it. GameWorld tells this class when a day starts,
 * when a night starts and when it is dawn, and calls update() every frame.
 *
 * Moved out of GameWorld on Dec 9, 2026.
 */
public class SurvivorManager {

    private static final int[] ARRIVAL_NIGHTS = {2, 4, 6};   // the dawn after these nights, a bangka lands
    private static final int STORY_SECONDS = 8;

    private final ArrayList<Survivor> survivors = new ArrayList<>();   // people who joined the post (a mix of subclasses)
    private final ArrayList<Bangka> boats = new ArrayList<>();         // boats bringing them in
    private int menderTimer = 0;   // frames since the last free repair

    // Things that belong to the world, shared with this class
    private final TileMap map;
    private final List<ResourceNode> nodes;
    private final Post post;
    private final Radio radio;
    private final Inventory inventory;
    private final Announcer announcer;
    private final List<Popup> popups;

    public SurvivorManager(TileMap map, List<ResourceNode> nodes, Post post, Radio radio,
            Inventory inventory, Announcer announcer, List<Popup> popups) {
        this.map = map;
        this.nodes = nodes;
        this.post = post;
        this.radio = radio;
        this.inventory = inventory;
        this.announcer = announcer;
        this.popups = popups;
    }

    /** The live list (not a copy): the world, the folklore and the renderer all use this one list. */
    public ArrayList<Survivor> getSurvivors() {
        return survivors;
    }

    public List<Bangka> getBoats() {
        return boats;
    }

    // ------------------------------------------------------------------
    // EVERY FRAME
    // ------------------------------------------------------------------

    /** Boats sail in and drop their passenger; everyone works by day and does their job at night. */
    public void update(boolean dayShift, List<Warship> ships, int frame) {
        for (int i = boats.size() - 1; i >= 0; i--) {
            Bangka boat = boats.get(i);
            boat.update();
            Survivor passenger = boat.releaseCargo();
            if (passenger != null) {
                survivors.add(passenger);
                announcer.story(passenger.getArrivalTitle(), passenger.getArrivalLine(), STORY_SECONDS);
            }
            if (boat.isGone()) {
                boats.remove(i);
            }
        }
        for (Survivor sv : survivors) {
            int delivered = sv.work(dayShift, map, nodes, survivors, post.getX(), post.getY());
            if (delivered > 0) {
                ResourceType load = sv.getDeliveredType();
                inventory.add(load, delivered);
                popups.add(new Popup(sv.getX(), sv.getY() - 26, "+" + delivered + " " + load.getLabel(), load.getColor()));
            }
            sv.update(map);
            sv.act(post, radio, ships, frame);
        }
    }

    /** A survivor who mends fixes the most worn Durable defense for free, one point every few seconds. */
    public void updateMenders(List<Defense> defenses) {
        boolean anyMender = false;
        for (Survivor sv : survivors) {
            if (sv.mendsDefenses() && sv.isIdle()) {
                anyMender = true;
            }
        }
        if (!anyMender) {
            return;
        }
        menderTimer = Math.min(Constants.MENDER_INTERVAL, menderTimer + 1);
        if (menderTimer < Constants.MENDER_INTERVAL) {
            return;
        }
        Durable worst = null;
        double worstRatio = 1.0;
        for (Defense d : defenses) {
            if (d instanceof Durable) {
                Durable du = (Durable) d;
                double ratio = du.getDurability() / (double) du.getMaxDurability();
                if (ratio < worstRatio) {
                    worstRatio = ratio;
                    worst = du;
                }
            }
        }
        if (worst != null) {
            worst.restore(1);
            popups.add(new Popup(worst.getCenterX(), worst.getCenterY() - 14, "mended", new Color(150, 240, 150)));
            menderTimer = 0;
        }
    }

    // ------------------------------------------------------------------
    // DAY, NIGHT AND DAWN
    // ------------------------------------------------------------------

    /** At the start of each day every survivor asks for their wage (meals). No meals: they rest. */
    public void payCrew() {
        for (Survivor sv : survivors) {
            if (!sv.needsWage()) {
                continue;
            }
            boolean paid = inventory.spendMeals(Constants.WORKER_WAGE_MEALS);
            sv.startDay(paid);
            popups.add(new Popup(sv.getX(), sv.getY() - 26,
                    paid ? "-" + Constants.WORKER_WAGE_MEALS + " meal: working" : "No meals: resting",
                    paid ? new Color(160, 230, 160) : new Color(255, 160, 130)));
        }
    }

    /** Night falls: everyone stops working and goes to their night post. */
    public void startNight() {
        for (Survivor sv : survivors) {
            sv.newNight();
        }
    }

    /** Dawn after a night: if someone is due after this night, a bangka sets out with them. */
    public void sendBangka(int night) {
        int index = arrivalIndex(night);
        if (index < 0) {
            return;
        }
        boolean west = index % 2 == 0;
        double[] shore = shoreAt(west);
        double y = Constants.POST_ROW * Constants.TILE_SIZE + Constants.TILE_SIZE / 2.0;
        double startX = west ? -24 : Constants.INTERNAL_WIDTH + 24;
        Survivor passenger = makeSurvivor(index, shore[1], y + 4);
        boats.add(new Bangka(startX, y, shore[0], passenger));
    }

    /** Does anyone at the post make supply crates come more often (Migo's radio)? */
    public boolean boostsCrates() {
        for (Survivor sv : survivors) {
            if (sv.boostsCrates()) {
                return true;
            }
        }
        return false;
    }

    /** Test/demo key (J): all three survivors are at the post right now. */
    public void testSurvivors() {
        for (Survivor sv : survivors) {
            if (!(sv instanceof Manananggal)) {
                return;   // the three have already come
            }
        }
        for (int i = 0; i < ARRIVAL_NIGHTS.length; i++) {
            survivors.add(makeSurvivor(i, post.getX(), post.getY() + 6));   // they step out from the post to their spots
        }
        announcer.story("Everyone made it", "Ka Inday, Migo and Tonyo are at the post.", 4);
    }

    // ------------------------------------------------------------------
    // HELPERS
    // ------------------------------------------------------------------

    /** Which survivor comes after this night? 0, 1 or 2, or -1 if none. */
    private int arrivalIndex(int night) {
        for (int i = 0; i < ARRIVAL_NIGHTS.length; i++) {
            if (ARRIVAL_NIGHTS[i] == night) {
                return i;
            }
        }
        return -1;
    }

    /** A new survivor, number "index" (0, 1, 2): where they land and where they will stand near the post. */
    private Survivor makeSurvivor(int index, double startX, double startY) {
        double px = post.getX();
        double py = post.getY();
        switch (index) {
            case 0:
                return new KaInday(startX, startY, px - 22, py + 10);
            case 1:
                return new Migo(startX, startY, px + 24, py + 12);
            default:
                return new Tonyo(startX, startY, px - 10, py - 20);
        }
    }

    /** Finds the shore at the post's row on the west or east side: {x in the water, x of the first land}. */
    private double[] shoreAt(boolean west) {
        int row = Constants.POST_ROW;
        if (west) {
            int c = 0;
            while (c < Constants.MAP_COLS && map.isWater(row, c)) {
                c++;
            }
            return new double[]{(c - 1) * Constants.TILE_SIZE + Constants.TILE_SIZE / 2.0, c * Constants.TILE_SIZE + Constants.TILE_SIZE / 2.0};
        }
        int c = Constants.MAP_COLS - 1;
        while (c >= 0 && map.isWater(row, c)) {
            c--;
        }
        return new double[]{(c + 1) * Constants.TILE_SIZE + Constants.TILE_SIZE / 2.0, c * Constants.TILE_SIZE + Constants.TILE_SIZE / 2.0};
    }
}
