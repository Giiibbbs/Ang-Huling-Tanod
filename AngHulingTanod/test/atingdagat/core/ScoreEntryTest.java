package atingdagat.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.Test;

/** One line of the high-score file: reading it, writing it, and sorting. */
public class ScoreEntryTest {

    @Test
    public void aLineIsReadBack() {
        ScoreEntry e = ScoreEntry.fromLine("Gio|6|90");
        assertNotNull(e);
        assertEquals("Gio", e.getName());
        assertEquals(6, e.getNights());
        assertEquals(90, e.getPostHealth());
    }

    @Test
    public void writingThenReadingGivesTheSameEntry() {
        ScoreEntry e = ScoreEntry.fromLine(new ScoreEntry("Jaron", 4, 55).toLine());
        assertEquals("Jaron", e.getName());
        assertEquals(4, e.getNights());
        assertEquals(55, e.getPostHealth());
    }

    @Test
    public void anEndlessRunReadsBack() {
        ScoreEntry e = ScoreEntry.fromLine(new ScoreEntry("Ayla", 12, 5).toLine());
        assertNotNull(e);
        assertEquals(12, e.getNights());
    }

    @Test
    public void damagedLinesAreRejected() {
        assertNull("missing column", ScoreEntry.fromLine("Gio|6"));
        assertNull("not a number", ScoreEntry.fromLine("Gio|six|90"));
        assertNull("no name", ScoreEntry.fromLine(" |6|90"));
        assertNull("negative nights", ScoreEntry.fromLine("Gio|-1|90"));
        assertNull("negative health", ScoreEntry.fromLine("Gio|6|-5"));
        assertNull("empty line", ScoreEntry.fromLine(""));
    }

    @Test
    public void moreNightsSortFirstThenMoreHealth() {
        List<ScoreEntry> list = new ArrayList<>();
        list.add(new ScoreEntry("C", 3, 90));
        list.add(new ScoreEntry("A", 7, 10));
        list.add(new ScoreEntry("B", 7, 50));
        Collections.sort(list);
        assertEquals("B", list.get(0).getName());   // 7 nights, more health
        assertEquals("A", list.get(1).getName());   // 7 nights, less health
        assertEquals("C", list.get(2).getName());   // fewer nights
    }

    @Test
    public void nightsTextShowsEndless() {
        assertEquals("5/" + Constants.TOTAL_NIGHTS, new ScoreEntry("X", 5, 1).getNightsText());
        assertTrue(new ScoreEntry("X", Constants.TOTAL_NIGHTS + 3, 1).getNightsText().contains("endless"));
    }
}
