package atingdagat.entities;

import atingdagat.core.Constants;
import atingdagat.map.TileMap;
import atingdagat.util.Assets;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.List;

/**
 * LapuLapu.java
 *
 * The chieftain of the old stories, awake again. Mactan folklore says he never died but turned to stone
 * and still guards the sea. Here the tanod wakes him with an offering (see LapuLapuStone and
 * FolkloreEvents), and he walks the shore.
 *
 * At Mactan in 1521 the tide was low: the invaders' ships could not come close, and they had to wade
 * through the shallows, where the defenders met them. So Lapu-Lapu fights only ships in the SHALLOWS
 * (no deeper than where nets go). He walks to the nearest one, strikes it with his kampilan, and rests
 * for a moment. Landing boats (Barges) take the most damage. With no ship in the shallows, he walks back
 * to his beach facing the islet and stands guard.
 *
 * He is a Survivor so the world updates, draws and lights him like the others, but he is a spirit:
 * no wage, no day work, he wades through water at low tide, and nothing hurts him.
 *
 * Portrayal (from docs/01-game-design.md): nobody knows what Lapu-Lapu looked like or what he said, so he is
 * a walking STONE figure, a silhouette with a kampilan, never a realistic face, and the game gives him no
 * invented lines. The story describes what the islanders see, not what he says.
 *
 * Art: res/monsters/lapulapu.png (24 x 32) if it exists, otherwise he is drawn in code.
 */
public class LapuLapu extends Survivor implements GlowSource {

    private final BufferedImage art = Assets.get("/atingdagat/res/monsters/lapulapu.png", 24, 32);
    private final double guardX;
    private final double guardY;
    private final TileMap map;
    private Warship prey = null;
    private int cooldown = 0;
    private int strikeFlash = 0;     // frames left to draw the kampilan swing
    private boolean facingLeft = true;
    private int strikes = 0;         // how many times he has struck (shown nowhere; handy for tests)

    public LapuLapu(double startX, double startY, double guardX, double guardY, TileMap map) {
        super("Lapu-Lapu", "Guardian of the shore", startX, startY, guardX, guardY);
        this.guardX = guardX;
        this.guardY = guardY;
        this.map = map;
    }

    @Override
    public boolean needsWage() {
        return false;   // a spirit: he does not work for meals
    }

    /** He walks straight to where he is going, wading through water (it is low tide for him). */
    @Override
    public void update(TileMap ignored) {
        double gx = guardX;
        double gy = guardY;
        if (prey != null) {
            gx = prey.getX();
            gy = prey.getY();
        }
        double dx = gx - x;
        double dy = gy - y;
        double dist = Math.hypot(dx, dy);
        if (dist <= Constants.LAPU_SPEED) {
            x = gx;
            y = gy;
        } else {
            x += dx / dist * Constants.LAPU_SPEED;
            y += dy / dist * Constants.LAPU_SPEED;
            facingLeft = dx < 0;
        }
    }

    /** Pick the nearest ship in the shallows, walk to it, strike, rest, and look again. */
    @Override
    public void act(Post post, Radio radio, List<Warship> ships, int frame) {
        if (cooldown > 0) {
            cooldown--;
        }
        if (strikeFlash > 0) {
            strikeFlash--;
        }
        if (prey != null && (prey.isDead() || !ships.contains(prey) || !inShallows(prey))) {
            prey = null;   // sunk, landed, or slipped back into deep water
        }
        if (prey == null) {
            prey = nearestInShallows(ships);
        }
        if (prey != null && cooldown == 0 && Math.hypot(prey.getX() - x, prey.getY() - y) <= 12) {
            prey.hit(prey instanceof Barge ? Constants.LAPU_BARGE_DAMAGE : Constants.LAPU_DAMAGE);
            cooldown = Constants.LAPU_COOLDOWN;
            strikeFlash = 10;
            strikes++;
        }
    }

    /** Is this ship in water shallow enough to wade into? */
    private boolean inShallows(Warship ship) {
        int col = (int) (ship.getX() / Constants.TILE_SIZE);
        int row = (int) (ship.getY() / Constants.TILE_SIZE);
        if (col < 0 || row < 0 || col >= Constants.MAP_COLS || row >= Constants.MAP_ROWS) {
            return false;   // still outside the map
        }
        return map.getDepth(row, col) <= Constants.LAPU_WADE_DEPTH;
    }

