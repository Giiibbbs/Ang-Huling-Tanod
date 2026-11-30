# 20 - Start and How to Play (Demo section 3): 10 parts, each one separate

Same four boxes in every part:
- **WHERE:** file and lines (Ctrl+Shift+O to open a file by name, Ctrl+F for a method).
- **WHAT IT IS:** plain words.
- **SAY TO SIR:** Taglish, in your voice.
- **IF HE ASKS:** the likely follow-up and a short answer.

Files: `core/GameState.java` (**GS**), `core/GamePanel.java` (**GP**), `ui/HelpScreen.java` (**HS**). *(Lines can shift a little; use Ctrl+F on the method name.)*

**Heads-up about the demo script:** the menu on screen says **"H - How to play"**, not F1. Both H and F1 open the page (GP line 185), so Gabriel pressing F1 works. If Gio says "F1 po" and the screen says H, say "H o F1 po, parehong gumagana."

---

## PART 1. What this section is (overview)

**WHERE:** GS (the whole file, 18 lines); GP lines 41-43, 160-164, 182-193, 303-318, 372-391, 459-476; HS (the whole file, about 130 lines).

**WHAT IT IS:** The game has **screens** (menu, help, game...). Section 3 shows two of them (MENU and HELP) and the idea that connects them all: **one variable, `state`, of type `GameState` (an enum), says which screen we are on.** The menu draws the title and the top scores. The HELP page is a text-only screen drawn over whatever was behind it.

**SAY TO SIR:** "Ito po ang main menu. Mula rito, F1 o H para sa How to Play, at ENTER para magsimula. Ang laro ay may walong state, at isa lang ang aktibo sa isang oras."

**IF HE ASKS:** *"How do you switch screens?"* "Binabago lang po ang variable na `state`. Sa bawat frame, tinitingnan ng `GamePanel` ang state para malaman kung ano ang i-uupdate at idodrowing."

---

## PART 2. The enum `GameState`

**WHERE:** GS lines 9-18.

**WHAT IT IS:**
```java
public enum GameState {
    INTRO, MENU, PLAY, HELP, PAUSE, NAME, GAME_OVER, VICTORY
}
```
An **enum** is a fixed list of names. The game is always in **exactly one** of these eight:

| State | Screen |
|---|---|
| INTRO | the opening comic |
| MENU | title screen |
| PLAY | the real game (day and night happen inside it) |
| HELP | the How to Play page |
| PAUSE | frozen game with "PAUSED" |
| NAME | typing a name for the high-score table |
| GAME_OVER | the player lost |
| VICTORY | survived night 7 |

Why an enum and not a String or a number?
- With a String, `state = "MENUU"` compiles fine and the bug shows up later. With an enum, a wrong name is a **compile error right away**.
- With a number (`state = 3`), nobody remembers what 3 means. `GameState.PAUSE` explains itself.
- A `switch` on an enum is easy to read, and the compiler can warn about a forgotten case.

**SAY TO SIR:** "Gumamit po kami ng enum na `GameState`: INTRO, MENU, PLAY, HELP, PAUSE, NAME, GAME_OVER, VICTORY. Isa lang ang state sa isang oras."

**IF HE ASKS:** *"Why enum and not String or number?"* "Kapag String po, puwedeng magkamali sa spelling at hindi iyon mahuhuli ng compiler. Sa enum, error agad. Mas madaling basahin din."

---

## PART 3. The `state` variable and `helpReturn`

**WHERE:** GP lines 41-43.
```java
private GameState state = GameState.INTRO;        // line 41: starts with the comic
private GameState helpReturn = GameState.MENU;     // line 42: where the help page goes back to
private final HelpScreen help = new HelpScreen();  // line 43: the help page object
```

