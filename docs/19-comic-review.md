# 19 - Comic review (Demo section 2), line by line

Not a summary. This is a **review sheet** for section 2 of `docs/17-demo-script.md`. Study order: A (where things are) → B (the story in plain words) → C (keys and transition, slowly) → D (IntroScene walk) → E (questions).

---

## A. WHERE TO SEE IT (open these in NetBeans)

Press **Ctrl+Shift+O** (Go to File) and type the file name.

| What | File | Lines |
|---|---|---|
| The comic class | `ui/IntroScene.java` | whole file (195 lines) |
| Pictures | `res/intro/panel1.png` ... `panel6.png` | (Projects tree: `src > atingdagat > res > intro`) |
| Constants (time, fade, zoom) | `IntroScene.java` | 32–34 |
| Fonts | `IntroScene.java` | 36–39 |
| `ENGLISH[]` and `FILIPINO[]` text | `IntroScene.java` | 42–57 |
| Variables `panels`, `index`, `timer`, `finished` | `IntroScene.java` | 59–62 |
| Constructor (loads 6 pictures) | `IntroScene.java` | 64–68 |
| `load()` safe file reader | `IntroScene.java` | 71–82 |
| `update()` the clock | `IntroScene.java` | 89–97 |
| `next()` and `skip()` | `IntroScene.java` | 100–111 |
| `draw()` fade, zoom, captions | `IntroScene.java` | 113–165 |
| `drawCentered()` and `wrap()` | `IntroScene.java` | 167–194 |
| Comic is created | `core/GamePanel.java` | 51 |
| Starting state is INTRO | `core/GamePanel.java` | 41 |
| Keyboard turned on | `core/GamePanel.java` | 71 and 75–82 |
| ENTER / ESC in the comic | `core/GamePanel.java` | 166–181 (`handleKeyPress`, `case INTRO`) |
| ENTER at the menu starts the game | `core/GamePanel.java` | 182–183 (`case MENU`) |
| `newGame()` | `core/GamePanel.java` | 336–339 |
| Timer ticks `update()` | `core/GamePanel.java` | 145–148, `update()` at 301–306 |
| Comic is drawn | `core/GamePanel.java` | `drawGame` 372–375 |
| The states list | `core/GameState.java` | `INTRO`, `MENU`, `PLAY`, ... |

*(Line numbers can shift by a few if you edit; use Ctrl+F on the method name.)*

---

## B. THE STORY IN PLAIN WORDS (read this first)

The comic is a **flipbook**:
1. There are 6 pictures and 6 captions.
2. A number called `index` says which page you are on (0 to 5).
3. A number called `timer` counts how long this page has been showing.
4. When `timer` reaches 420 (7 seconds), flip to the next page.
5. ENTER flips early. ESC throws the book away (skip).
6. After the last page, the book says "I'm finished", and the game shows the menu.

Everything else (fade, zoom, caption box) is **decoration** drawn on top of those 6 ideas.

---

## C. HOW ENTER / ESC WORK, AND HOW IT REACHES THE GAME (slowly)

### The simplest picture: a school bell system

- **The window** is a school.
- **`GamePanel`** is the classroom with the bell.
- **`KeyListener`** is the person standing at the bell, waiting.
- **A key press** is a student pressing the bell.
- **`handleKeyPress`** is the teacher who hears it and decides what to do **depending on which class period (state) it is**.

### The big idea: ONE variable controls everything

At `GamePanel.java` line 41:
```java
private GameState state = GameState.INTRO;
```
`state` says which "screen" the game is on right now. The possible values (an `enum`) are:
`INTRO` (comic), `MENU`, `PLAY`, `HELP`, `PAUSE`, `NAME`, `GAME_OVER`, `VICTORY`.

Every frame, the game looks at `state` and decides what to do. **Changing `state` is the "transition"**. There is nothing else to it. No loading screen, no animation.

### Step by step: what happens when you press ENTER during the comic

