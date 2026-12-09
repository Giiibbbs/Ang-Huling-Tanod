package atingdagat.ui;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import atingdagat.core.Constants;
import atingdagat.core.GameWorld;
import atingdagat.map.TileMap;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.junit.Test;

/** The renderer draws without errors, and the lists it reads cannot be changed through GameWorld's getters. */
public class WorldRendererTest {

    private BufferedImage drawOnce(GameWorld world, int frame) {
        BufferedImage img = new BufferedImage(Constants.INTERNAL_WIDTH, Constants.INTERNAL_HEIGHT, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        new WorldRenderer().draw(g, world, frame);
        g.dispose();
        return img;
    }

    @Test
    public void drawsANewWorld() {
        GameWorld world = new GameWorld(new TileMap(Constants.MAP_FILE));
        BufferedImage img = drawOnce(world, 1);
        int center = img.getRGB(Constants.INTERNAL_WIDTH / 2, Constants.INTERNAL_HEIGHT / 2);
        assertTrue("something was drawn in the middle", (center >>> 24) > 0);
    }

    @Test
    public void drawsAtNightWithTheBuildGhostAndShips() {
        GameWorld world = new GameWorld(new TileMap(Constants.MAP_FILE));
        world.toggleTool(GameWorld.Tool.NET);
        drawOnce(world, 1);   // day, with the build ghost
        world.setForcedDarkness(1.0);
        for (int f = 0; f < 600; f++) {
            world.update(200, 150);
        }
        drawOnce(world, 600);   // dark, with the beam, glows and anything that has spawned
    }

    @Test
    public void theWorldsListsAreReadOnly() {
        GameWorld world = new GameWorld(new TileMap(Constants.MAP_FILE));
        try {
            world.getDefenses().clear();
            fail("getDefenses() should not let anyone change the list");
        } catch (UnsupportedOperationException expected) {
            // good: drawing code cannot change the game by accident
        }
        try {
            world.getShips().clear();
            fail("getShips() should not let anyone change the list");
        } catch (UnsupportedOperationException expected) {
            // good
        }
    }
}
