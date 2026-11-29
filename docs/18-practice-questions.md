# 18 - Practice questions (all at once)

**How to use:** Part 1 is the questions only. Cover Part 2, read a question aloud, answer out loud (like in the real demo), then check the answer key. The follow-ups are what the teacher usually asks after your first answer. Mark the ones you stumble on and re-read the matching section of `docs/16-technical-explanation.md`.

**Tip:** Answer in this order: **what it is, how we used it in the game, why**. Then open the file.

---

# PART 1: QUESTIONS

## A. Taught in class (he will expect these to be easy)
1. Where did you use **arrays**? *(follow-up: why a 2D array for the map?)*
2. Where did you use a **switch**? *(follow-up: why not if/else?)*
3. Where did you use **loops**? Show a `for`, a `while` and a for-each.
4. Did you use `Scanner` or `JOptionPane`? Why not? *(follow-up: so how do you get the player's name?)*
5. How do you handle **keyboard and mouse** input? *(follow-up: what is an adapter?)*
6. Where is a **lambda** in your code? *(follow-up: what does `e -> {...}` mean?)*
7. What is `paintComponent`, and why call `super.paintComponent(g)`?
8. What is `SwingUtilities.invokeLater` and why is it in `Main`? *(follow-up: what is the EDT?)*
9. Where did you use **try/catch**? *(follow-up: what happens if you remove it?)*
10. Where do you use **break or continue**? *(follow-up: show one.)*

## B. OOP
11. What is a **class** and what is an **object**? Give an example from your game.
12. What is **encapsulation**? Show an example. *(follow-up: why is `health` not public?)*
13. What is **inheritance**? Show it in your game. *(follow-up: what does `super(...)` do in `Skiff`?)*
14. What is an **abstract class**, and why is `Warship` abstract? *(follow-up: can I write `new Warship()`?)*
15. What is an **interface**? Show one. *(follow-up: what is a `default` method?)*
16. Abstract class vs interface: what is the difference, and why did you use each?
17. What is **polymorphism**? Where is it in your game? *(follow-up: is there an `if (ship is Skiff)` anywhere?)*
18. What is **overriding**? Show an example. *(follow-up: what does `@Override` do?)*
19. What is **composition** ("has-a")? Where is it? *(follow-up: why did you split `GameWorld`?)*
20. Why do some classes implement **two or more interfaces**? *(follow-up: can a class extend two classes?)*
21. What is an **enum**? Why not use Strings? *(follow-up: can an enum have data?)*
22. What does `static final` mean? Where do you use it? *(follow-up: why is `Constants` a `final` class with a private constructor?)*
23. What is the difference between `private`, `protected` and `public`? Show where you used `protected`.
24. What is `instanceof`? Where did you use it, and could you avoid it?

## C. Data structures and files
25. Why `ArrayList` instead of an array? *(follow-up: why loop backwards when removing ships?)*
26. What is a `HashMap`, and where is it used? *(follow-up: what is the cache in `Assets`?)*
27. How does the game read `waves.txt`? Walk me through it. *(follow-up: what if a line is damaged? what if the file is missing?)*
28. How are high scores saved and loaded? *(follow-up: why is `highscores.txt` outside `src`?)*
29. What is `Comparable`, and how are scores sorted?
30. What is try-with-resources? *(follow-up: do you have to close the file yourself?)*
31. Why are `data` and `res` inside `src`? *(follow-up: what is the classpath?)*

## D. Game design in code
32. Explain your **game loop**. *(follow-up: why `Timer` and not `Thread.sleep`?)*
33. How does a ship know it is **lit**? *(follow-up: what is `angleDiff` for?)*
34. How did you draw the **darkness with light holes**? *(follow-up: what does `DstOut` do?)*
35. How does the **mine chain reaction** work? *(follow-up: why a `while` loop?)*
36. How does **harvesting by holding** work without an `if` for each resource?
37. How does the **day/night clock** work? *(follow-up: why does night have no timer?)*
38. How do **Raider** and **Ghost** differ from a normal ship, in code?
39. How do the **survivors** work? *(follow-up: how do you make only Tonyo mend defenses?)*
40. How do you make the picture **scale** to any window size?
41. What happens if a **picture is missing**? *(follow-up: how do you remove the magenta background?)*

## E. Project organization, testing, honesty
42. Why so many **folders and packages**? *(follow-up: why is the package named `atingdagat`?)*
43. What are `build/`, `dist/` and `nbproject/`?
44. How do you know the game works? *(follow-up: why no JUnit?)*
45. What was your hardest bug?
46. Did you use **AI**? *(follow-up: so can you explain this method?)*
47. "We didn't teach that. Why did you use it?"
48. What did you **cut**, and why?
49. What would you improve next?
50. "Show me the code for ___." *(you have 20 seconds to open the right file. Which file for: mines, beam, waves, scores, harvesting?)*

## F. Tricky "what if" questions
51. What if two mines explode at the same moment?
52. What if the player clicks a ship that is not lit?
53. What if `waves.txt` has a night with zero ships?
54. What if you add a **sixth ship type**? How many files change?
55. What if I want a **new defense**? What do you write?
56. What if the window is resized in the middle of the night?
57. What if the game is too slow on another computer?
58. Why is `GameWorld` so big? Is that good design?

---

# PART 2: ANSWER KEY (Taglish, short; say it your own way)

## A. Taught in class
**1.** "Sir, sa `TileMap`: `char[][] tiles` para sa uri ng bawat tile at `int[][] depth` para sa layo mula sa lupa. Sa `Inventory`, `int[]` na naka-index gamit ang `ordinal()` ng enum. Sa `WavePlan`, `int[][] count`." *(2D kasi grid ang mapa: row at column.)*

**2.** "Sa `GameWorld.onPhaseChange`: switch sa DAY, DUSK, NIGHT, DAWN. Gayundin sa `DayCycle.advance`, `ShipSpawner.makeShip`, at `makeSurvivor`." *(Mas malinaw kapag maraming pagpipilian na iisang variable ang tinitingnan, at sa enum, nakikita ng compiler kung may nakalimutan.)*

**3.** "`for`: sa `TileMap` mga row at column. `while`: sa `updateDefenses` para sa chain reaction, at `while ((line = reader.readLine()) != null)` sa pagbasa ng file. For-each: `for (Warship ship : ships)`."

**4.** "Hindi po kami gumamit ng `Scanner` o `JOptionPane`, kasi GUI game po ito. Ang input ay galing sa `KeyListener` at `MouseListener`. Para sa pangalan, `keyTyped` ang nagdadagdag ng bawat letra sa `StringBuilder`, sa NAME screen."

**5.** "`KeyAdapter` at `MouseAdapter` sa `GamePanel`. Ang adapter ay class na may walang-lamang bersyon ng lahat ng listener methods, kaya kailangan lang naming i-override ang kailangan (halimbawa `keyPressed`) imbes na isulat lahat."

**6.** "Sa `Main`: `SwingUtilities.invokeLater(() -> {...})`. Sa `GamePanel`: `new Timer(delay, e -> {update(); repaint();})`. Sa `GameWorld`: `anyLight = (x, y) -> isLit(x, y)`. Ang `e -> {...}` ay maikling paraan ng pagsulat ng listener, at `e` ang event."

**7.** "Ito po ang method na tinatawag ng Swing kapag kailangang i-drawing ang panel. Tinatawag namin ang `super.paintComponent(g)` para ma-clear muna ang dating drawing. Kung hindi, mag-iiwan ng bakas ang dating frame."

**8.** "Dapat ginagawa ang Swing components sa Event Dispatch Thread (EDT), ang thread na humahawak ng drawing at events. Pinapasa ng `invokeLater` ang code namin sa thread na iyon, kaya ligtas."

**9.** "Sa pagbasa ng files: `WavePlan`, `HighScores`, `ScoreEntry.fromLine`, `TileMap.load`. Kapag walang try/catch, magka-crash ang game kapag nawala o nasira ang file. Dito po, nilalaktawan lang ang sirang linya at nagpi-print ng message."

**10.** "Mayroon po, mga 79 sa buong code. Halimbawa, `continue` sa pag-skip ng defense na wasak sa `Raider.java`, at `break` sa mga switch. Bubuksan ko po ang file kung gusto ninyo."

## B. OOP
**11.** "Ang class ay blueprint, ang object ay isang bagay na ginawa mula roon. Ang `Skiff` ay class. Bawat Skiff na lumilitaw sa screen ay object mula sa `new Skiff(...)` sa `ShipSpawner`."

**12.** "Itinatago ang data at binabago lang gamit ang methods. Sa `Warship`, `private` o `protected` ang `health`. Tinatawag ng ibang klase ang `hit(damage)`, at sa loob nito, binabawasan ang buhay at sine-set ang flash at floating number nang sabay. Kung direkta nilang binago ang `health`, mawawala ang mga epektong iyon."

**13.** "Ang anak na klase ay nagmamana ng lahat sa parent. Ang `Skiff extends Warship`. Ang `super(x, y, targetX, targetY, speed, health)` ay tumatawag sa constructor ng parent para maitakda ang posisyon, bilis at buhay."

**14.** "Abstract class ay parent na hindi puwedeng gawan ng object at pinipilit ang mga anak na magsulat ng ilang method. Ang `Warship` ay abstract kasi walang 'generic' na barko. Kailangang magsulat ng bawat anak ng `drawShape` at `getName`. Hindi po puwede ang `new Warship()`, compile error."

**15.** "Interface ay pangako na may mga method ang klase. Halimbawa, `Defense`: `occupies`, `blocksShips`, `damage`, `isDestroyed`, `update`, `draw`. Ang `default` method, gaya ng `update`, ay may katawan na at hindi sapilitang i-override."

**16.** "Abstract class: pamilya na may shared na code ('is a'). Ang Skiff ay Warship. Interface: kakayahan ('can do'). Ang parol ay puwedeng magbigay ng ilaw. Ginamit namin ang abstract class sa Warship at Survivor kasi marami silang shared na code. Interface sa Defense, Light, Durable at Harvestable kasi mga kakayahan lang ang pareho nila."

**17.** "Iisang utos, iba-iba ang ginagawa depende sa totoong object. May isang `ArrayList<Warship>`, at `ship.draw(...)` ang tinatawag. Bawat barko ay nagdodrowing ng sarili. Walang `if (ship is Skiff)` sa pag-update at pag-draw. May isang `instanceof Raider` lang para kunin ang tama ng baril niya para sa tracer."

**18.** "Pinapalitan ng anak ang method ng parent. Halimbawa, `Raider.act()` na override sa default ng `Warship` (na walang ginagawa). Ang `@Override` ay nagpapasuri sa compiler kung talagang may ino-override. Kapag nagkamali ng spelling, error agad."

**19.** "Composition ay 'may': ang `GameWorld` ay may `DayCycle`, `ShipSpawner`, `SeaLife`, `Announcer`, `Beam` at iba pa. Hinati namin ang `GameWorld` kasi masyadong malaki. Ngayon, bawat klase ay may iisang trabaho."

**20.** "Kasi ang isang bagay ay puwedeng maraming papel. Ang parol ay Defense, Light, GlowSource at Durable. Sa Java, isang parent class lang ang puwedeng i-extend, pero maraming interface ang puwedeng i-implement."

**21.** "Enum ay nakapirming listahan ng pangalan. Mas ligtas kaysa String kasi mahuhuli ng compiler ang typo, at hindi puwedeng mag-imbento ng halaga. Puwede ring may data: ang `ResourceType` ay may label, kulay, oras ng hold, yield."

**22.** "`static` ay pag-aari ng klase, hindi ng object. `final` ay hindi na mababago. Sa `Constants`, `public static final int TILE_SIZE = 10`. Ang `Constants` ay `final` na klase na may private constructor, para walang gagawa ng object o mag-extend, kasi mga constants lang ito."

**23.** "`private`: sa loob lang ng klase. `protected`: klase at mga anak. `public`: kahit saan. Sa `Warship`, `protected` ang `x`, `y`, `heading` at `landingDamage` para magamit ng Raider at Ghost."

**24.** "`instanceof` ay nagtatanong kung ano ang totoong uri. Ginamit namin sa `GameWorld`, halimbawa `d instanceof Durable` para sa pagkukumpuni, at `a instanceof Mine` sa chain reaction. Puwedeng iwasan gamit ang mas maraming method sa interface, pero minsan mas simple ang `instanceof`."

## C. Data structures and files
**25.** "Nagbabago ang bilang ng barko. Ang `ArrayList` ay lumalaki at lumiliit. Pabaliktad ang loop sa pagtanggal kasi kapag tinanggal ang item 3 habang pataas ang bilang, ang item 4 ay lilipat sa puwesto 3 at madadaanan ng loop."

**26.** "Ang `HashMap` ay pares ng key at value. Sa `Assets`, cache ng mga na-load na larawan: key ay `path@WxH`, value ay ang `BufferedImage`. Kapag nandoon na, hindi na ni-lo-load ulit."

**27.** "`WavePlan` ay nagbubukas ng `waves.txt` gamit ang `BufferedReader`, binabasa bawat linya, nilalaktawan ang blangko at `#` na comment, `split` sa espasyo, `parseInt` at `parseDouble`. Kapag sira ang linya, `catch` at laktawan. Kapag walang file, default na formula."

**28.** "Sa `highscores.txt`: `pangalan|gabi|post health` bawat linya. `HighScores` ay nagbabasa gamit ang `BufferedReader` at nagsusulat gamit ang `PrintWriter`. Nasa labas ng `src` kasi read-only ang JAR at ang scores ay isinusulat habang naglalaro."

**29.** "Ang `ScoreEntry implements Comparable<ScoreEntry>`. Sa `compareTo`: mas maraming gabi ang mauuna, kapag pareho, mas mataas na Post health. Kaya isang linya lang ang sort: `Collections.sort(entries)`."

**30.** "`try (BufferedReader in = ...) {...}` ay kusang nagsasara ng file paglabas ng block, kahit may error. Hindi na kailangang tumawag ng `close()`."

**31.** "Para kasama sila sa JAR at nababasa gamit ang `getResourceAsStream("/atingdagat/data/waves.txt")`. Ang classpath ay listahan ng mga lugar kung saan hinahanap ng Java ang mga class at resources. Kaya walang absolute path, gumagana kahit sa ibang computer."

## D. Game design in code
**32.** "Ang `Timer` sa `GamePanel` ay tumatawag kada ~16 ms (60 FPS) ng `update()` at `repaint()`. Ang `update` ay ginagalaw ang lahat, ang `repaint` ay dinodrowing. Hindi `Thread.sleep` kasi tumatakbo ang Swing `Timer` sa EDT, ligtas sa Swing, at hindi nai-block ang UI."

**33.** "`Beam.lights(x, y)`: kung malapit sa lampara, lit. Kung lampas sa haba ng beam, hindi. Kung hindi, kinukumpara ang anggulo papunta sa punto at anggulo ng beam. Ang `angleDiff` ay para sa pinakamaikling pagkakaiba ng anggulo, para hindi malito sa 179° at -179°."

**34.** "Dinodrowing muna ang lahat nang normal, tapos madilim na layer sa ibabaw, at binubutasan ito sa hugis ng beam at ng mga parol gamit ang `AlphaComposite.DstOut`: anumang idrowing ay nag-aalis ng dilim. Gradient at apat na cone para malambot ang gilid."

**35.** "Sa `updateDefenses`: para sa bawat sumabog na mine, hinahanap ang mga hindi pa sumasabog na nasa blast radius (`reaches`) at sinasabog (`detonate`). `while` loop na inuulit hanggang walang nadagdag, kasi ang bagong sumabog ay puwedeng umabot sa isa pa."

**36.** "May interface na `Harvestable` (`isNear`, `isAvailable`, `harvest`...). Ang `ResourceNode`, `FishSchool`, `SupplyCrate` at `Punso` ay nag-implement. Ang `updateHolding` ay hindi nagtatanong kung anong resource, kundi tumatawag lang ng mga method na iyon. Ang oras at yield ay galing sa enum na `ResourceType`."

**37.** "Ang `DayCycle` ay may phase enum (DAY, DUSK, NIGHT, DAWN) at timer. Ang gabi ay walang timer. Natatapos kapag naipadala na lahat ng barko at walang natira (`checkNightOver`). Para hindi matapos ang gabi habang may buhay na barko."

**38.** "Ang Raider ay nag-override ng `act()`: kapag may tower na nasa loob ng 85 px, huminto at bumaril. Ang Ghost ay iba lang ang numero: `litRise = 0.1`, `litFall = 0.07`, kaya mahirap panatilihing lit. Parehong logic ng parent."

**39.** "Abstract class na `Survivor`. Bawat anak ay nagsusulat ng `act()`: Ka Inday nagpapagaling ng Post, Migo nagpapalakas ng radio, Tonyo bumabaril. Ang parent ay may `mendsDefenses()` na `false` ang default. Si Tonyo lang ang nag-override para maging `true`."

**40.** "Dinodrowing ang lahat sa 640x360 na `BufferedImage`. Sa `paintComponent`, kinukuwenta ang `scale = min(lapad/640, taas/360)` at dinodrowing ang imahe sa gitna sa bagong laki. Ang mouse ay ibinabalik sa game coordinates gamit ang `toGameX` at `toGameY`."

**41.** "`Assets.get` ay nagbabalik ng `null` at nagpi-print ng message; ang code ay may fallback na drowing gamit ang shapes. Ang magenta ay inaalis sa `removeMagenta`: kinukuwenta ang 'gaano ka-magenta' ng bawat pixel; ang buong magenta ay transparent, at ang mga gilid ay ina-unmix para mawala ang pink."

## E. Project organization, testing, honesty
**42.** "May mga 70 files. Hinati namin ayon sa trabaho: `core`, `entities`, `defense`, `economy`, `map`, `ui`, `util`. Mas madaling hanapin ang bug, bawat package ay may iisang trabaho, at hiwalay ang trabaho namin: art sa `res`, data sa `data`. Ang package na `atingdagat` ay mula sa unang pangalan ('Ating Dagat'); hindi na pinalitan kasi kailangang palitan ang bawat package line at resource path, at malapit na ang freeze."

**43.** "Gawa ng NetBeans: `build` ay compiled na `.class`, `dist` ay ang `.jar`, `nbproject` ay settings ng NetBeans. Hindi ine-edit, at nare-recreate sa Clean and Build."

**44.** "29 automated checks sa `GameTests`, bot na naglalaro ng buong 7 gabi, at fuzz na random key at click sa 18,000 frames na walang crash. Walang JUnit kasi hindi pa naituro, kaya sumulat kami ng simpleng `check(name, condition)`."

**45.** "Sa dilim na may butas ng ilaw, at ang `GameWorld` na masyadong lumaki. Naayos ang una gamit ang `DstOut`, at ang pangalawa sa paghahati sa mas maliliit na klase."

**46.** "Opo, gumamit kami ng AI tools bilang tulong sa code, docs at art, at nakalista iyon sa `CREDITS.md`. Pinag-aralan namin ang mga bahaging hindi pa naituro para maipaliwanag namin. Kung gusto ninyo, buksan ko po ang kahit anong file." *(Tapos, buksan talaga.)*

**47.** "Kailangan po ng project ang mga iyon: inheritance at interface para sa maraming barko at defense, ArrayList kasi nagbabago ang bilang, at file reading para sa data. Pinag-aralan namin para sa project."

**48.** "Ang Bakunawa event at ang storm, para mas simple at mas kayang i-test ang laro. Nakalista sa `docs/11-future-improvements.md`."

**49.** "Sound, mas maraming kalaban, at ang mga tinanggal na event. Teknikal naman: hatiin pa ang `GameWorld`."

**50.** Mines: `defense/Mine.java` and `GameWorld.updateDefenses`. Beam: `entities/Beam.java` (`lights`). Darkness: `ui/NightOverlay.java`. Waves: `core/WavePlan.java` and `data/waves.txt`. Scores: `core/HighScores.java`. Harvesting: `GameWorld.updateHolding`. *(Practice opening each with Ctrl+Shift+O or Ctrl+F in NetBeans.)*

## F. Tricky "what if"
**51.** "Sabay silang sasabog, pareho. Ang `detonate` ay may `exploded` na flag, kaya isang beses lang bawat mine, at tinatamaan ang mga barko sa blast radius."

**52.** "Hindi nababaril. Sa `fire`, kailangang `ship.isLit()` at `contains(x, y)`. Walang epekto ang click."

**53.** "Walang ipapadala. `allSpawned()` ay true agad, kaya matatapos ang gabi kapag walang barko. Wala pa kaming minimum check; puwede iyong idagdag."

**54.** "Isang bagong file lang: `class Frigate extends Warship`, na may `drawShape` at `getName`. Dagdag ng isang linya sa `ShipSpawner` (Kind at `makeShip`), at isang column sa `waves.txt`. Walang pagbabago sa update at draw."

**55.** "Gumawa ng klase na `implements Defense`, isulat ang anim na method, at dagdagan ng isang `placeX` method at key sa `GameWorld`. Ang loop ng mga defense ay hindi nagbabago."

**56.** "Maayos po. Laging 640x360 ang game, at ang `paintComponent` lang ang nag-scale. Ang mouse ay ibinabalik sa game coordinates, kaya tama pa rin ang click."

**57.** "Fixed ang 60 FPS na Timer. Kapag mabagal ang computer, bumabagal ang laro pero hindi nasisira ang logic. Magaan ang drawing kasi 640x360 lang ang buffer, at sa pag-test namin sa ibang PC (JAR) tiningnan namin ito." *(Subukan talaga ang JAR sa ibang PC bago sabihin ito.)*

**58.** "Hindi ideal, Sir. Aaminin namin na malaki pa rin ang `GameWorld`. Hinati namin ang `ShipSpawner`, `SeaLife` at `Announcer`, at nasa future improvements ang paghati pa sa survivors at build tools. Pero nanatiling simple ang `update` kasi nagbabasa ito ng sunod-sunod na pangalan."

---

## Scoring yourself
- **45 of 58 or more with confidence:** you're ready.
- **30 to 44:** re-read sections B and D of `docs/16-technical-explanation.md`.
- **Under 30:** focus on 11 to 17, 25, 27, 32, 33, 35 first. Those are the most likely.
- Any question you can't answer: **say "hayaan po ninyong buksan ko ang file" and open it.** That's allowed.