| # | What happens | Where |
|---|---|---|
| 1 | You press ENTER. Swing notices (because the panel is focusable and has a `KeyListener`). | `GamePanel` lines 71, 75 |
| 2 | Swing calls `keyPressed(e)`. `e.getKeyCode()` gives the key number. | line 77–78 |
| 3 | `keyPressed` calls `handleKeyPress(code)`. | line 82 |
| 4 | `handleKeyPress` does `switch (state)`. The state is `INTRO`, so it jumps to `case INTRO:`. | line 171–172 |
| 5 | Code is ENTER, so `intro.next()` runs. This only changes `index++` and `timer = 0` inside `IntroScene`. | line 176; `IntroScene` 100–106 |
| 6 | Then `if (intro.isFinished()) state = MENU;` checks if it was the last page. If not, nothing changes. | line 178–180 |
| 7 | At the next tick (1/60 s later), `drawGame` sees `state == INTRO` and calls `intro.draw(g)`, drawing the **new** panel. | line 372–375 |

**ESC is the same path.** Step 5 becomes `intro.skip()` (sets `finished = true`), so step 6 is true and `state = MENU`.

### Step by step: what happens when time runs out (no key pressed)

| # | What happens | Where |
|---|---|---|
| 1 | The `Timer` ticks 60 times a second and calls `update()`. | line 145–148 |
| 2 | `update()` sees `state == INTRO`, so it calls `intro.update()`. | line 303–304 |
| 3 | `intro.update()` does `timer++`. At 420, it calls `next()`. | `IntroScene` 89–96 |
| 4 | After the last page, `finished = true`. `update()` sets `state = MENU`. | line 305–307 |

### From the menu to the game

At the menu (`case MENU`, line 182), ENTER calls `newGame()`:
```java
private void newGame() {
    world = new GameWorld(map);       // builds the entire game, night 1
    state = GameState.PLAY;           // from now on, update() runs the real game
}
```

### The full path in one line

```
Launch -> state = INTRO -> (ENTER/ESC or time out) -> state = MENU -> (ENTER) -> newGame() -> state = PLAY
```

### Two things people confuse

- **`keyPressed` does not draw anything.** It only changes variables. The drawing happens in the next frame, in `drawGame`.
- **`IntroScene` doesn't know about keys.** It only has `next()` and `skip()`. `GamePanel` is the one that listens to the keyboard and calls them. That's good design: the comic class has one job (the comic), and the panel handles input.

### Why it might not work (if the teacher asks "what if the keys do nothing?")
The panel needs focus. `setFocusable(true)` (line 71) allows it, and `requestFocusInWindow()` (line 152, in `start()`) takes it.

---

## D. INTROSCENE, WALKED IN ORDER (the 10 things to know)