    private Warship nearestInShallows(List<Warship> ships) {
        Warship best = null;
        double bestDist = Double.MAX_VALUE;
        for (Warship ship : ships) {
            if (ship.isDead() || !inShallows(ship)) {
                continue;
            }
            double d = Math.hypot(ship.getX() - x, ship.getY() - y);
            if (d < bestDist) {
                best = ship;
                bestDist = d;
            }
        }
        return best;
    }

    public Warship getPrey() {
        return prey;
    }

    public int getStrikes() {
        return strikes;
    }

    @Override
    protected Color getShirt() {
        return new Color(150, 152, 158);
    }

    @Override
    protected void drawExtra(Graphics2D g, int px, int py, int frame) {
        // not used: he draws himself in draw()
    }

    @Override
    public void draw(Graphics2D g, int frame) {
        int px = (int) x;
        int py = (int) y;
        boolean walking = !isHome() && strikeFlash == 0;
        int bob = walking ? ((frame / 8) % 2) : 0;
        int dir = facingLeft ? -1 : 1;
        g.setColor(new Color(0, 0, 0, 55));
        g.fillOval(px - 7, py - 2, 14, 5);
        if (art != null) {
            // The picture holds the kampilan raised on the left; mirror it when he walks right.
            if (facingLeft) {
                g.drawImage(art, px - 12, py - 30 - bob, null);
            } else {
                g.drawImage(art, px + 12, py - 30 - bob, -24, 32, null);
            }
            if (strikeFlash > 0) {   // the swing
                g.setColor(new Color(255, 255, 255, 140));
                g.drawArc(px + dir * 2 - 11, py - 26, 22, 22, facingLeft ? 150 : -30, 60);
            }
            return;
        } else {
            // A figure of living stone: no face, only a shape, with moss and a faint glow in the cracks
            Color stone = new Color(150, 152, 158);
            Color dark = new Color(100, 102, 110);
            g.setColor(dark);                                        // legs
            g.fillRect(px - 4, py - 8 - bob, 3, 8);
            g.fillRect(px + 1, py - 8 - bob, 3, 8);
            g.setColor(stone);                                       // body
            g.fillRect(px - 5, py - 21 - bob, 10, 13);
            g.fillOval(px - 4, py - 29 - bob, 8, 8);                 // head
            g.setColor(dark);
            g.fillRect(px - 5, py - 13 - bob, 10, 2);                // sash, like the statue's
            g.setColor(new Color(60, 110, 60, 160));                 // moss
            g.fillRect(px - 5, py - 19 - bob, 3, 2);
            g.fillRect(px + 2, py - 27 - bob, 2, 2);
            g.setColor(new Color(255, 220, 140, 120 + (int) (Math.sin(frame * 0.08) * 60)));
            g.drawLine(px - 1, py - 20 - bob, px + 1, py - 16 - bob);   // a glowing crack
            g.drawLine(px + 1, py - 16 - bob, px - 1, py - 12 - bob);
        }
        // The kampilan: raised while walking, swung down when he strikes
        g.setColor(new Color(110, 80, 50));
        int hx = px + dir * 6;
        int hy = py - 16;
        if (strikeFlash > 0) {
            g.drawLine(hx, hy, hx + dir * 12, hy + 6);
            g.setColor(new Color(220, 225, 235));
            g.fillRect(hx + dir * 8 - 1, hy + 3, 6, 3);
            g.setColor(new Color(255, 255, 255, 120));
            g.drawArc(hx - 4, hy - 10, 22, 22, facingLeft ? 150 : -30, 60);   // the swing
        } else {
            g.drawLine(hx, hy, hx + dir * 2, hy - 12);
            g.setColor(new Color(200, 205, 215));
            g.fillRect(hx + dir * 2 - 1, hy - 20, 3, 9);
        }
    }

    // He does not arrive by bangka, so these are never shown on a card; FolkloreEvents tells his story.
    @Override
    public String getArrivalTitle() {
        return "The stone is empty";
    }

    @Override
    public String getArrivalLine() {
        return "A figure of stone keeps watch on the beach.";
    }

    // A faint glow, so the player can see him walk the shore at night.
    @Override
    public double getGlowX() {
        return x;
    }

    @Override
    public double getGlowY() {
        return y - 14;
    }

    @Override
    public double getGlowRadius() {
        return 20;
    }
}
