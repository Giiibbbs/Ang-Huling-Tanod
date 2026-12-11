package atingdagat.defense;

import atingdagat.core.Constants;
import atingdagat.economy.Harvestable;
import atingdagat.economy.ResourceType;
import atingdagat.entities.Warship;
import atingdagat.util.Assets;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.List;

/**
 * LapuLapuStone.java
 *
 * A stone statue of Lapu-Lapu on the northeast islet. Mactan folklore says the chieftain did not die but
 * turned to stone, and still guards the sea; fishermen throw coins at a man-shaped stone to ask his
 * permission to fish. In this game you can do the same:
 *
 *   SLEEPING  -> after night 3 the story is told        -> LISTENING
 *   LISTENING -> you throw 3 gold at him (hold the mouse
 *                on the stone from the shore, like casting
 *                a line) with Ka Inday, a babaylan, at the
 *                post to speak to the spirit             -> OFFERED
 *   OFFERED   -> at the next dawn, at low tide, he wakes -> EMPTY (the LapuLapu survivor walks the shore)
 *
 * It is a Defense so the world updates and draws it (ships never reach the islet, so it takes no damage),
 * and a Harvestable so the hold-the-mouse ring works on it, the same way it works on the punso.
 *
 * Art: res/monsters/lapulapu_stone.png (28x48) if it exists, otherwise a grey statue drawn in code.
 */
public class LapuLapuStone implements Defense, Harvestable {

    /** Where the story of the stone is. */
    public enum State { SLEEPING, LISTENING, OFFERED, EMPTY }

    private static final String SPRITE_PATH = "/atingdagat/res/monsters/lapulapu_stone.png";
    private final BufferedImage sprite = Assets.get(SPRITE_PATH, 28, 48);

    private final int col;
    private final int row;
    private State state = State.SLEEPING;

    public LapuLapuStone(int col, int row) {
        this.col = col;
        this.row = row;
    }

    public State getState() {
        return state;
    }

    /** The story has been told: he will listen to an offering now. */
    public void listen() {
        if (state == State.SLEEPING) {
            state = State.LISTENING;
        }
    }

    /** The coins were thrown and the babaylan spoke: he wakes at the next dawn. */
    public void offer() {
        if (state == State.LISTENING) {
            state = State.OFFERED;
        }
    }

    public boolean isOffered() {
        return state == State.OFFERED;
    }

    /** He has stepped down from his stone. Only the base is left. */
    public void empty() {
        state = State.EMPTY;
    }

    @Override
    public double getX() {
        return col * Constants.TILE_SIZE + Constants.TILE_SIZE / 2.0;
    }

    @Override
    public double getY() {
        return row * Constants.TILE_SIZE + Constants.TILE_SIZE / 2.0;
    }

    // ------------------------------------------------------------------
    // HARVESTABLE: the offering is "held" like a cast line from the shore
    // ------------------------------------------------------------------

    @Override
    public boolean isNear(double px, double py) {
        return state != State.EMPTY && Math.hypot(px - getX(), py - (getY() - 14)) <= 16;
    }

    /** Gold: the ring is gold, and gold is what you throw. */
    @Override
    public ResourceType getType() {
        return ResourceType.GOLD;
    }

    @Override
    public boolean isAvailable() {
        return state == State.LISTENING;
    }

    @Override
    public int getHoldFrames() {
        return Constants.LAPU_OFFER_HOLD_FRAMES;
    }

    /** The world takes the gold itself (FolkloreEvents.offerCoins), so nothing is carried away. */
    @Override
    public int harvest() {
        return 0;
    }

    /** Across the water from the shore, like casting a line: the longer reach, and a line is drawn. */
    @Override
    public boolean isAtSea() {
        return true;
    }

    @Override
    public String getQuietText() {
        switch (state) {
            case SLEEPING:
                return "A stone statue";
            case OFFERED:
                return "He has heard you. Wait for dawn.";
            default:
                return "He walks the shore now";
        }
    }

    // ------------------------------------------------------------------
    // DEFENSE: a statue on an islet ships never reach
    // ------------------------------------------------------------------

    @Override
    public void update(List<Warship> ships) {
        // The stone itself does nothing. The man, once awake, is the LapuLapu survivor.
    }

    @Override
    public boolean occupies(int c, int r) {
        return c == col && r == row;
    }

    @Override
    public boolean blocksShips() {
        return false;
    }

    @Override
    public void damage(int amount) {
        // Stone. Nothing hurts it.
    }

    @Override
    public boolean isDestroyed() {
        return false;
    }

    @Override
    public void draw(Graphics2D g, int frame) {
        int x = (int) getX();
        int y = (int) getY() + 5;
        g.setColor(new Color(0, 0, 0, 45));
        g.fillOval(x - 14, y - 10, 28, 9);
        Color dark = new Color(100, 102, 110);
        if (state == State.EMPTY) {   // only the base, and the coins at its foot
            g.setColor(dark);
            g.fillRect(x - 9, y - 6, 18, 6);
            g.setColor(new Color(240, 200, 80));
            g.fillOval(x - 6, y - 4, 3, 2);
            g.fillOval(x + 2, y - 3, 3, 2);
            g.fillOval(x - 1, y - 5, 3, 2);
            return;
        }
        if (sprite != null) {
            g.drawImage(sprite, x - 14, y - 52, null);
        } else {
            Color stone = new Color(150, 152, 158);
            g.setColor(dark);
            g.fillRect(x - 9, y - 6, 18, 6);                  // base
            g.setColor(stone);
            g.fillRect(x - 5, y - 26, 10, 20);                // body
            g.fillOval(x - 5, y - 35, 10, 10);                // head
            g.setColor(dark);
            g.fillRect(x - 5, y - 20, 10, 2);                 // sash
            g.setColor(new Color(120, 90, 60));
            g.drawLine(x + 8, y - 40, x + 8, y - 6);          // spear shaft
            g.setColor(stone);
            g.fillRect(x + 7, y - 43, 3, 4);                  // spear tip
            g.setColor(new Color(60, 110, 60, 140));          // moss
            g.fillRect(x - 5, y - 10, 4, 3);
            g.fillRect(x + 1, y - 28, 3, 2);
        }
        if (state == State.OFFERED) {   // the coins shine at his feet until dawn
            int shine = 120 + (int) (Math.sin(frame * 0.1) * 60);
            g.setColor(new Color(255, 215, 90, shine));
            g.fillOval(x - 6, y - 4, 3, 2);
            g.fillOval(x + 2, y - 3, 3, 2);
            g.fillOval(x - 1, y - 5, 3, 2);
        }
    }
}
