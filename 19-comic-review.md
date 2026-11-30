# 19 - Comic (Demo section 2): 10 parts, each one separate

Each part has the same four boxes, so you can study one part at a time:
- **WHERE:** file and line numbers to open (Ctrl+Shift+O in NetBeans to open a file by name; Ctrl+F for a method).
- **WHAT IT IS:** the plain-words meaning.
- **SAY TO SIR:** what you say, in Taglish, as if he is in front of you.
- **IF HE ASKS:** the likely follow-up and the short answer.

Files: `ui/IntroScene.java` (called **IS**) and `core/GamePanel.java` (called **GP**). Pictures: `res/intro/panel1.png` to `panel6.png`.
*(Line numbers can shift a little if you edit. Use Ctrl+F on the method name.)*

---

## PART 1. The comic and its files (overview)

**WHERE:** IS lines 16-30 (the comment at the top), the whole `IntroScene.java`; pictures in `src > atingdagat > res > intro`.

**WHAT IT IS:** The comic is a flipbook: 6 pictures + 6 captions. One class, `IntroScene`, runs it. The pictures have **no text**; the code draws the captions.

**SAY TO SIR:** "Sir, bago po ang menu, may anim na panel na comic. Ang code po ay nasa `IntroScene.java`, at ang mga larawan ay nasa `res/intro`, `panel1` hanggang `panel6`. Walang text sa loob ng larawan. Ang caption ay dinodrowing ng code, kaya kung may typo, isang linya lang ang babaguhin."

**IF HE ASKS:** *"Who made the pictures?"* "AI image tool po, si Jaron ang nag-prompt. Nakalista sa `CREDITS.md`."

---

## PART 2. Imports (the top of the file)

**WHERE:** IS lines 1-14.

**WHAT IT IS:** `package` = the folder this file lives in (`atingdagat.ui`). Each `import` borrows one tool:

| Import | Plain meaning | Used for |
|---|---|---|
| `atingdagat.core.Constants` | our shared numbers | screen size 640x360 |
| `Graphics2D` | the pen and canvas | every `g.drawImage`, `g.fillRect` |
| `BufferedImage` | one picture in memory | the 6 panels |
| `InputStream` | pipe of bytes from a file | opening the PNG |
| `ImageIO` | reads a PNG and builds the picture | `ImageIO.read(in)` |
| `IOException` | the alarm when a file can't be read | the `catch` |
| `ArrayList` | a list that grows | caption lines in `wrap` |
| `AlphaComposite` | transparency | the fade |
| `Color`, `Font`, `FontMetrics` | colors, text style, text measuring | captions |
| `RenderingHints` | quality settings | smooth scaling |

Why bytes? A file is only numbers (bytes). `InputStream` brings the raw bytes; `ImageIO` understands the PNG format and turns them into a picture.

**SAY TO SIR:** "Ang `package` po ay ang folder ng file, `ui`. Ang mga `import` ay mga tool na hinihiram namin: `InputStream` para sa bytes ng file, `ImageIO` para gawing larawan, `BufferedImage` para hawakan ito sa memory, `Graphics2D` para sa drawing."

**IF HE ASKS:** *"What is an import?"* "Para magamit ang class mula sa ibang package nang hindi isinusulat ang buong pangalan."

---

## PART 3. Constants and fonts

**WHERE:** IS lines 32-34 (numbers), 36-39 (fonts).

**WHAT IT IS:**
```java
private static final int PANEL_FRAMES = 420;   // 7 seconds at 60 FPS
private static final int FADE_FRAMES = 40;     // fade-in length
private static final double ZOOM = 0.06;       // 6% zoom
private static final Font CAPTION = new Font("SansSerif", Font.BOLD, 12);
```
- `final` = never changes. `static` = one shared copy. `private` = only this class uses it.
- `UPPER_CASE` names tell you at a glance it's a constant.
- Fonts are made **once** here, not inside `draw` (which runs 60 times a second).
- `"SansSerif"` is a logical font: Java picks a clean font that exists on any computer.

