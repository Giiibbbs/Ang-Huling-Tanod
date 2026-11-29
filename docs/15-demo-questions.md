# 15 - Questions during the demo: "how did you do it, why?"

**How to use this.** The teacher will most likely ask about whatever is on screen while Gio demos. So this sheet follows the demo order. For each moment: what's on screen, how it works (say it in 2 or 3 sentences), why we did it that way, and which file to open. The long explanation for each one is in `docs/03-code-guide.md` (the section number is given).

**You do not need to explain every function.** Know the story of each moment below. If the question is about a detail, say "let me open it", and use the search in NetBeans (Ctrl+F) on the name in the "Show" line.

---

## 1. Start: the comic, the menu, the game states
- **How:** The game is always in one state (INTRO, MENU, PLAY, HELP, PAUSE, NAME, GAME_OVER, VICTORY). `GamePanel` looks at the state and decides what to update and draw. The comic is `IntroScene`, which shows six PNG panels with a fade and a slow zoom.
- **Why:** An enum stops the game from being in two states at once, and each screen stays a small, separate piece of code.
- **Show:** `core/GameState.java`, `core/GamePanel.java`, `ui/IntroScene.java`. (docs/03 sections 3 and 28i)

## 2. The game keeps running: the game loop
- **How:** A Swing `Timer` fires about 60 times a second. Each time it calls `update()` (move everything) and `repaint()` (draw everything).
- **Why:** Games need to keep moving even when you press nothing. Updating and drawing are separated, so the logic doesn't depend on the screen.
- **Show:** `core/GamePanel.java` (search `new Timer`). (section 1)

## 3. The screen looks pixelated and scales: the small screen
- **How:** The game draws on a small 640x360 picture and then scales it up to the window.
- **Why:** It keeps the pixel-art look and the same game rules at any window size.
- **Show:** `core/GamePanel.java`, `paintComponent`. (section 2)

## 4. Prepare: walking and harvesting
- **How:** You hold the mouse on a bamboo grove, ore vein or fish. A ring fills, and when it is full you get one unit. Fish move, so you have to follow them with the cursor.
- **Why:** Clicking was too easy. Holding and running out of resources make the day a decision.
- **Code idea:** Every resource is one line in the `ResourceType` enum (name, hold time, yield), so adding a new ore means adding one line. Bamboo, ore and fish all implement `Harvestable`, so one method harvests them all.
- **Show:** `economy/ResourceType.java`, `economy/Harvestable.java`, `GameWorld.updateHolding`. (section 15)

## 5. The map and resource positions come from files
- **How:** `island.txt` is read into a 2D array of characters (land, water, and so on). `nodes.txt` lists where each bamboo grove, tree or ore is.
- **Why:** The level is data, not code. We can change the map in Notepad without recompiling, and it is our file I/O.
- **Show:** `data/island.txt`, `map/TileMap.java`, `data/nodes.txt`. (sections 7 and 14)

## 6. Build: nets, mines, parol, Pana tower
- **How:** All defenses implement the `Defense` interface (can be damaged, destroyed, updated and drawn). The world keeps one list of defenses and loops through it.
- **Why:** The world doesn't need to know what kind of defense it is, so adding a new defense doesn't change the world's code. That's polymorphism.
- **Mines:** when one explodes, it can set off neighbors in range. The world keeps checking until no more explode (a chain reaction).
- **Show:** `defense/Defense.java`, `defense/Net.java`, `defense/Mine.java`. (sections 16, 19, 28f)

## 7. Night: the beam, the darkness, the lit ships
- **How:** The beam is a cone that turns toward the mouse. `beam.lights(x, y)` answers "is this point lit?". At night the screen is covered by a dark layer, and the beam cuts a hole in it.
- **Why:** There's one place that decides what is lit, and both the ships and the overlay ask it, so they never disagree. The hole trick is easier than drawing only what the beam touches.
- **Show:** `entities/Beam.java`, `ui/NightOverlay.java`. (sections 8 and 9)

## 8. Enemy ships: Skiff, Cutter, Barge, Raider, Ghost
- **How:** `Warship` is an abstract parent with shared code (move, health, lit). Each ship extends it and only changes speed, health, looks and special behavior. The Raider stops to shoot your towers, and the Ghost is hard to keep lit.
- **Why:** It avoids copying the same code five times, and a new ship is a small class.
- **Show:** `entities/Warship.java`, `entities/Skiff.java`, `entities/Raider.java`. (sections 10, 18, 28d)

