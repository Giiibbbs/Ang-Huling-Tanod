# Testing: Ang Huling Tanod

This is our proof of testing. It says what we tested, how to repeat it, what the results were on Nov 23, and what is still NOT tested. We tried not to write "works" without saying how we know.

## 1. Unit tests (JUnit 4, in the `test` folder)

94 small tests of the game rules, written with **JUnit 4**, the standard Java testing library. NetBeans includes it, so there is nothing to download. Each test class sits in the same package as the class it tests (for example `test/atingdagat/core/HighScoresTest.java` tests `src/atingdagat/core/HighScores.java`), so it can call the class directly.

| Test class | What is checked |
|---|---|
| `core/ScoreEntryTest` | a line is read back, write-then-read gives the same entry, endless runs read back, damaged lines are rejected, best-first sorting, the "endless" label |
| `core/HighScoresTest` | a missing file gives an empty table, keeps only 5, a 0-night run does not qualify, saved and loaded again, damaged lines skipped, the folder is created, old scores are brought over once and ignored after |
| `core/DayCycleTest` | starts on day 1, the day lasts 4500 frames, dusk follows, ends after night 7, endless mode keeps going |
| `core/WavePlanTest` | the real file has ships, good lines and the optional columns are read, broken lines keep the defaults, a missing file still gives waves, endless fleets grow and speed up but never below 60% |
| `core/EffectsTest` | a popup fades, an explosion finishes, the gunshot lasts 6 frames, a tracer lasts 8, no shake means no offset, a shake stays inside its power and ends, a small shake does not cut a big one short, the renderer's lists are read-only |
| `entities/LapuLapuTest` | no wage, ignores ships in deep water, wades out and strikes a ship in the shallows, Barges take more damage, rests between strikes, goes back to his beach when the ship is gone |
| `core/FrameClockTest` | the first call only starts the clock, 1/60 s is one update, one minute gives 3600 updates whether the timer ticks every 5 ms, every 25 ms (a slow computer) or unevenly, a 2-second freeze gives only 5 updates |
| `core/FolkloreEventsTest` | the duwende stirs after night 1, a gift without enough bamboo takes nothing, a full gift wakes him, no gift before he stirs, morning gifts rotate (ore, fruit, crate, mending), the statue story, the manananggal joins only once, other dawns are quiet, the stone sleeps until his story is told, no babaylan no offering, not enough gold no offering, the offering wakes him at the next dawn, waking him does not skip the manananggal, the test key wakes him only once |
| `core/SurvivorManagerTest` | a bangka comes only after nights 2, 4 and 6, it drops its passenger at the shore, the test key brings the three only once, wages are paid in meals, no meals breaks nothing, Migo boosts crates, no mending without Tonyo, Tonyo mends the most worn defense |
| `core/TwistTest` | night 1 has no rule, every later night (up to 40) has one |
| `economy/InventoryTest` | add, get, spend, spend too much fails, bamboo is capped at 30 |
| `economy/HarvestableTest` | fish and crates are at sea, land nodes are not |
| `defense/NetTest` | wear, restore never above the maximum, plating raises the maximum |
| `defense/MineTest` | the blast reaches neighbours but not far mines, it hurts a ship only once, costs 1 nickel |
| `defense/DefenseDefaultsTest` | a torch lights near it and not far away, a net gives no light, torches and Pana towers are towers, nets and mines are not, every tower is Durable |
| `entities/BeamTest` | angle differences, turning the short way across 0 degrees, the answer always between -pi and pi |
| `entities/WarshipTest` | a skiff has no gun, a Raider that has not fired has no shot |
| `ui/WorldRendererTest` | a new world draws, a dark world with the build ghost draws, the lists the renderer reads cannot be changed |

`core/test-waves.txt` is a small waves file with good and broken lines, used only by `WavePlanTest`. The high-score tests use temporary folders, never the player's real scores.

**Run them in NetBeans:** right-click the project and choose **Test**, or press **Alt+F6**. The Test Results window shows a green bar when everything passes. A failed test shows its name and the expected and actual values.

The tests are not part of the JAR, so the game does not change.

Result on Dec 10, 2026: 94 passed, 0 failed (48, plus 3 for `WorldRenderer`, 15 for `FolkloreEvents`, 8 for `SurvivorManager`, 8 for `Effects`, 6 for `FrameClock` and 6 for `LapuLapu`). Before that, the project had 29 checks in a plain `GameTests.java` with no library; they were all moved into the JUnit classes above, and 19 new tests were added.

## 2. Bot playthroughs (headless, no window)

We wrote a bot that plays the game by calling the same methods the mouse and keyboard call: it harvests by day, builds nets, mines, parols and Pana towers at dusk, and shoots lit ships by night. It runs the whole game faster than real time. The bot is not part of the game; it lived on the lead coder's side during development.

| Run | Result |
|---|---|
| Active bot, seeds 1 to 3 (earlier build, with the Bakunawa) | Wins all 7 nights on every seed. Then plays endless mode: survived to night 10 on two seeds and lost on night 9 or 10 on the third |
| Passive bot (no active play) | Loses on nights 3 to 5. This is by design: the beam does not shoot for you |
| Fuzz run: random keys and clicks, 18,000 frames | 0 crashes, average update 0.016 ms, average draw 4 ms |

What the bot found, and what we changed because of it (full story in `09-build-story.md`):
- Bamboo was too easy to hoard, so we capped the pack at 30.
- Nights 3 and 4 had long gaps between ships, so we made the spawn stream steadier.
- The bot never built a mine (2 nickel was too much), so mines now cost 1 nickel and chain.
- Test keys were reachable by accident, so they now need F12 (or the backtick key).

## 3. Real-window checks

A script pressed real keys in the real game window (under a virtual display): F12 turns the developer keys on, the NAME screen takes typed letters, and the victory card accepts E. We also looked at screenshots of the parol, the Bakunawa small visit, the omen and the Help screen to check nothing is cut off.

## 4. What we did NOT test (honest list)

- **No human has played the full game yet.** Balance is judged by bots. Gio's playtest on Nov 26 goes in `06-playtest-log.md`.
- The bot never mines ore, so **ore powers** (copper radio boost, chromite plating, gold lamp) are checked only by reading the code and the unit checks for plating.
- The **JAR** has not been run on a second PC (planned for Nov 29).
- **Sound** is not part of the game, so it is not tested.
- Performance was measured on one laptop only.

## 5. Bugs found and fixed (examples)

| Bug | How found | Fix |
|---|---|---|
| `NoSuchFieldError` after changing an enum | Run from NetBeans | Clean and Build; added to the how-to-run notes |
| Night 7 crashed on the pulse table | Bot on night 7 | The pulse array got a 7th entry |
| F12 "did not work" | User report | Stale build; we also added the backtick key |
| Statue floated on the sand | Screenshot | Moved onto the grass patch, added a shadow |

**Nov 26 (after removing the Bakunawa):** a headless run cleared the sea every frame from the start of night 7. The game reached the win after night 7 and endless mode kept running for 20,000 frames with no errors.
