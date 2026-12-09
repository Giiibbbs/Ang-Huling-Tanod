package atingdagat.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import org.junit.Before;
import org.junit.Test;

/** The high-score table and its file. Every test uses its own temporary folder, never the player's real scores. */
public class HighScoresTest {

    private File folder;

    @Before
    public void makeFolder() throws IOException {
        folder = File.createTempFile("tanod", "");
        folder.delete();
        folder.mkdirs();
        folder.deleteOnExit();
    }

    private String fileIn(String name) {
        File f = new File(folder, name);
        f.deleteOnExit();
        return f.getPath();
    }

    private void write(String path, String... lines) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(path))) {
            for (String line : lines) {
                out.println(line);
            }
        }
    }

    @Test
    public void aMissingFileGivesAnEmptyTable() {
        HighScores table = new HighScores(fileIn("none.txt"));
        assertEquals(0, table.getTop().size());
    }

    @Test
    public void keepsOnlyTheBestFew() {
        HighScores table = new HighScores(fileIn("scores.txt"));
        for (int i = 1; i <= Constants.MAX_SCORES + 2; i++) {
            table.add(new ScoreEntry("P" + i, i, 10));
        }
        assertEquals(Constants.MAX_SCORES, table.getTop().size());
        assertEquals("best first", Constants.MAX_SCORES + 2, table.getTop().get(0).getNights());
    }

    @Test
    public void aRunWithNoNightsDoesNotQualify() {
        HighScores table = new HighScores(fileIn("scores.txt"));
        assertFalse(table.qualifies(new ScoreEntry("Zed", 0, 20)));
        assertTrue(table.qualifies(new ScoreEntry("Zed", 1, 20)));
    }

    @Test
    public void savedScoresAreLoadedAgain() {
        String path = fileIn("scores.txt");
        HighScores table = new HighScores(path);
        table.add(new ScoreEntry("Gio", 6, 90));
        table.add(new ScoreEntry("Jaron", 3, 40));
        HighScores reloaded = new HighScores(path);
        assertEquals(2, reloaded.getTop().size());
        assertEquals("Gio", reloaded.getTop().get(0).getName());
    }

    @Test
    public void damagedLinesInTheFileAreSkipped() throws IOException {
        String path = fileIn("scores.txt");
        write(path, "Gio|6|90", "garbage", "Jaron|3|40");
        assertEquals(2, new HighScores(path).getTop().size());
    }

    @Test
    public void theFolderIsCreatedWhenSaving() {
        String path = new File(new File(folder, "new-folder"), "scores.txt").getPath();
        new HighScores(path).add(new ScoreEntry("Gio", 2, 50));
        assertTrue(new File(path).exists());
    }

    @Test
    public void oldScoresAreBroughtOverOnce() throws IOException {
        String oldPath = fileIn("old.txt");
        String newPath = fileIn("new.txt");
        write(oldPath, "Gio|5|80", "Jaron|3|40");
        HighScores table = new HighScores(newPath, oldPath);
        assertEquals("read from the old file", 2, table.getTop().size());
        table.add(new ScoreEntry("Gabriel", 7, 60));
        assertEquals("the new file now has all three", 3, new HighScores(newPath).getTop().size());
    }

    @Test
    public void theOldFileIsIgnoredOnceTheNewOneExists() throws IOException {
        String oldPath = fileIn("old.txt");
        String newPath = fileIn("new.txt");
        write(oldPath, "Old|5|80");
        write(newPath, "New|2|10");
        HighScores table = new HighScores(newPath, oldPath);
        assertEquals(1, table.getTop().size());
        assertEquals("New", table.getTop().get(0).getName());
    }
}