## 9. How many ships come each night: waves.txt
- **How:** `WavePlan` reads `waves.txt`, one line per night (number of each ship and the seconds between them). `ShipSpawner` creates the ships at the right time and sends them in groups.
- **Why:** The difficulty is data. We tuned the game by editing numbers, not by rewriting code. Endless mode uses the same plan and scales it up.
- **Show:** `data/waves.txt`, `core/WavePlan.java`, `core/ShipSpawner.java`. (sections 14 and 28h)

## 10. Day, dusk, night, dawn: the clock
- **How:** `DayCycle` counts frames and moves through the phases DAY, DUSK, NIGHT, DAWN. Night has no timer: it ends when the last ship is gone. After night 7, the game is "finished" and you win.
- **Why:** One class owns the time. `getDarkness()` returns 0 to 1, so the drawing code fades smoothly without if-statements about the phase.
- **Show:** `core/Phase.java`, `core/DayCycle.java`. (section 12)

## 11. Repairs and wear
- **How:** Defenses wear down a little every night. In the day, hold X next to one to mend it for bamboo. Classes that can wear implement the `Durable` interface.
- **Why:** It makes bamboo useful for upkeep, not only for building, so every day has a choice.
- **Show:** `defense/Durable.java`, `GameWorld.updateRepair`. (section 28d)

## 12. Survivors
- **How:** `Survivor` is an abstract class. Each survivor (Migo, Tonyo, Ka Inday) must write `act()`. The world keeps one `ArrayList<Survivor>` and calls `act()` on each, without knowing who is who.
- **Why:** It's the same polymorphism as the ships. Tonyo also mends worn defenses for free, which is one method (`mendsDefenses`) that only he overrides.
- **Show:** `entities/Survivor.java`, `entities/Tonyo.java`. (sections 26 and 28f)

## 13. Winning, losing, and the score
- **How:** You lose if the Post or the radio reaches 0. You win when night 7 ends with both alive. Then you type your name, and the score is saved to `highscores.txt` with a `PrintWriter` and read back with a `BufferedReader`. The table is an `ArrayList` of `ScoreEntry`, sorted best first.
- **Why:** The score file shows file I/O, and `ScoreEntry` implements `Comparable`, so sorting is one line.
- **Show:** `core/HighScores.java`, `core/ScoreEntry.java`. (sections 17 and 28e)

## 14. Endless mode
- **How:** After the victory card, E continues to night 8 and beyond. The wave plan scales: about 15% more ships per night, and shorter gaps between them.
- **Show:** `core/WavePlan.java`, `DayCycle.continueEndless`. (section 28f)

## 15. Art, and missing pictures
- **How:** `Assets` loads and scales PNG files and removes the magenta background. If a picture is missing, the game draws a shape with code instead of crashing.
- **Why:** The game was playable before the art arrived, and Jaron's art plugs in by file name.
- **Show:** `util/Assets.java`. (sections 11 and 21)

## 16. Testing
- **How:** `GameTests` has 29 automated checks with no libraries (inventory, clock, waves, mines, scores, and more). We also had a bot play the game and a random key-and-click fuzz run (0 crashes).
- **Show:** `test/atingdagat/GameTests.java`, `docs/12-testing.md`.

---

## Questions that cross all of these

| Question | Answer |
|---|---|
| Why is `GameWorld` separate from `GamePanel`? | `GamePanel` is the window (loop, keys, scaling). `GameWorld` has the rules. A new game is just `new GameWorld(map)`. |
| Why did you split `ShipSpawner`, `Announcer` and `SeaLife` out of `GameWorld`? | `GameWorld` was too big. Each class now has one job. |
| Why `Constants`? | All the numbers live in one place, so "make the beam wider" is a one-line change. |
| Why does `Hud` only read the game? | If the HUD has a bug, the rules still work. That's separation of concerns. |
| What was the hardest bug? | Pick one honest example from `docs/09-build-story.md`, for example when the bot found that a feature never played in a normal run. |
| What did you cut? | The Bakunawa event and the storm idea. See `docs/11-future-improvements.md`. |
