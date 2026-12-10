package atingdagat.core;

import atingdagat.ui.Explosion;
import atingdagat.ui.Popup;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Effects.java
 *
 * The "feel" of the game: everything that only exists to show the player what just happened.
 * - popups: short floating text ("+3 Bamboo", "Too far", "-2 Post"),
 * - explosions when a ship sinks or a mine goes off,
 * - the tanod's gunshot line and the Raiders' tracer shots,
 * - the screen shake.
 *
 * None of these change the rules. GameWorld (and FolkloreEvents and SurvivorManager) ask for an effect,
 * this class keeps it alive for a few frames, and WorldRenderer draws it. GamePanel moves the whole
 * picture by getShakeOffset().
 *
 * Moved out of GameWorld on Dec 9, 2026.
 */
public class Effects {

    private static final int SHOT_FRAMES = 6;     // how long the tanod's shot line stays
    private static final int TRACER_FRAMES = 8;   // how long a Raider's shot stays

    private final ArrayList<Popup> popups = new ArrayList<>();
    private final ArrayList<Explosion> explosions = new ArrayList<>();
    private final ArrayList<double[]> tracers = new ArrayList<>();   // Raider shots: {fromX, fromY, toX, toY, framesLeft}

    private int shotTimer = 0;   // frames left to draw the tanod's last shot
    private double shotX, shotY;

    private double shakePower = 0;
    private int shakeFrames = 0;
    private int shakeTotal = 1;
    private final java.util.Random shakeRandom = new java.util.Random();   // its own dice, so shaking never changes the waves

    // ------------------------------------------------------------------
    // ASKING FOR AN EFFECT
    // ------------------------------------------------------------------

    /** A short floating message at (x, y). */
    public void popup(double x, double y, String text, Color color) {
        popups.add(new Popup(x, y, text, color));
    }

    /** An explosion at (x, y): a ship sank or a mine went off. */
    public void explode(double x, double y) {
        explosions.add(new Explosion(x, y));
    }

    /** Starts a screen shake (the bigger of the new and the old one). */
    public void shake(double power, int frames) {
        if (power >= shakePower * shakeFrames / (double) shakeTotal) {
            shakePower = power;
            shakeFrames = frames;
            shakeTotal = frames;
        }
    }

    /** The tanod fired at (x, y): draw the shot line for a few frames. */
    public void gunshot(double x, double y) {
        shotX = x;
        shotY = y;
        shotTimer = SHOT_FRAMES;
    }

    /** A Raider fired from (fromX, fromY) to (toX, toY). */
    public void tracer(double fromX, double fromY, double toX, double toY) {
        tracers.add(new double[]{fromX, fromY, toX, toY, TRACER_FRAMES});
    }

    // ------------------------------------------------------------------
    // EVERY FRAME
    // ------------------------------------------------------------------

    /** Ages the popups, explosions, the shot line and the shake, and removes what has finished. */
    public void update() {
        for (int i = explosions.size() - 1; i >= 0; i--) {
            explosions.get(i).update();
            if (explosions.get(i).isDone()) {
                explosions.remove(i);
            }
        }
        for (int i = popups.size() - 1; i >= 0; i--) {
            popups.get(i).update();
            if (popups.get(i).isDone()) {
                popups.remove(i);
            }
        }
        if (shotTimer > 0) {
            shotTimer--;
        }
        if (shakeFrames > 0) {
            shakeFrames--;
        }
    }

    /** Ages the Raiders' tracer shots (GameWorld calls this after the ships have moved and fired). */
    public void updateTracers() {
        for (int i = tracers.size() - 1; i >= 0; i--) {
            if (--tracers.get(i)[4] <= 0) {
                tracers.remove(i);
            }
        }
    }

    // ------------------------------------------------------------------
    // READING (for WorldRenderer and GamePanel)
    // ------------------------------------------------------------------

    /** How far to move the picture this frame. It fades out as the shake ends. */
    public double[] getShakeOffset() {
        if (shakeFrames <= 0) {
            return new double[]{0, 0};
        }
        double strength = shakePower * shakeFrames / (double) shakeTotal;
        return new double[]{(shakeRandom.nextDouble() * 2 - 1) * strength, (shakeRandom.nextDouble() * 2 - 1) * strength};
    }

    /**
     * The live popup list. FolkloreEvents and SurvivorManager add their messages straight into it,
     * so every popup in the game is aged and drawn in one place.
     */
    public List<Popup> popupList() {
        return popups;
    }

    public List<Popup> getPopups() {
        return Collections.unmodifiableList(popups);
    }

    public List<Explosion> getExplosions() {
        return Collections.unmodifiableList(explosions);
    }

    public List<double[]> getTracers() {
        return Collections.unmodifiableList(tracers);
    }

    public int getShotTimer() {
        return shotTimer;
    }

    public double getShotX() {
        return shotX;
    }

    public double getShotY() {
        return shotY;
    }
}
