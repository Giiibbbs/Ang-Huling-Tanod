package atingdagat.economy;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Random;
import org.junit.Test;

/** isAtSea(): things on the water use the fishing reach, the rod upgrade and the line. */
public class HarvestableTest {

    @Test
    public void fishAndCratesAreAtSea() {
        Harvestable fish = new FishSchool(FishKind.values()[0], 100, 100, new Random(1));
        Harvestable crate = new SupplyCrate(ResourceType.BAMBOO, 3, 100, 100);
        assertTrue(fish.isAtSea());
        assertTrue(crate.isAtSea());
    }

    @Test
    public void nodesOnLandAreNot() {
        Harvestable node = new ResourceNode(ResourceType.BAMBOO, 5, 5, 3);
        assertFalse(node.isAtSea());
    }
}