**WHAT IT IS:**
- `state` is the current screen. It starts as `INTRO`, so the comic plays first.
- `helpReturn` remembers **which screen to return to** when the help page closes, because help can be opened from the menu **and** from pause (and during play). One variable fixes that: it stores where you came from.
- `help` is the object that knows how to draw the help page (Part 7).
- All three are `private`: other classes can read `state` only through `getState()` (GP near line 495).

**SAY TO SIR:** "Ang `state` ang nagsasabi kung anong screen. Ang `helpReturn` ang nag-iimbak kung saan babalik ang Help page, kasi puwedeng buksan ito mula sa menu o sa pause."

**IF HE ASKS:** *"Why not always go back to the menu?"* "Kasi kung binuksan mo ang Help habang naka-pause ang laro, dapat bumalik sa pause, hindi sa menu."

---

## PART 4. The menu screen: what is drawn

**WHERE:** GP `drawGame` lines 386-391, and `drawMenu` lines 459-476.
```java
if (state == GameState.MENU || world == null) {
    map.draw(g, frameCount);   // the island map as the background
    dim(g, 140);               // a dark see-through layer so the text is readable
    drawMenu(g);               // the title, instructions, top scores
    ...
    return;
}
```

**WHAT IT IS:**
- The menu is **not** a separate window. It is the map drawn as a background, a dark layer on top (`dim` fills the screen with black at alpha 140 of 255), then text.
- `drawMenu` writes: the title (`Constants.TITLE` = "Ang Huling Tanod"), "Press ENTER to start", "H - How to play", the slogan, and the **TOP TANODS** list.
- The top scores come from `scores.getTop()`. A `for` loop prints each `ScoreEntry`. If the list is empty, the block is skipped (`if (!top.isEmpty())`).
- `drawCenteredText(...)` centers each line: `x = (640 - textWidth) / 2`.
- No game exists yet at the menu: `world == null`. That is why the menu draws the map by itself.

**SAY TO SIR:** "Ang menu po ay mapa ang background na may dark layer, at saka dinodrowing ang title, ang mga tagubilin, at ang top scores na galing sa `highscores.txt`."

**IF HE ASKS:** *"Where do the top scores come from?"* "Sa `HighScores`, binabasa mula sa file na `highscores.txt` gamit ang `BufferedReader`, naka-sort gamit ang `Comparable`."

---

## PART 5. Menu keys: F1 / H and ENTER

**WHERE:** GP lines 182-188 (`case MENU`).
```java
case MENU:
    if (code == KeyEvent.VK_ENTER) {
        newGame();
    } else if (code == KeyEvent.VK_H || code == KeyEvent.VK_F1) {
        openHelp();
    }
    break;
```

**WHAT IT IS:** Same system as the comic: `KeyListener` calls `keyPressed`, which calls `handleKeyPress(code)` (GP line 166), which does `switch (state)`. In `MENU`:
- **ENTER** calls `newGame()`: `world = new GameWorld(map)` (a fresh game, night 1) and `state = PLAY`.
- **H or F1** calls `openHelp()`.
- The `||` means "or". Two keys, one action.
- The same key means different things in different states. ENTER starts the game in MENU, but closes the page in HELP.

**SAY TO SIR:** "Sa menu po, ang ENTER ay `newGame()`, at ang H o F1 ay `openHelp()`. Ginagamit namin ang `switch` batay sa `state`, kaya ang parehong key ay may ibang gawa sa ibang screen."

**IF HE ASKS:** *"What does `newGame()` do?"* "Gumagawa ng bagong `GameWorld` para sa gabi 1 at ginagawang PLAY ang state."

---

## PART 6. `openHelp()`: open and remember

**WHERE:** GP lines 160-164.
```java
private void openHelp() {
    helpReturn = state;           // remember where we came from (MENU, PLAY or PAUSE)
    state = GameState.HELP;       // now show the help page
}
```

**WHAT IT IS:** Two lines. Save the current screen, then change the channel to HELP. Because it is one small method, the menu, the pause screen and the play screen all call the same `openHelp()` (GP lines 186, 198, 249). That is **code reuse**: write once, call from three places.

