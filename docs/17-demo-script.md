# 17 - Demo script (Taglish, word for word) and teacher Q&A

**Slot:** 10 to 15 minutes. **Who does what:**
- **Gio** talks: the whole pitch, the slides, and the narration while the game runs.
- **Gabriel** drives the keyboard and mouse (the game is on his laptop) and answers every "how did you code that / why" question. When Gio gets a code question he says: **"Si Gabriel po ang nag-code niyan, siya na po ang sasagot."**
- **Jaron** has one short art part (optional, 20 seconds, in section 9).

How to read the lines: **GIO:** is what he says. **GABRIEL (screen):** is what Gabriel does. **If asked:** is a sample teacher question, then the answer, then the usual follow-up. The Q&A answers are meant to be said out loud, so they're written the way you would talk. Change any word to sound like you.

---

## Before you start (checklist, 10 minutes before)
- [ ] Game open on the **menu** (the comic already skipped with ESC), window large, sound off.
- [ ] Gabriel pressed **F12** once to turn on the developer keys (a red note shows). Don't mention it unless asked.
- [ ] NetBeans open with: `GamePanel`, `GameWorld`, `Warship`, `Defense`, `Beam`, `NightOverlay`, `WavePlan`, `waves.txt` as tabs, ready to show. Also `docs/uml` open.
- [ ] Slides open (Gio's laptop or a USB). The GitHub link on the last slide: https://github.com/Giiibbbs/Ang-Huling-Tanod
- [ ] A fresh `highscores.txt` with 1 or 2 test scores, so the table isn't empty.
- [ ] Water, and phone on silent.

---

## Timeline (about 14 minutes)

| Time | Part | Who talks | Who drives |
|---|---|---|---|
| 0:00 | 1. Opening and the story | Gio | Gabriel (slides) |
| 1:30 | 2. The comic | Gio | Gabriel (game) |
| 2:15 | 3. Start and How to Play | Gio | Gabriel |
| 3:00 | 4. Day: harvest | Gio | Gabriel |
| 4:15 | 5. Build: net, mine, parol | Gio | Gabriel |
| 5:45 | 6. Night: the beam and the ships | Gio | Gabriel |
| 8:15 | 7. Dawn: repairs, survivors, upgrades | Gio | Gabriel |
| 9:30 | 8. Winning, scores, endless | Gio | Gabriel |
| 10:30 | 9. Back to the slides: art, OOP, files, testing | Jaron, Gio | Gabriel |
| 13:00 | 10. What we learned, what we cut, closing | Gio | |
| 14:00 | Questions | Everyone | |

If you are running long: cut section 5 (parol) and half of section 7. If you have extra time: show the Raider and the Ghost in section 6, and the `waves.txt` file.

---

## 1. Opening and the story (slides 1 and 2)

**GIO:**
"Good day po, Sir. Kami po ang BSIT 3A, at ito po ang final project namin sa Object-Oriented Programming: **Ang Huling Tanod**. Isa po itong 2D tower defense at survival game na gawa sa Java Swing at AWT, walang game engine at walang third-party library."

"Ang setting po: may fictional na invasion. Ang Kordan Dominion po ay gawa-gawa lang namin, wala po itong tunay na bansa. Ang last free island po ay si **Isla Dulo**, at ang player po ang huling tanod. Ang goal: protektahan ang Post at panatilihing buhay ang radio sa loob ng pitong gabi, para malaman ng ibang isla na may natitira pa rin."

"Ang tagline po namin: **'May natitira pa tayo.'**"

**If asked:** *"Bakit lighthouse at isla ang tema?"*
**GIO:** "Gusto po namin ng Filipino setting na may meaning. Ang tanod po ay bantay, at ang ilaw ang pinakamalinaw na paraan para ipakita ang 'hindi ka nag-iisa'. Kaya po ang gameplay ay umiikot sa ilaw: ang barko ay makikita at mapapaputukan lang kapag naiilawan."

**If asked:** *"May kamukha ba itong ibang game?"*
**GIO:** "Opo, Sir, nasa lighthouse defense at tower defense po ito na genre, at may mga game na may ilaw bilang mechanic. Pero hindi po kami nakahanap ng game na pinagsasama ang beam ng parola, ang Filipino island at folklore, mga survivor na tumutulong, at day-night na ekonomiya. Iyon po ang sariling twist namin."

---

## 2. The comic (game)

**GABRIEL (screen):** Launch the game. Let the comic run for about 15 seconds, then press **ESC**.

**GIO (while it plays):**
"Bago po ang menu, may six-panel na comic. Pinapakita po nito na bagsak na ang buong Pilipinas, pero hindi pa nahahanap ang Isla Dulo, ang isla na mayaman sa kawayan, ore at isda. Hanggang sa makita ito ng scout ng Kordan, at doon po magsisimula ang laro. Sa dulo po, may folklore panel: manananggal, Bakunawa, at ang bato ni Lapu-Lapu."

"Para po hindi tayo maubusan ng oras, i-skip po namin ito gamit ang ESC."

**If asked:** *"Paano ginawa ang comic?"*
**GABRIEL:** "Sir, ang art po ay ginawa gamit ang AI image tool at si Jaron po ang nag-prompt. Sa code po, ang `IntroScene` ay naglo-load ng anim na PNG gamit ang `ImageIO`, tapos may fade at slow zoom gamit ang `AlphaComposite`. Kapag may nawawalang picture, may dark-blue na placeholder para hindi mag-crash ang game."

---

## 3. Start and How to Play

**GABRIEL (screen):** At the menu, press **F1** to open How to Play for two seconds, then back, then **ENTER** to start.

**GIO:**
"Ito po ang main menu. May **How to Play** na page, F1 po, para sa controls, at ENTER po para magsimula. Ang laro po ay may state: menu, play, pause, help, game over at victory."

**If asked:** *"Paano mo naiba-iba ang screens?"*
**GABRIEL:** "Sir, gumamit po kami ng **enum** na `GameState`: INTRO, MENU, PLAY, HELP, PAUSE, NAME, GAME_OVER, VICTORY. Isa lang po ang state sa isang oras. Sa `GamePanel`, sa `update` at `drawGame` ay tinitingnan lang po kung anong state."
- *Follow-up: "Bakit enum at hindi String o number?"* → "Sir, kapag String po, puwedeng magkamali sa spelling at hindi iyon mahuhuli ng compiler. Sa enum po, kapag mali ang pangalan, error agad. Mas madaling basahin din."

---

## 4. Day: walk and harvest

**GABRIEL (screen):** Walk with WASD toward a bamboo grove. **Hold the mouse** on it until the ring fills. Then hold on a moving fish school if one is near.

**GIO:**
"Dalawa po ang bahagi ng laro: **araw** at **gabi**. Sa araw po, naghahanda. Naglalakad ang player gamit ang WASD, at para mag-harvest po, **kailangan pong i-hold ang mouse** sa resource, bamboo, ore o isda, hanggang mapuno ang ring."

"Ang bamboo po ay ginagamit sa pagtayo at pag-repair. Ang ore ay para sa upgrades, at ang isda ay pagkain. Gumagalaw po ang isda, kaya kailangan siyang sundan ng cursor."

**If asked:** *"Bakit hold at hindi click lang?"*
**GIO:** "Sir, noong click lang po, masyadong madali. Ngayon po, may oras, may pagsunod sa isda, at may mauubos na resource, kaya may decision na ang araw."

**If asked (code):** *"Paano mo ginawa ang harvesting? Iba-iba ang resource."*
**GABRIEL:** "Sir, may `ResourceType` po kaming **enum** na may data: pangalan, oras ng hold, yield, at iba pa. Ang bamboo, trees, ore at isda ay nasa iisang listahan, isang linya lang bawat isa. Tapos ang code po ng harvesting ay hindi nagtatanong kung anong resource. Gumagamit po siya ng **interface na `Harvestable`**: `isNear`, `isAvailable`, `harvest`. Kaya isa lang po ang method sa `GameWorld`, ang `updateHolding`, para sa lahat."
- *Follow-up: "Paano gumagana ang `updateHolding`?"* → "Sir, bawat frame: tinitingnan kung naka-hold ang mouse at araw. Hinahanap kung ano ang nasa ilalim ng cursor. Kung pareho pa rin sa nakaraang frame, dagdag ang `holdProgress`. Kapag umabot sa kailangang frames, `collect` na po, at reset. Kung lumipas ang cursor, bumababa ang progress ng tatlo bawat frame, kaya nakakabawi pa rin kapag madulas."
- *Follow-up: "Paano mo nalaman kung malayo ang player?"* → "Sir, may `inReach` na tinitingnan ang distansya sa pagitan ng player at ng resource. Kapag malayo, may popup na 'Too far - walk closer'."

**If asked:** *"Saan galing ang lokasyon ng bamboo at ore?"*
**GABRIEL:** "Sir, galing po sa text file, `nodes.txt`: isang linya bawat spot, `TYPE column row units`. Binabasa po iyon ng `ResourceNode.load`. Kaya po puwede naming ilipat ang resource sa Notepad lang, walang recompile."

---

## 5. Build: net, mine, parol

**GABRIEL (screen):** Press **1**, click on shallow water to place a net. Press **2**, place two mines close together. Press **3**, place a parol on land. Right-click to put the tool away.

**GIO:**
"Pagkatapos po mag-harvest, **magtatayo** na. Ang **Net** (1) ay humaharang sa barko sa tubig. Ang **Mine** (2) ay sumasabog kapag may barko, at kapag magkalapit ang dalawa, **chain reaction**, sumasabog din ang katabi. Ang **Parol** (3) ay hugis star na lantern, at nagbibigay ng ilaw sa isang lugar. Mayroon din pong **Pana Tower** (4) na kusang bumabaril kahit madilim."

**If asked (code):** *"Paano ang iba't ibang defense sa code?"*
**GABRIEL:** "Sir, gumamit po kami ng **interface na `Defense`**. Lahat po ng defense, Net, Mine, Pana, Parol, ay may parehong methods: `occupies`, `blocksShips`, `damage`, `isDestroyed`, `update` at `draw`. Isang `ArrayList<Defense>` lang po ang listahan ng `GameWorld`, at nilu-loop niya po ito at tinatawag ang `update`. Hindi niya kailangang malaman kung net o mine."
- *Follow-up: "Anong tawag diyan?"* → "**Polymorphism** po, Sir: iisang utos, pero iba-iba ang ginagawa ng bawat klase."
- *Follow-up: "Bakit interface at hindi abstract class?"* → "Sir, ang mga barko po ay iisang pamilya at maraming shared na code kaya abstract class. Ang defenses po, wala silang masyadong pagkakapareho maliban sa mga kaya nilang gawin. Isa pa, ang parol po ay `Defense`, `Light`, `GlowSource` at `Durable` nang sabay, at isang parent lang po ang puwede sa Java, pero maraming interface ang puwede."

**If asked:** *"Paano gumagana ang chain reaction ng mines?"*
**GABRIEL:** "Sir, sa `updateDefenses`, may `while` loop po. Bawat pass, para sa bawat sumabog nang mine, tinitingnan kung may hindi pa sumasabog na mine na nasa blast radius (`reaches`). Kapag meron, `detonate` po. Inuulit hanggang walang nadagdag, kasi puwedeng masabugan ang isang mine ng mine na nasabugan din ng ibang mine."
- *Show (if asked):* open `GameWorld.updateDefenses` and `Mine.java`.

**If asked:** *"Paano mo malalaman kung puwede ilagay ang net?"*
**GABRIEL:** "Sir, sa `TileMap` po. May `char[][] tiles` at `int[][] depth`. Ang depth po ay layo mula sa lupa, kaya `canPlaceNet` ay tumitingin lang kung tubig at mababaw (hindi masyadong malayo sa lupa)."

---

## 6. Night: the beam and the ships

**GABRIEL (screen):** Press **N** (developer key) to skip to dusk, then night. Move the mouse near the lighthouse and **hold SPACE** to steer the beam by hand. Click a lit ship to shoot. Press **F** to fire a flare. If a Raider or Ghost is on screen, point it out.

**GIO:**
"Pagdating po ng gabi, **madilim ang buong isla**. Ang barko ng Kordan ay **hindi nakikita hanggang naiilawan**. Gumagalaw po ang beam ng parola nang kusa. Kapag tumayo po ang player sa parola at pinindot ang Space, kontrolado na ng mouse ang beam."

"Dalawa po ang importante: **hindi mo mababaril ang hindi mo nakikita**, at kailangan mong hanapin sila gamit ang ilaw. May **flare gun** din po para sa pangalawang ilaw sa ibang direksyon."

"May limang uri ng barko: **Skiff** (normal), **Cutter** (mabilis pero marupok), **Barge** (mabagal at matibay), **Raider** (huminto at bumabaril sa mga tower), at **Ghost** (mahirap panatilihing nakailaw)."

**If asked (code):** *"Paano mo ginawa ang dilim na may ilaw?"*
**GABRIEL:** "Sir, hindi po namin dinodrowing ang bahagi na naiilawan lang. Baligtad po: dinodrowing namin **lahat** nang normal, tapos naglalagay kami ng madilim na layer sa ibabaw, at **binubutasan** namin ang layer sa hugis ng beam. Gumagamit po kami ng `AlphaComposite.DstOut`, kung saan ang anumang idodrowing namin ay **nag-aalis** ng dilim. Apat na cone po na magkakaiba ang lapad para malambot ang gilid, at gradient po para humina sa dulo. Nasa `NightOverlay` po."
- *Follow-up: "Paano nalalaman ng barko na naiilawan siya?"* → "Sir, may method na `lights(x, y)` ang `Beam`. Una, tinitingnan kung malapit sa lampara, laging lit. Tapos kung lampas sa haba ng beam, hindi lit. Kung hindi, kinukumpara ang anggulo papunta sa barko laban sa anggulo ng beam, gamit ang `atan2` at `angleDiff`; kung nasa loob ng kalahating lapad, lit. Isang lugar lang po ito, kaya parehong tinatanong ng barko at ng overlay, at hindi sila magkakaiba ng sagot."
- *Follow-up: "Ano ang `angleDiff`?"* → "Sir, para po sa pinakamaikling pagkakaiba ng dalawang anggulo. Kung wala iyon, ang 179° at -179° ay magmumukhang 358° ang layo, kahit 2° lang."
- *Show:* `Beam.lights`, `NightOverlay.draw`.

**If asked:** *"Bakit may inheritance sa mga barko?"*
**GABRIEL:** "Sir, ang `Warship` po ang abstract na parent: galaw, buhay, pagiging lit, pag-draw ng wake. Ang Skiff, Cutter, Barge, Raider at Ghost ay `extends Warship`, at nagbabago lang ng bilis, buhay, itsura at special na ugali. Kung walang parent, limang beses naming uulitin ang parehong code."
- *Follow-up: "Anong 'abstract'?"* → "Sir, hindi puwedeng gumawa ng `new Warship()`, kasi walang 'generic' na barko. Pinipilit ng abstract na bawat anak ay magsulat ng `drawShape` at `getName`."
- *Follow-up: "Paano gumagana ang Raider?"* → "Sir, ino-override niya po ang method na `act`. Kung may Pana tower o parol sa loob ng 85 pixels, humihinto siya, humaharap, at tuwing 100 frames ay nagbabawas ng 1 sa tower. Ang parent po ang tumatawag ng `act` bago gumalaw. Kapag `true` ang sagot, hindi na siya gumagalaw."
- *Follow-up: "Paano naiiba ang Ghost?"* → "Sir, hindi po iba ang code, iba lang ang numero: `litRise = 0.1` at `litFall = 0.07`. Mabagal siyang lumitaw sa ilaw at mabilis mawala. Pareho ng logic ng parent."

**If asked:** *"Saan nanggagaling ang dami ng barko bawat gabi?"*
**GABRIEL (open `waves.txt` in NetBeans):** "Sir, dito po: `waves.txt`. Isang linya bawat gabi: gabi, ilang skiff, cutter, barge, segundo sa pagitan, raider at ghost. Binabasa po ito ng `WavePlan`. Puwede naming gawing mas madali o mahirap sa Notepad, walang recompile. May comment lines po na nagsisimula sa `#`."
- *Follow-up: "Anong mangyayari kung sira ang file?"* → "Sir, naka-`try/catch` po. Kapag may linyang sira, nilalaktawan lang at may message sa console. Kapag walang file, may default na formula, kaya hindi nag-crash ang game."
- *Follow-up: "Paano mo binabasa ang bawat linya?"* → "Sir, `BufferedReader` ang `readLine`, tapos `split` sa espasyo, tapos `Integer.parseInt` para gawing number ang text. Ang `raiders` at `ghosts` ay optional na column, kaya gumagana pa rin ang lumang file."

---

## 7. Dawn: repairs, survivors, upgrades

**GABRIEL (screen):** Let the night end (or press **N**). At dawn, walk next to a worn net or parol and **hold X** to mend it. Show a survivor arriving by bangka (use **J** if none has arrived). Open the Workshop panel and buy one upgrade.

**GIO:**
"Pagsapit po ng umaga, may kailangan ng ayusin. Ang lahat po ng defense ay **nauubos nang kaunti kada gabi**. Kapag tumayo ang player sa tabi ng sira at hinawakan ang X, mag-aayos siya kapalit ng bamboo. Kaya ang bamboo ay hindi lang pangtayo, pang-maintenance rin."

"Pagkatapos po ng gabi 2, 4 at 6, may **bangka** na dumadaong na may **survivor**. Si **Ka Inday** ay nagpapagaling ng Post, si **Migo** ay nagpapalakas ng radio, at si **Tonyo** ay bumabaril at libreng nag-aayos ng sirang defense. May Workshop din po para sa upgrades gamit ang ore: pickaxe, axe, boots, rod, at rifle."

**If asked (code):** *"Paano ang mga survivor? Magkakaiba sila ng ginagawa."*
**GABRIEL:** "Sir, `Survivor` po ay **abstract class**. Lahat po ay may parehong paglalakad sa lupa, trabaho, at drawing ng katawan. Pero bawat isa ay **kailangang magsulat ng `act`**, ang ginagawa nila tuwing gabi. Si Ka Inday ay `post.repair(1)` kada 6 segundo, si Migo ay `radio.restore(1)` kada 4, si Tonyo ay naghahanap ng pinakamalapit na lit na barko at tinatamaan ito. Isang `ArrayList<Survivor>` lang po ang hawak ng `GameWorld`, at tinatawag niya ang `act` nang hindi alam kung sino."
- *Follow-up: "Paano mo ginawang si Tonyo lang ang nag-aayos?"* → "Sir, may method po ang parent, `mendsDefenses()`, na `false` ang default. Si Tonyo lang ang nag-override at ginawang `true`. Tinatanong ng `updateMenders` ang lahat ng survivor, at ang sumasagot lang ng 'oo' ang gagawa. Walang `if (isTonyo)`."
- *Follow-up: "Ano ang pagkakaiba ng abstract method at normal na method?"* → "Sir, ang abstract method ay walang katawan at pinipilit ang anak na sumulat. Ang normal na method ay may default na puwedeng gamitin o i-override."

**If asked:** *"Paano mo nalalaman na sira ang defense?"*
**GABRIEL:** "Sir, may interface na `Durable`: `getDurability`, `wear`, `restore`, at iba pa. Net, Pana at Parol po ay `implements Defense, Durable`. Sa umaga, `for (Defense d : defenses)` at kung `instanceof Durable`, tinatawag ang `wear(1)`."

---

## 8. Winning, scores, endless

**GABRIEL (screen):** Press **L** (jump to the last night), then **N** through the phases (or let it run). Show the victory/ending scene briefly (ENTER skips), type a name, and show the high-score table. Mention **E** for endless.

**GIO:**
"Para po manalo, kailangan **mabuhay ang Post at ang radio hanggang matapos ang gabi 7**. Kapag nawala po ang Post o tumahimik ang radio, talo. Pagkatapos po ng panalo, may ending scene at puwede kang maglagay ng pangalan sa **high score**, na nase-save sa file. At kung gusto pa po, may **endless mode** na pagkatapos ng gabi 7, pataas nang pataas ang lakas ng kalaban."

**If asked (code):** *"Paano mo sine-save ang scores?"*
**GABRIEL:** "Sir, `highscores.txt`. Bawat linya ay `pangalan|gabi|post health`. Sa `HighScores`, binabasa po ito gamit ang `BufferedReader` sa try-with-resources, ginagawang `ScoreEntry` ang bawat linya, at nilalaktawan ang sirang linya. Sine-save po ito gamit ang `PrintWriter`. Ang listahan po ay `ArrayList<ScoreEntry>`, nakasort at hanggang lima lang."
- *Follow-up: "Paano mo isinort?"* → "Sir, ang `ScoreEntry` po ay `implements Comparable`. Sa `compareTo`, mas maraming gabi ang mauuna, at kung pareho, mas mataas na Post health. Pagkatapos, isang linya lang, `Collections.sort(entries)`."
- *Follow-up: "Bakit nasa labas ng src ang highscores.txt?"* → "Sir, ang JAR po ay read-only. Ang `data` at `res` ay nasa loob ng `src` para kasama sa JAR at nababasa gamit ang classpath. Pero ang scores ay kailangang isulat habang naglalaro, kaya ordinaryong file ito sa tabi ng game."

**If asked:** *"Paano mo nalaman kung panalo?"*
**GABRIEL:** "Sir, may `DayCycle` po. Ang phase ay enum: DAY, DUSK, NIGHT, DAWN. Ang gabi ay walang timer. Natatapos lang kapag naipadala na lahat ng barko at wala nang natitira. Kapag natapos ang gabi 7, `finished = true`, at doon po nagiging `WON` ang outcome."
- *Follow-up: "Bakit walang timer ang gabi?"* → "Sir, para fair po. Hindi puwedeng matapos ang gabi habang may barkong buhay. Kailangang talunin o mapigilan sila."

---

## 9. Back to the slides: art, OOP, files, testing

### 9a. Art (Jaron, optional, 20 seconds)
**JARON:**
"Ako po si Jaron. Ako po ang gumawa ng art at ng mga prompt para sa mga barko, puno, mine, at comic. Gumamit po kami ng AI image tool, at inilagay namin sa `CREDITS.md` na AI-assisted ang art. Sa code po, ang `Assets` class ang nag-aalis ng magenta na background para maging transparent ang bawat larawan."

*(If Jaron isn't there, Gio says: "Ang art po ay ginawa ni Jaron gamit ang AI image tool, at nakalista ito sa `CREDITS.md`.")*

### 9b. OOP slide (UML)
**GABRIEL (screen):** Show `docs/uml/uml-1-inheritance.png` and `uml-2-interfaces.png`.

**GIO:**
"Ito po ang OOP part. Sa kaliwa, **inheritance**: ang `Warship` po ay abstract na parent, at limang barko ang anak nito. Ang `Survivor` din po ay abstract na may apat na anak. Sa kanan, **interfaces**: ang `Defense`, ang `Durable`, at ang `Harvestable`. Lahat po ng defense ay nasa isang listahan, at iyon po ang **polymorphism**."

**If asked:** *"Ano ang encapsulation sa game mo?"*
**GABRIEL:** "Sir, halimbawa sa `Warship`: `private` o `protected` ang `health`. Hindi direktang binabago ng ibang klase. Tinatawag nila ang `hit(damage)`, at sa loob nito ay binabawasan ang buhay, dinadagdag sa floating number, at sine-set ang puting flash. Kaya kapag sinabi ng kahit anong klase na `hit`, sabay-sabay ang lahat ng epekto."

**If asked:** *"Ano ang pagkakaiba ng abstract class at interface? Bigyan mo ako ng halimbawa."*
**GABRIEL:** "Sir, ang abstract class ay para sa **pamilya na may shared na code**. 'Ang Skiff ay isang Warship.' Ang interface ay para sa **kakayahan**. 'Ang parol ay puwedeng magbigay ng ilaw.' Halimbawa, ang `Warship` ay may `x`, `y`, `health` at `move()`. Ang `Light` ay isang method lang, `lights(x, y)`, na puwedeng gawin ng Beam, Lantern, Flare at Parol kahit hindi sila magkamag-anak."

**If asked:** *"Bakit may `abstract` ang Warship, bakit hindi na lang class?"*
**GABRIEL:** "Sir, walang tunay na 'generic warship'. Kung hindi abstract, may makakagawa ng barko na walang itsura. Pinipilit ng abstract na bawat uri ay magbigay ng `drawShape`."

**If asked:** *"Ano ang `@Override`?"*
**GABRIEL:** "Sir, sinasabi nito sa compiler na ino-override ko ang method ng parent. Kapag nagkamali ako ng spelling, magiging error agad imbes na tahimik na bagong method."

### 9c. Architecture and organization
**GABRIEL (screen):** Show `uml-4-architecture.png` and the NetBeans project tree.

**GIO:**
"Sa project po, hinati namin sa mga **package** ayon sa trabaho nila: `core` para sa laro at rules, `entities` para sa mga gumagalaw, `defense` para sa mga itinatayo, `economy` para sa resources, `map`, `ui`, at `util`. Sa loob po ng `src` din ang `data` at `res`, para kasama sa JAR."

**If asked:** *"Bakit ang daming folder? Hindi ba puwedeng isang folder lang?"*
**GABRIEL:** "Sir, mga 70 files po ang project. Kapag isang folder lang, mahirap hanapin ang bug. Ngayon po, kapag problema sa barko, `entities`. Kapag shop, `ui` o `economy`. Bawat package po ay may iisang trabaho. Convention din po ito ng Java: ang package ay folder. Nakakatulong din po sa team: si Jaron sa `res`, si Gio sa `data` at docs, ako sa code."
- *Follow-up: "Bakit `atingdagat` ang pangalan ng package?"* → "Sir, 'Ating Dagat' po ang unang pangalan ng project. Nang naging 'Ang Huling Tanod', hindi na namin pinalitan ang package kasi kailangang palitan ang package line at ang bawat resource path sa bawat file, at malapit na ang code freeze. Internal na pangalan lang po iyon at hindi nakikita ng player."
- *Follow-up: "Bakit nasa `src` ang `data` at `res`?"* → "Sir, para po kasama sa JAR at nababasa gamit ang `getResourceAsStream` sa classpath. Walang absolute path, kaya gumagana sa ibang computer."
- *Follow-up: "Ano ang `build` at `dist`?"* → "Sir, ginagawa po iyon ng NetBeans: ang compiled na `.class` at ang `.jar`. Hindi po namin ine-edit at puwedeng burahin, babalik ang laman kapag Clean and Build."
- *Follow-up: "Bakit hiwalay ang `test`?"* → "Sir, hiwalay na source root po iyon para hindi kasama ang tests sa JAR ng laro."

### 9d. File I/O slide
**GIO:** "Ang game po ay nagbabasa at nagsusulat ng data: `island.txt` para sa mapa, `waves.txt` para sa mga barko, `nodes.txt` para sa resources, `voices.txt` para sa radio, at `highscores.txt` para sa scores. Kaya po madaling i-edit ang laro nang hindi binabago ang Java."

### 9e. Testing slide
**GIO:** "Mayroon po kaming **29 automated checks** sa `GameTests`: inventory, day cycle, waves, mines, scores at iba pa. Gumawa rin po kami ng bot na naglalaro ng buong pitong gabi, at random na key at click na pinatakbo ng 18,000 frames, at walang crash."

**If asked:** *"Bakit walang JUnit?"*
**GABRIEL:** "Sir, hindi pa po namin ito natutunan sa klase, kaya sumulat po kami ng simpleng `check(name, condition)` na nagpi-print ng PASS o FAIL. Kahit sino po ay puwedeng mag-run bilang normal na Java program."

**If asked:** *"Paano mo nalaman na gumagana?"*
**GABRIEL:** "Sir, tatlong paraan po: unit checks, bot na naglalaro, at fuzz. May bug po na nahuli ng bot na hindi namin nakita sa kamay: may event na hindi pala kailanman nangyayari sa normal na laro. Naayos po namin."

---

## 10. What we learned, what we cut, closing

**GIO:**
"Natutunan po namin ang **OOP sa mas malaking project**: inheritance, interfaces at polymorphism, kung paano hatiin ang isang malaking class sa maliliit (`GameWorld` ay hinati sa `ShipSpawner`, `SeaLife` at `Announcer`), file I/O, testing, at pagtutulungan bilang team."

"May mga **tinanggal po kami** para hindi maging magulo ang proyekto: ang Bakunawa event at ang storm. Nakalista po ang mga ito sa `docs/11-future-improvements.md` bilang mga susunod na idadagdag."

"Ang code po ay nasa GitHub: **github.com/Giiibbbs/Ang-Huling-Tanod**. Salamat po, Sir. Handa po kaming sumagot."

---

## Questions that can come anytime (and the answers)

**"Ginamit ba ninyo ang AI? Kayo ba ang sumulat ng code?"**
**GABRIEL:** "Sir, gumamit po kami ng AI tools bilang tulong sa code, docs at art, at nakalista po iyon sa `CREDITS.md`. Pinag-aralan po namin ang mga bahaging hindi pa naituro sa klase, kaya nauunawaan namin kung paano gumagana, at handa po akong buksan ang kahit anong file at ipaliwanag."
- *If he pushes: "Ipaliwanag mo ito."* → open the file; say: "Hayaan po ninyong buksan ko, Sir," and read the method top to bottom. **Don't guess.**

**"Hindi pa namin ito tinuro, bakit mo ginamit?"**
**GABRIEL:** "Sir, kailangan po ng project ang mga ito: inheritance at interface para sa maraming uri ng barko at defense, `ArrayList` kasi nagbabago ang bilang ng barko bawat segundo, at file reading para sa mapa at waves. Pinag-aralan po namin para sa project. Kaya ko pong ipaliwanag ang bawat isa."

**"Bakit ArrayList at hindi array?"**
**GABRIEL:** "Sir, nagbabago po ang bilang ng barko: may dumarating at may nalulubog. Ang array po ay fixed ang laki. Ang `ArrayList` ay lumalaki at lumiliit. Pero gumamit din po kami ng array kung saan fixed ang laki, halimbawa `char[][] tiles` para sa mapa at `int[]` sa `Inventory`."

**"Anong pinakamahirap na bahagi?"**
**GABRIEL:** "Sir, ang dilim na may butas ng ilaw, at ang pag-aayos ng `GameWorld` na masyadong lumaki. Naayos po namin ang una gamit ang `DstOut`, at ang pangalawa sa paghahati sa mas maliliit na class."

**"Ano ang bug na pinaka-natatandaan ninyo?"**
**GABRIEL:** "Sir, may event po sa dulo na hindi pala nagsisimula sa normal na laro kasi isang method ang nagre-reset ng state pagkatapos ng bawat gabi. Nakita lang po iyon dahil sa bot na naglalaro ng buong laro. Natutunan po namin na kailangan ng automated na test, hindi lang manual na laro."

**"Ano pa ang idadagdag ninyo?"**
**GIO:** "Sound, mas maraming kalaban, mas maraming folklore na event tulad ng Bakunawa at ang storm, na nasa `docs/11-future-improvements.md`."

**"Ano ang ginawa ng bawat isa sa inyo?"**
**GIO:** "Si Gabriel po ang lead programmer: architecture, game logic at file I/O. Ako po sa slides, presentation at playtesting. Si Jaron po sa art at UML."
*(Change this to match the real contributions before Dec 1.)*

---

## When something goes wrong

- **The game freezes or crashes:** Gabriel says "Sandali po, Sir, i-restart lang po namin," and restarts. Gio keeps talking about the slides and the OOP part. Keep the **JAR** ready in `dist/`.
- **A key doesn't respond:** Click the game window once (it needs focus), then try again.
- **You blank on a question:** "Sandali po, Sir, hayaan po ninyong buksan ko ang file." Open it, find the method, and read it aloud. It's fine to say "hindi ko po sigurado sa detalyeng iyan."
- **Running out of time:** Skip sections 5 and 8's endless mode. Go straight to 9 and 10.
- **Never say** something you're not sure of just to answer fast.

## Dev keys you'll use (only after F12)
**F12** turns them on. **N** skips the current phase, **L** jumps to the last night, **K** spawns a supply crate, **J** brings the survivors, **H** triggers the folklore visitors. **ESC** skips the comic. In the game: **WASD** walk, hold the **mouse** to harvest, **1 to 4** tools, click to place, **right-click** puts the tool away, **Space** steers the beam at the lighthouse, **F** flare, **X** hold to mend, **P** pause, **F1** help.
