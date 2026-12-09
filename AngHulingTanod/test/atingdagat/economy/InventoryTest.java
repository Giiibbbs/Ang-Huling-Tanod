package atingdagat.economy;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import atingdagat.core.Constants;
import org.junit.Test;

/** What the tanod carries. */
public class InventoryTest {

    @Test
    public void addThenGet() {
        Inventory inv = new Inventory();
        inv.add(ResourceType.BAMBOO, 10);
        assertEquals(10, inv.get(ResourceType.BAMBOO));
    }

    @Test
    public void spendingTooMuchFailsAndChangesNothing() {
        Inventory inv = new Inventory();
        inv.add(ResourceType.BAMBOO, 10);
        assertFalse(inv.spend(ResourceType.BAMBOO, 11));
        assertEquals(10, inv.get(ResourceType.BAMBOO));
    }

    @Test
    public void spendingWorks() {
        Inventory inv = new Inventory();
        inv.add(ResourceType.BAMBOO, 10);
        assertTrue(inv.spend(ResourceType.BAMBOO, 4));
        assertEquals(6, inv.get(ResourceType.BAMBOO));
    }

    @Test
    public void bambooIsCapped() {
        Inventory inv = new Inventory();
        inv.add(ResourceType.BAMBOO, 500);
        assertEquals(Constants.BAMBOO_CAP, inv.get(ResourceType.BAMBOO));
    }
}
