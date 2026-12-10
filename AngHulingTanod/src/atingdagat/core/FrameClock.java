package atingdagat.core;

/**
 * FrameClock.java
 *
 * Keeps the game running at the same speed on every computer (a "fixed timestep").
 *
 * The whole game counts time in updates: a day is 75 * 60 updates, the flare cooldown is 20 * 60,
 * and so on. That only means "75 seconds" if update() really runs 60 times every second.
 * A slow laptop that can only draw 40 pictures a second would otherwise play everything in slow motion.
 *
 * So GamePanel asks this clock, many times a second, "how many updates are due right now?".
 * The clock compares the real time (System.nanoTime) with the time it has already handed out:
 * - a fast computer: usually 1 (sometimes 0), so the game still runs 60 updates a second,
 * - a slow computer: sometimes 2 or 3, so the game catches up, and only the picture is less smooth,
 * - a long freeze (the window was dragged, the laptop slept): at most maxSteps, and the rest is
 *   forgotten, so the game slows down for a moment instead of fast-forwarding through a whole night.
 *
 * It has no Swing and no drawing in it, so it can be tested by handing it made-up times.
 */
public class FrameClock {

    private final long stepNanos;   // how long one update is, in nanoseconds (1/60 of a second)
    private final int maxSteps;     // the most updates handed out at once
    private long last = -1;         // the time of the previous call (-1: not started yet)
    private long owed = 0;          // real time that has passed but has not been turned into updates yet

    /** A clock for "updatesPerSecond" updates a second, catching up at most maxSteps at a time. */
    public FrameClock(int updatesPerSecond, int maxSteps) {
        this.stepNanos = 1_000_000_000L / updatesPerSecond;
        this.maxSteps = maxSteps;
    }

    /** How many updates should run now, given the current time in nanoseconds. The first call starts the clock. */
    public int stepsFor(long now) {
        if (last < 0) {
            last = now;
            return 0;
        }
        owed += now - last;
        last = now;
        int steps = (int) (owed / stepNanos);
        if (steps > maxSteps) {
            steps = maxSteps;
            owed = 0;   // too far behind: forget the rest instead of racing to catch up
        } else {
            owed -= steps * stepNanos;
        }
        return steps;
    }
}
