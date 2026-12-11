package atingdagat.economy;

/**
 * Harvestable.java
 *
 * An interface for "something you can collect by holding the mouse on it".
 * A ResourceNode (bamboo, ore) sits still. A FishSchool swims. They are very
 * different inside, but GameWorld treats them the same through this interface.
 */
public interface Harvestable {

    /** Is this point (the mouse) close enough to collect from it? */
    boolean isNear(double x, double y);

    ResourceType getType();

    /** False when there is nothing left to take right now. */
    boolean isAvailable();

    /** How long the mouse must be held on it (in frames). Most things use the number in their ResourceType. */
    default int getHoldFrames() {
        return getType().getHoldFrames();
    }

    /** Takes one portion and returns how many items the player gets. */
    int harvest();

    double getX();

    double getY();

    /**
     * Is it out on the water (a fish school, a drifting crate)? Things at sea are reached with a cast
     * line, so they use the longer fishing reach, the fishing rod upgrade and the line drawing.
     * False for everything on land, unless a class says otherwise.
     */
    default boolean isAtSea() {
        return false;
    }

    /**
     * What the popup says when the mouse is held on this but it cannot be taken right now
     * (isAvailable() is false). Most things are simply used up; the punso and the stone say more.
     */
    default String getQuietText() {
        return "Nothing left";
    }
}