**SAY TO SIR:** "Ang `openHelp()` ay dalawang linya lang: iniimbak ang kasalukuyang state sa `helpReturn`, tapos ginagawang HELP ang state. Tatlong lugar ang tumatawag dito."

**IF HE ASKS:** *"Does the game keep running behind the help page?"* "Hindi po. Sa `update`, kapag hindi PLAY ang state, `return` agad (GP lines 313-315), kaya frozen ang laro."

---

## PART 7. The Help page: arrays of text

**WHERE:** HS lines 15-50 (the text), 52-78 (`draw`).
```java
private static final String[] DAY   = { "Walk close and HOLD left click on", ... };
private static final String[] NIGHT = { "Warships sail in from the sea.", ... };
private static final String[][] KEYS = { {"W A S D", "walk"}, {"Mouse", "aim and point"}, ... };
```

**WHAT IT IS:**
- All the help text lives in **arrays**. `DAY` and `NIGHT` are normal `String[]`. `KEYS` is a **2D array** (`String[][]`): each row is `{key, meaning}`.
- Why arrays? To change the instructions you edit one list; the drawing code does not change. The class comment says it: "It only draws text, so there is no state."
- `draw(Graphics2D g)` (line 52):
  1. dark overlay: `new Color(6, 10, 22, 225)` fills the screen;
  2. the title "HOW TO PLAY" in gold, size 22;
  3. the one-line goal "Survive 7 nights...";
  4. three columns: `column(g, 22, 100, "DAY: ...", DAY)`, `column(g, 226, 100, "NIGHT: ...", NIGHT)`, `keyColumn(g, 430, 100)`;
  5. a thin gold line, two tip sentences, and "Press ENTER or F1 to go back".
- The three columns sit at x = 22, 226 and 430, all starting at y = 100.

**SAY TO SIR:** "Ang How to Play page po ay `HelpScreen`. Lahat ng text ay nasa mga array, `DAY`, `NIGHT` at 2D array na `KEYS`, kaya kung may babaguhin sa instructions, isang lugar lang."

**IF HE ASKS:** *"Where is the 2D array used?"* "Sa `KEYS`, bawat row ay pares ng key at kahulugan. Ginagamit din namin ang 2D array sa mapa, `char[][] tiles`."

---

## PART 8. The Help helpers: `column`, `keyColumn`, `centered`

**WHERE:** HS lines 80-129.
```java
private void column(Graphics2D g, int x, int y, String title, String[] lines) {
    ...
    for (int i = 0; i < lines.length; i++) {
        g.drawString(lines[i], x, y + 20 + i * 16);   // each line 16 pixels lower
    }
}
```

**WHAT IT IS:**
- `column` draws a gold title, then a `for` loop draws each line, moving down 16 pixels each time (`i * 16`). It is a **method with parameters**, so one method draws both the DAY and NIGHT columns (reuse).
- `keyColumn` is the same idea for the 2D array: the key goes at `x` in gold, its meaning at `x + 70`: `KEYS[i][0]` and `KEYS[i][1]` (row `i`, column 0 or 1).
- `centered` uses `FontMetrics` to compute `x = (640 - textWidth) / 2`.
- `Font` constants `HEAD` and `BODY` (HS lines 17-18) are `private static final`, made once.

**SAY TO SIR:** "Ang `column` ay iisang method na ginagamit para sa DAY at NIGHT. May `for` loop na bumababa ng 16 pixels bawat linya. Sa `keyColumn`, `KEYS[i][0]` ang key at `KEYS[i][1]` ang kahulugan."

**IF HE ASKS:** *"Why not write each line with its own `drawString`?"* "Mas mahaba at paulit-ulit. Sa array at loop, dagdag lang ng isang linya sa array."

---

## PART 9. Showing and closing the Help page