**SAY TO SIR:** "Ang bawat panel po ay 420 frames, 7 segundo sa 60 FPS. `private static final` po ito kasi sa class na ito lang ginagamit, iisang kopya, at hindi nagbabago. Ang mga font ay isang beses lang ginagawa, hindi bawat frame."

**IF HE ASKS:** *"Why constants and not just 420?"* "Para malinaw kung ano ang numero, at isang lugar lang ang papalitan."

---

## PART 4. The text arrays and the variables

**WHERE:** IS lines 42-57 (arrays), 59-62 (variables).

**WHAT IT IS:**
- `ENGLISH[]` and `FILIPINO[]`: two `String` arrays, 6 entries each. Same number = same panel (`ENGLISH[0]` and `FILIPINO[0]` go with panel 1).
- The four variables are the comic's memory:
```java
private final BufferedImage[] panels = new BufferedImage[ENGLISH.length];  // 6 slots, null if file missing
private int index = 0;            // which panel (0 to 5)
private int timer = 0;            // frames on this panel
private boolean finished = false; // is the comic over?
```
- `panels` is sized by `ENGLISH.length`, so the text and the pictures can never get out of sync.

**SAY TO SIR:** "Ang caption po ay galing sa dalawang array, English at Filipino. Ang `index` ang nagsasabi kung anong panel, ang `timer` ay bilang ng frames, at ang `finished` ay `true` kapag tapos na ang comic."

**IF HE ASKS:** *"Why index from 0?"* "Kasi mula 0 ang array sa Java."

---

## PART 5. The constructor and `load()` (loading the pictures)

**WHERE:** IS lines 64-68 (constructor), 71-82 (`load`).

**WHAT IT IS:**
```java
public IntroScene() {
    for (int i = 0; i < panels.length; i++) {
        panels[i] = load("/atingdagat/res/intro/panel" + (i + 1) + ".png");
    }
}
```
- A constructor runs once when the object is made (`new IntroScene()`, GP line 51).
- The loop builds `panel1.png` to `panel6.png`. `i + 1` because file names start at 1 but arrays at 0.
```java
try (InputStream in = IntroScene.class.getResourceAsStream(path)) {
    if (in == null) { ...; return null; }     // file missing
    return ImageIO.read(in);                   // bytes -> picture
} catch (IOException e) { ...; return null; }  // file damaged
```
- `getResourceAsStream` opens the file from **inside the project**, so it works in the JAR and on another PC.
- Try-with-resources closes the file by itself.
- Both failures return `null`. Later, `draw` paints a dark-blue placeholder. The game never crashes.
- Loading everything once at startup avoids slowdowns during the comic.

**SAY TO SIR:** "Sa constructor po, may `for` loop na nilo-load ang anim na larawan. Sa `load()`, `getResourceAsStream` at `ImageIO.read` ang ginagamit. Kapag nawawala o sira ang file, `null` ang ibinabalik at dark-blue na placeholder ang ipapakita, kaya hindi nagka-crash."

**IF HE ASKS:** *"What is try-with-resources?"* "Kusang nagsasara ang file paglabas ng block, kahit may error."

---

## PART 6. The clock: `update`, `next`, `skip`

**WHERE:** IS lines 84-86 (`isFinished`), 89-97 (`update`), 100-106 (`next`), 109-111 (`skip`).

**WHAT IT IS:**
```java
public void update() { if (finished) return; timer++; if (timer >= PANEL_FRAMES) next(); }
public void next()   { index++; timer = 0; if (index >= panels.length) finished = true; }
public void skip()   { finished = true; }
```
- `update()` is called 60 times a second. It adds 1 to `timer`. At 420, it calls `next()`.
- `next()` goes to the next panel and **resets the timer** (so the new panel gets its own fade and 7 seconds). After the 6th panel, `finished = true`.
- `skip()` finishes the comic at once (the ESC key).
- `isFinished()` is a getter: `finished` is private, so others read it through this method (encapsulation).

