# 14 - Defense cheat sheet: "give me an example"

For Gio (walkthrough) and Gabriel (code). When the teacher asks for an example, find the concept below, say the one-liner, then open the file and point to it.

**Rule for the walkthrough:** Gio explains the idea and the game example. If the teacher asks "show me the code" or "why this way?", Gio says "Gabriel wrote this part, he'll show it" and Gabriel opens the file. No bluffing.

---

## 1. Class and object
- **One-liner:** A class is a blueprint, an object is one thing made from it.
- **Example:** `Skiff` is the blueprint for a small enemy ship. Every skiff on screen is a separate object made with `new Skiff(...)`.
- **Where:** `entities/Skiff.java`, and `core/ShipSpawner.java` where ships are created.

## 2. Encapsulation
- **One-liner:** Data stays private, and other classes use methods to read or change it.
- **Example:** A ship's health is private. Other code calls `damage(...)` and `getHealth()` instead of changing the number directly, so the ship also shows its hit flash and damage number.
- **Where:** `entities/Warship.java`.

## 3. Inheritance
- **One-liner:** A child class reuses everything from its parent and only adds what is different.
- **Example:** `Warship` has the shared code (moving, health, being lit). `Skiff`, `Cutter`, `Barge`, `Raider` and `Ghost` each `extends Warship` and only change speed, health, looks and special behavior.
- **Where:** `entities/Warship.java` (parent) and `entities/Skiff.java` (child, `public class Skiff extends Warship`).
- **Why not copy-paste?** Five ships times the same code means five places to fix every bug.

## 4. Abstract class
- **One-liner:** A parent class that is too general to exist alone. It forces every child to fill in the missing parts.
- **Example:** There is no such thing as "just a warship". `Warship` is `abstract`, and every child must write `drawShape` and `getName`. `Survivor` is abstract too: each person must write `act` (what they do at night).
- **Where:** `entities/Warship.java` (look for `abstract`), `entities/Survivor.java`.

## 5. Interface
- **One-liner:** A promise: "any class that has these methods can be used in this role".
- **Example:** `Defense` says "I can be damaged, destroyed, updated and drawn". `Net`, `Mine`, `PanaTower`, `Torch` and `LapuLapuStone` all `implements Defense`, so the game keeps them all in one list. `Light` is another one: the beam, the lantern, the flare and the parol can all light up a spot.
- **Where:** `defense/Defense.java`, `defense/Net.java`, `entities/Light.java`.
- **Abstract class vs interface:** abstract class = shared code plus a parent ("is a": a Skiff is a Warship). Interface = a role ("can do": a Torch can give light).

## 6. Polymorphism
- **One-liner:** One call, different behavior depending on the real object.
- **Example:** The game has one list of ships (`ArrayList<Warship>`). It loops `for (Warship ship : ships)` and calls `draw`. Each ship draws itself differently, with no `if (ship is a Skiff)` anywhere. Same with `survivor.act(...)`: Tonyo mends, Migo shoots, Ka Inday gives light.
- **Where:** `core/GameWorld.java` (search for `for (Warship ship : ships)`).

## 7. ArrayList (data structure)
- **One-liner:** An array that grows and shrinks.
- **Example:** The number of ships changes every second (they spawn and sink), so a plain array with a fixed size would not work. We use `ArrayList<Warship>`, `ArrayList<Defense>` and `ArrayList<Survivor>`. The high score table is an `ArrayList<ScoreEntry>` sorted best first.
- **Where:** `core/GameWorld.java` (top of the class), `core/HighScores.java`.

## 8. Arrays (taught in class)
- **Example:** The island is stored as a 2D array: `char[][] tiles` says what each tile is (land, water, and so on). `int[][] count` in `WavePlan` stores how many ships of each kind come on each night.
- **Where:** `map/TileMap.java`, `core/WavePlan.java`.

## 9. File I/O
- **One-liner:** The game reads and writes text files instead of having everything typed into the code.
- **Examples:**
  - `data/waves.txt`: one line per night (`night skiffs cutters barges seconds raiders ghosts`). Change a number in Notepad and the game is easier or harder. No recompiling.
  - `data/island.txt`: the map. `data/voices.txt`: the radio lines.
  - `highscores.txt`: written when you finish a run, read again when the game starts.
- **Code idea:** `BufferedReader` reads line by line, `split` cuts each line into numbers, `Integer.parseInt` turns text into numbers, and `try/catch` handles a missing or damaged file without crashing.
- **Where:** `core/WavePlan.java`, `core/HighScores.java`.

## 10. Enum
- **One-liner:** A fixed list of named choices.
- **Example:** `GameState` is MENU, PLAY, PAUSE, and so on, so the game can only be in one of them. `Twist` holds the night twists (FOG, TWO_FRONTS, STATIC...), each with a title and text. `ResourceType` holds bamboo, ore, fish and so on.
- **Where:** `core/GameState.java`, `core/Twist.java`.

## 11. The game loop
- **One-liner:** A timer runs `update()` and `repaint()` about 60 times a second. That is the whole game.
- **Example:** In `GamePanel`, `new Timer(delay, e -> { update(); repaint(); })`. `update()` moves ships, the beam, survivors and the clock. `repaint()` calls the draw code.
- **Where:** `core/GamePanel.java`.
- **Connect to class:** the lambda `e -> {...}` is the same idea as the button listener in the Swing lesson.

## 12. Events and input (taught in class)
- **Example:** Keyboard and mouse use `KeyAdapter` and `MouseAdapter` in `GamePanel`: click a lit ship to fire, X to mend, F for a flare.
- **Where:** `core/GamePanel.java`.

## 13. Composition ("has-a")
- **Example:** `GameWorld` is the "world". It has a `DayCycle`, a `ShipSpawner`, a `Beam`, a `Lighthouse` and a `Post`. Each class does one job, so `GameWorld` doesn't do everything itself.
- **Where:** `core/GameWorld.java` (top fields). See `docs/uml/uml-4-architecture.png`.

---

## Questions the teacher may ask (short answers)

| Question | Answer |
|---|---|
| Why did you use ArrayList instead of an array? | The number of ships keeps changing. An ArrayList grows and shrinks, and a plain array is fixed. |
| Why is Warship abstract? | A "generic warship" doesn't exist. The parent holds shared code and forces each ship type to say how it looks. |
| What is the difference between an abstract class and an interface? | An abstract class shares code and a family ("is a"). An interface is a promise of abilities ("can do"). |
| Where is polymorphism in your game? | `for (Warship ship : ships)` calls `draw`, and each ship draws itself differently. |
| Why text files for waves and the map? | So we can change content without recompiling. It is also our file I/O. |
| What happens if `waves.txt` is missing or damaged? | `try/catch` catches the error. Damaged lines are skipped instead of crashing the game. |
| How does the game keep running? | A Swing Timer calls `update()` and `repaint()` about 60 times per second. |
| How do you know it works? | 29 automated checks, a bot that plays the game, and a random key-and-click test with 0 crashes (see `docs/12-testing.md`). |
| Did you copy this code or use AI? | We used AI tools to help write code, docs and art, and we say so in `CREDITS.md`. We studied the parts beyond class so we can explain them. |
| What did you cut? | The Bakunawa event and a storm idea. Both are in `docs/11-future-improvements.md`. |
| What would you improve? | Sound, more enemies, the future-improvement list. |

## If you don't know an answer
Say: "I'm not sure about that detail. Let me check the code," then open the file. It's much better than guessing.
