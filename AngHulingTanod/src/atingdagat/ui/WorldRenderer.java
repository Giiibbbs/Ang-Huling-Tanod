package atingdagat.ui;

import atingdagat.core.Constants;
import atingdagat.core.GameWorld;
import atingdagat.defense.Defense;
import atingdagat.defense.Durable;
import atingdagat.defense.Mine;
import atingdagat.defense.Net;
import atingdagat.economy.Harvestable;
import atingdagat.economy.ResourceNode;
import atingdagat.economy.ResourceType;
import atingdagat.entities.Bangka;
import atingdagat.entities.Beam;
import atingdagat.entities.Flare;
import atingdagat.entities.GlowSource;
import atingdagat.entities.Player;
import atingdagat.entities.Survivor;
import atingdagat.entities.Warship;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.List;

/**
 * WorldRenderer.java
 *
 * Draws the game world: the island, the sea, defenses, ships, people, the darkness and the lights.
 * It only READS the world (through GameWorld's getters) and never changes it. GameWorld decides
 * what happens; WorldRenderer decides how it looks. The HUD is drawn on top of this by Hud.
 *
 * This code used to be the draw methods at the bottom of GameWorld. It was moved here on Dec 9, 2026
 * so GameWorld can focus on the rules of the game.
 */
public class WorldRenderer {

    private static final Font LABEL_FONT = new Font("SansSerif", Font.BOLD, 9);
    private static final BasicStroke THIN = new BasicStroke(1f);
    private static final BasicStroke SHOT = new BasicStroke(1.5f);
    private static final BasicStroke RING = new BasicStroke(3f);

    private final NightOverlay overlay = new NightOverlay();   // the darkness layer with the lit cones cut out