**SAY TO SIR:** "Bawat frame po, dinadagdagan ang `timer`. Pag umabot sa 420, `next()`. Sa `next()`, tumataas ang `index` at nire-reset ang `timer`. Kapag lampas na sa huling panel, `finished = true`."

**IF HE ASKS:** *"Why `timer = 0` in `next`?"* "Para magsimula ulit ang fade at ang 7 segundo ng bagong panel."

---

## PART 7. Drawing the picture: the fade and the zoom

**WHERE:** IS lines 113-139.

**WHAT IT IS:** `draw` repaints the whole screen every frame.
1. Guard (114): if finished, do nothing.
2. Black background (117-118).
3. **Fade** (122-124):
```java
double fade = Math.min(1.0, timer / (double) FADE_FRAMES);   // 0 to 1 in the first 40 frames
Composite old = g.getComposite();                              // save
g.setComposite(AlphaComposite.getInstance(SRC_OVER, (float) fade));
```
   `(double)` is needed: int / int would be 0. `Math.min` stops it at 1. The old composite is restored on line 139, or the captions would be see-through too.
4. **Placeholder** (126-128): if `pic == null`, a dark-blue rectangle.
5. **Zoom** (130-137): the picture is not enlarged. We **crop a smaller center rectangle and stretch it to 640x360**:
```java
double zoom = 1.0 + ZOOM * timer / PANEL_FRAMES;   // 1.00 up to 1.06
int cropW = (int) (w / zoom);                       // smaller crop as zoom grows
int sx = (w - cropW) / 2;                           // keep it centered
g.drawImage(pic, 0, 0, 640, 360,  sx, sy, sx + cropW, sy + cropH, null);
```
   First four numbers = where on the screen. Next four = which part of the picture.

**SAY TO SIR:** "Ang fade po ay `AlphaComposite`, ang alpha ay `timer` na hinati sa 40 frames, mula 0 hanggang 1. Ang zoom ay hindi paglaki ng larawan: kumukuha kami ng mas maliit na gitnang bahagi at ini-stretch sa buong screen, at lumiliit ang kuha habang tumatagal."

**IF HE ASKS:** *"Does the comic shake?"* "Wala po. Fade at slow zoom lang. Ang shake ay nasa `GameWorld`, habang naglalaro."

---

## PART 8. Captions, title, hint and the helpers

**WHERE:** IS lines 141-165 (rest of `draw`), 167-174 (`drawCentered`), 177-194 (`wrap`).

**WHAT IT IS:**
- **Title** (142-145): only on the last panel (`index == panels.length - 1`), gold text that fades in.
- **Caption band** (148-158): a semi-transparent black strip (`alpha 150`) at the bottom so text is readable on any picture; English lines in white, the Filipino line in gold italic. A for-each loop draws each wrapped line, `y += 15` moves down each time.
- **Hint** (161-164): "3/6 ENTER next ESC skip", right-aligned with `640 - textWidth - 6`.
- **`drawCentered`**: `x = (640 - textWidth) / 2` using `FontMetrics`; draws a black copy 1 pixel off first as a shadow.
- **`wrap`**: split the sentence into words, add words to a line until it is wider than 600 px, then start a new line; returns an `ArrayList<String>` because the number of lines is not known in advance.

**SAY TO SIR:** "Ang caption po ay nasa semi-transparent na itim na band para mabasa sa kahit anong larawan. Ang `wrap` ay pinuputol ang pangungusap sa mga linya na hindi lalampas sa 600 pixels, at ang `drawCentered` ay inilalagay sa gitna ang text."

**IF HE ASKS:** *"Why ArrayList in wrap?"* "Hindi namin alam kung ilang linya ang kakailanganin, kaya lumalaking list."

---

## PART 9. How ENTER and ESC register

**WHERE:** GP lines 71 (`setFocusable`), 75-82 (the `KeyListener`), 151-153 (`start` takes focus), 166-181 (`handleKeyPress`, `case INTRO`).