**WHERE:** GP lines 189-193 (`case HELP`), 377-385 (`drawGame` HELP branch).
```java
case HELP:
    if (code == KeyEvent.VK_ENTER || code == KeyEvent.VK_ESCAPE || code == KeyEvent.VK_F1 || code == KeyEvent.VK_H) {
        state = helpReturn;                  // go back to where we came from
    }
    break;
```
```java
if (state == GameState.HELP) {
    if (helpReturn == GameState.MENU || world == null) { map.draw(g, frameCount); }
    else                                              { world.draw(g, frameCount); }
    help.draw(g);                            // the page on top
    return;
}
```

**WHAT IT IS:**
- Closing: ENTER, ESC, F1 or H all do `state = helpReturn`. That one line sends you back to MENU, PLAY or PAUSE.
- Drawing: first the screen **behind** (the map if we came from the menu, the game world otherwise), then `help.draw(g)` on top. Because the overlay is see-through (alpha 225), you still faintly see what is behind.
- `return;` stops `drawGame` here so nothing else is drawn over the help page.

**SAY TO SIR:** "Kapag HELP ang state, dinodrowing muna ang nasa likod, mapa o game, tapos ang help page sa ibabaw. Para lumabas, `state = helpReturn`, kaya babalik sa menu, play o pause."

**IF HE ASKS:** *"What if the player presses ESC in Help during pause?"* "Babalik sa PAUSE, kasi `helpReturn` ay PAUSE."

---

## PART 10. One state at a time: how `update` and `drawGame` use it

**WHERE:** GP `update` lines 301-318; `drawGame` lines 372-440 (the `switch (state)` at line ~407 for PAUSE, GAME_OVER, NAME, VICTORY).

**WHAT IT IS:** Each frame, the loop calls `update()` then `repaint()` (which leads to `drawGame`). Both just **look at `state`**:
- `update()`: INTRO runs the comic and returns; VICTORY runs the ending; `if (state != GameState.PLAY) return;` freezes everything else (menu, help, pause, game over). Only PLAY runs the real game logic.
- `drawGame()`: INTRO draws the comic; HELP draws the page; MENU draws the menu; otherwise it draws the HUD and the world, then a `switch (state)` adds the overlay for PAUSE ("PAUSED"), GAME_OVER ("GAME OVER"), NAME ("NEW HIGH SCORE") or VICTORY.
- This is why one variable is enough. Nothing is created or destroyed when you switch screens (except `newGame()`), the code just takes a different branch.

**SAY TO SIR:** "Sa `update` at `drawGame` ng `GamePanel`, tinitingnan lang namin kung anong state. Kapag hindi PLAY, hindi gumagalaw ang laro. Ang pause, game over, name at victory ay mga overlay na idinodrowing sa ibabaw ng laro."

**IF HE ASKS:** *"How do you tell the screens apart?"* "Gumamit po kami ng enum na `GameState`, at isa lang ang state sa isang oras."

---

## QUICK DRILL (cover everything above)

1. What variable says which screen is showing, and what is its type? (Part 3: `state`, enum `GameState`)
2. Name all eight states. (2)
3. Why an enum, not a String or number? (2)
4. What does `helpReturn` do? (3, 6)
5. How is the menu drawn? What is `dim` for? (4)
6. What do ENTER and H/F1 do in MENU? (5)
7. What are the two lines of `openHelp()`? (6)
8. Where is the help text stored, and what is `KEYS`? (7: arrays; `String[][]`)
9. What does `column` do? Why `i * 16`? (8)
10. How does Help close, and where does it go back? (9)
11. Why does the game freeze behind the menu and help? (10: `state != PLAY` returns)
12. What is drawn for PAUSE, GAME_OVER, NAME, VICTORY? (10)

Traps:
- The menu says **H**, the script says F1: both work.
- The game does **not** exist at the menu (`world == null`) until ENTER calls `newGame()`.
- `HelpScreen` has no variables that change; it only draws text.