1. **Imports** (1–14): `package` is the folder; each `import` borrows a tool. `ImageIO` reads the PNG, `InputStream` brings the bytes, `BufferedImage` holds the picture, `IOException` is the file-error alarm, `ArrayList` grows for caption lines, `Graphics2D` is the pen, `AlphaComposite` is transparency.
2. **Constants** (32–39): `private static final` = only this class, one copy, never changes. `PANEL_FRAMES = 420` (7 s at 60 FPS), `FADE_FRAMES = 40`, `ZOOM = 0.06`. Four `Font` constants are made once, not 60 times a second.
3. **Text arrays** (42–57): `ENGLISH[]` and `FILIPINO[]`, same index = same panel. The images contain no text.
4. **Variables** (59–62): `panels` (array sized by `ENGLISH.length`, so they can't go out of sync), `index`, `timer`, `finished`.
5. **Constructor** (64–68): runs once on `new IntroScene()`. A `for` loop builds `panel1.png` to `panel6.png` (`i + 1`, since arrays start at 0 but file names at 1) and stores each result from `load()`.
6. **`load()`** (71–82): `getResourceAsStream` opens the file from inside the project; `null` check for missing file; `ImageIO.read` turns bytes into a picture; `catch (IOException)` for a bad file; try-with-resources closes the file by itself. Both failures return `null`.
7. **`update()` / `next()` / `skip()`** (89–111): `timer++` every frame; at 420 call `next()`; `next()` does `index++`, `timer = 0`, and sets `finished` after the last panel; `skip()` sets `finished`.
8. **`draw()` layers** (113–165): black background → picture (fade + zoom) → title on the last panel → dark band with captions → small hint.
9. **Fade** (122–124): `fade = min(1, timer / 40.0)`; `AlphaComposite` sets how see-through the next drawing is. Save the old composite and restore it afterwards (line 123 and 139), or the captions would be see-through too. `(double)` avoids integer division giving 0.
10. **Zoom** (130–137): crop a smaller center rectangle (`cropW = w / zoom`), center it (`sx`, `sy`), and stretch it to 640x360. Bigger `zoom` = smaller crop = looks closer. Max 6%.

And the helpers:
- **`drawCentered`** (167–174): `x = (640 - textWidth) / 2` centers the text; it draws the text in black 1 pixel off first as a shadow.
- **`wrap`** (177–194): split the sentence into words; add words to the current line until it is wider than 600 px, then start a new line; return the lines in an `ArrayList`.

---

## E. QUESTIONS TO PRACTICE (cover the answers)

**Tier 1: likely**
1. Which file is the comic and where are the pictures?
   *`ui/IntroScene.java`; `res/intro/panel1.png` to `panel6.png`.*
2. Why is there no text in the pictures?
   *The code draws the captions from `ENGLISH[]` and `FILIPINO[]`: a typo is a one-line fix and we can have two languages.*
3. What happens if a picture is missing?
   *`load()` returns `null`, `draw()` fills a dark-blue rectangle, the caption still shows, no crash.*
4. How do ENTER and ESC work?
   *`GamePanel` has a `KeyListener`; `keyPressed` calls `handleKeyPress`; a `switch` on `state`; in `INTRO`, ENTER calls `intro.next()` and ESC calls `intro.skip()`.*
5. How does the comic go to the game?
   *When `isFinished()` is true, `state = MENU`; at the menu, ENTER calls `newGame()` which makes a new `GameWorld` and sets `state = PLAY`.*

**Tier 2: if he digs**
6. How did you make the fade? *`AlphaComposite`, alpha = `timer / 40`, capped at 1 with `Math.min`.*
7. How did you make the zoom? *Crop a smaller center rectangle and stretch it, growing to 6%.*
8. Why `(double)` in the fade line? *Int divided by int is an int, so the result would be 0.*
9. Why save and restore `old` composite? *Otherwise everything drawn after, like the captions, stays transparent.*
10. How long is each panel? *420 frames; at 60 FPS that is 7 seconds.*
11. What is try-with-resources? *The file closes by itself when the block ends, even if there's an error.*
12. Why `private static final`? *Only this class uses it, one shared copy, never changes.*
13. Why are the fonts constants? *`draw` runs 60 times a second; creating fonts there would waste memory.*
14. What is a constructor? *A method with the class name that runs once at `new`. Here it loads the six pictures.*
15. What is an enum? *A fixed list of names. `GameState` lists the screens: INTRO, MENU, PLAY...*

**Tier 3: traps**
16. "Does the comic have a shake effect?" *No. The shake is in `GameWorld.addShake` and is used while playing. The comic has a fade and a slow zoom.*
17. "Who made the pictures?" *AI image tool; Jaron wrote the prompts; it's listed in `CREDITS.md`.*
18. "Why does the comic not know about the keyboard?" *Each class has one job. `GamePanel` handles input and calls `next()` or `skip()`.*
19. "What if the player presses keys during the comic and the panel loses focus?" *`setFocusable(true)` and `requestFocusInWindow()` in `start()`; clicking also requests focus.*

---

## F. 20-MINUTE REVIEW PLAN

1. Read B (2 min).
2. Read the two tables in C (5 min). Then close the file and say the path out loud: "INTRO, ENTER or time, MENU, ENTER, newGame, PLAY".
3. Open `IntroScene.java` and `GamePanel.java` and find every row of section A (8 min).
4. Cover the answers in E and answer Tier 1 and Tier 2 aloud (5 min).