**WHAT IT IS:** `IntroScene` does not read the keyboard. `GamePanel` does:
1. `setFocusable(true)` and `requestFocusInWindow()`: the panel can receive keys.
2. `addKeyListener(new KeyAdapter() {...})`: a listener is a doorbell. `KeyAdapter` has empty versions of every key method; we override `keyPressed` only.
3. `keyPressed` gets `e.getKeyCode()` (ENTER = `KeyEvent.VK_ENTER`) and calls `handleKeyPress(code)`.
4. `switch (state)` picks what the key means on **this** screen:
```java
case INTRO:
    if (code == KeyEvent.VK_ESCAPE) { intro.skip(); }
    else if (code == KeyEvent.VK_ENTER || code == KeyEvent.VK_SPACE) { intro.next(); }
    if (intro.isFinished()) { state = GameState.MENU; }
    break;
```
The key code only changes variables. The picture changes on the next frame.

**SAY TO SIR:** "May `KeyListener` po ang `GamePanel`. Kapag may pinindot, `keyPressed` ang tinatawag, tapos `handleKeyPress`, at `switch` kami batay sa `state`. Sa INTRO, ang ENTER ay `next()` at ang ESC ay `skip()`."

**IF HE ASKS:** *"What if the keys do nothing?"* "Kailangan ng focus: `setFocusable(true)` at `requestFocusInWindow()`."

---

## PART 10. The transition to the game

**WHERE:** GP line 41 (`state = INTRO`), 301-307 (`update`), 182-183 (`case MENU`), 336-339 (`newGame`), 372-375 (`drawGame`); `core/GameState.java` (the enum).

**WHAT IT IS:** The game is a TV with channels. One variable, `state`, says which one: `INTRO`, `MENU`, `PLAY`, ... (an `enum`).
```
Launch -> INTRO --(comic finished)--> MENU --(ENTER)--> newGame() --> PLAY
```
- **INTRO to MENU:** when `intro.isFinished()` is true (ESC, ENTER on the last page, or the 7-second timer on the last page): `state = GameState.MENU;`. Checked both in `handleKeyPress` and in `update()`.
- **MENU to PLAY:** ENTER at the menu calls
```java
private void newGame() {
    world = new GameWorld(map);      // builds a brand-new game, night 1
    state = GameState.PLAY;          // update() now runs the real game
}
```
- Every frame, `drawGame` looks at `state`: INTRO draws the comic, otherwise it draws the world.
- There is no animation between screens: changing the variable *is* the transition. The `GameWorld` does not exist until ENTER at the menu.

**SAY TO SIR:** "Para pong TV na may channel ang game. Iisang variable ang nagsasabi kung anong screen: ang `state`, isang `enum`. Kapag tapos na ang comic, `state = MENU`. Sa menu, kapag ENTER, tatawagin ang `newGame()` na gumagawa ng bagong `GameWorld` at nagse-set ng `state = PLAY`. Pagbabago lang ng variable ang transition."

**IF HE ASKS:** *"Why an enum and not Strings?"* "Mahuhuli ng compiler ang typo, hindi puwedeng mag-imbento ng halaga."
*"When is the game created?"* "Sa `newGame()` po, hindi pa bago iyon."

---

## QUICK DRILL (cover everything above)

Say the answer out loud, then check:
1. Which file is the comic? (Part 1)
2. Where are the pictures, and why no text in them? (1)
3. Why bytes, and what do `InputStream` and `ImageIO` each do? (2)
4. What does `private static final` mean? (3)
5. How many frames per panel, and how many seconds? (3: 420, 7)
6. How are the six pictures loaded, and why `i + 1`? (5)
7. What happens if a picture is missing? (5)
8. What does `next()` reset, and why? (6)
9. How is the fade made? How is the zoom made? (7)
10. Who reads ENTER and ESC, and what do they call? (9)
11. What variable decides the screen, and what are its first three values? (10)
12. Where is the game created? (10: `newGame()`)

Traps: the comic has **no shake** (shake is in `GameWorld`). The key `switch` is in `handleKeyPress`, and `keyPressed` only forwards to it.