    /** Draws the whole world, back to front: ground, things on it, darkness, then effects on top. */
    public void draw(Graphics2D g, GameWorld world, int frameCount) {
        double darkness = world.getDarkness();
        Player player = world.getPlayer();
        Beam beam = world.getBeam();

        // 1. The ground, and everything standing on it (later = drawn on top)
        world.getMap().draw(g, frameCount);
        for (ResourceNode node : world.getNodes()) {
            node.draw(g, frameCount);
        }
        world.getSea().draw(g, frameCount);
        for (Defense d : world.getDefenses()) {
            d.draw(g, frameCount);
        }
        world.getPunso().draw(g, frameCount);
        for (Bangka boat : world.getBoats()) {
            boat.draw(g, frameCount);
        }
        world.getPost().draw(g, frameCount, !world.getRadio().isSilent());
        for (Survivor sv : world.getSurvivors()) {
            sv.draw(g, frameCount);
        }
        world.getLighthouse().draw(g, darkness > 0.5);
        player.draw(g, frameCount);
        for (Warship ship : world.getShips()) {
            ship.draw(g, darkness);
            drawShipFeel(g, ship, beam, world.getFrame());
        }

        // 2. Where the chosen building would go (day only)
        if (world.getTool() != GameWorld.Tool.HARVEST && !world.getCycle().isNight()) {
            drawBuildGhost(g, world);
        }

        // 3. The darkness, and the light inside it
        List<GlowSource> glows = world.getGlowSources();
        overlay.draw(g, beam, darkness, glows);
        if (darkness > 0.01) {
            Composite old = g.getComposite();
            g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, (float) darkness));
            beam.drawLight(g);
            for (GlowSource glow : glows) {
                NightOverlay.drawWarmth(g, glow);
            }
            g.setComposite(old);
        }

        // 4. Effects on top of the darkness, so they are always seen
        int shotTimer = world.getShotTimer();
        if (shotTimer > 0) {   // the tanod's gunshot
            g.setColor(new Color(255, 235, 150, 60 + shotTimer * 25));
            g.setStroke(SHOT);
            g.drawLine((int) player.getX(), (int) player.getY() - 6, (int) world.getShotX(), (int) world.getShotY());
            g.setStroke(THIN);
        }
        for (double[] t : world.getTracers()) {   // a Raider's shot, bright for a few frames
            g.setColor(new Color(255, 170, 80, 40 + (int) t[4] * 25));
            g.setStroke(SHOT);
            g.drawLine((int) t[0], (int) t[1], (int) t[2], (int) t[3]);
            g.setStroke(THIN);
            g.setColor(new Color(255, 230, 160, 40 + (int) t[4] * 25));
            g.fillOval((int) t[0] - 3, (int) t[1] - 3, 6, 6);   // the muzzle flash shows where it is
        }
        Flare flare = world.getFlare();
        if (flare != null) {
            flare.draw(g, frameCount);
        }
        Durable repairTarget = world.getRepairTarget();
        if (repairTarget != null) {   // a green line to what you are mending, filling as the point completes
            double f = world.getRepairFraction();
            g.setColor(new Color(150, 240, 150, 150));
            g.drawLine((int) player.getX(), (int) player.getY() - 4,
                    (int) (player.getX() + (repairTarget.getCenterX() - player.getX()) * f),
                    (int) (player.getY() - 4 + (repairTarget.getCenterY() - player.getY() + 4) * f));
        }

        drawHoldRing(g, world);
        for (Explosion e : world.getExplosions()) {
            e.draw(g);
        }
        for (Popup p : world.getPopups()) {
            p.draw(g);
        }
    }

    /** A white flash when a ship is hit, and a bright ring around any ship the beam is lighting. */
    private void drawShipFeel(Graphics2D g, Warship ship, Beam beam, int frame) {
        double flash = ship.getFlash();
        if (flash > 0) {
            g.setColor(new Color(255, 255, 255, (int) (200 * flash)));
            g.fillOval((int) ship.getX() - 11, (int) ship.getY() - 8, 22, 16);
        }
        if (ship.isLit() && beam.isOn() && beam.lights(ship.getX(), ship.getY())) {
            int pulse = 120 + (int) (Math.sin(frame * 0.25) * 50);
            g.setColor(new Color(255, 240, 160, pulse));
            g.drawOval((int) ship.getX() - 15, (int) ship.getY() - 11, 30, 22);
        }
    }

    /** The ring that fills while you hold the mouse on something (and the fishing line, at sea). */
    private void drawHoldRing(Graphics2D g, GameWorld world) {
        Harvestable target = world.getHoldTarget();
        double fraction = world.getHoldFraction();
        if (target == null || fraction <= 0) {
            return;
        }
        Player player = world.getPlayer();
        if (target.isAtSea()) {   // the fishing line
            g.setColor(new Color(255, 255, 255, 120));
            g.drawLine((int) player.getX(), (int) player.getY() - 8, (int) target.getX(), (int) target.getY());
        }
        int r = 11;
        int x = (int) target.getX() - r;
        int y = (int) target.getY() - r;
        g.setStroke(RING);
        g.setColor(new Color(0, 0, 0, 110));
        g.drawOval(x, y, r * 2, r * 2);
        g.setColor(target.getType().getColor().brighter());
        g.drawArc(x, y, r * 2, r * 2, 90, (int) (-360 * Math.min(1.0, fraction)));
        g.setStroke(THIN);
    }

    /** The green (can build) or red (cannot) tile under the mouse, the reach circle, and the cost label. */
    private void drawBuildGhost(Graphics2D g, GameWorld world) {
        int mouseX = world.getMouseX();
        int mouseY = world.getMouseY();
        if (mouseX < 0 || mouseY < 0) {
            return;
        }
        int col = mouseX / Constants.TILE_SIZE;
        int row = mouseY / Constants.TILE_SIZE;
        boolean ok = world.canBuildAt(col, row);   // the rule lives in GameWorld; here we only show it
        Player player = world.getPlayer();

        // A faint circle shows how far the tanod can build.
        g.setColor(new Color(255, 255, 255, 40));
        int r = (int) Constants.BUILD_REACH;
        g.drawOval((int) player.getX() - r, (int) player.getY() - r, r * 2, r * 2);
        g.setColor(ok ? new Color(120, 255, 140, 90) : new Color(255, 90, 80, 90));
        g.fillRect(col * Constants.TILE_SIZE, row * Constants.TILE_SIZE, Constants.TILE_SIZE, Constants.TILE_SIZE);

        // What it costs and what you have, next to the cursor
        GameWorld.Tool tool = world.getTool();
        int bamboo = world.getInventory().get(ResourceType.BAMBOO);
        String label;
        if (tool == GameWorld.Tool.NET) {
            label = "Net " + Net.COST_BAMBOO + " bamboo (you have " + bamboo + ")";
        } else if (tool == GameWorld.Tool.MINE) {
            label = "Mine " + Mine.COST_NICKEL + " nickel (you have " + world.getInventory().get(ResourceType.NICKEL) + ")";
        } else if (tool == GameWorld.Tool.PANA) {
            label = "Pana tower " + Constants.PANA_COST_BAMBOO + " bamboo (you have " + bamboo + ")";
        } else {
            label = "Parol " + Constants.TORCH_COST_BAMBOO + " bamboo (you have " + bamboo + ")";
        }
        g.setFont(LABEL_FONT);
        int width = g.getFontMetrics().stringWidth(label);
        int lx = Math.min(mouseX + 12, Constants.INTERNAL_WIDTH - width - 6);
        g.setColor(new Color(0, 0, 0, 170));
        g.fillRoundRect(lx - 3, mouseY - 16, width + 6, 12, 4, 4);
        g.setColor(ok ? new Color(190, 255, 200) : new Color(255, 190, 170));
        g.drawString(label, lx, mouseY - 7);
    }
}
