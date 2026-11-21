# Changelog

## v2.2.0 (2026-12-10)

### Med Kits and ammo (2.2.0-test1)
Requested by Ultraslayerz.
- **Med Kits always heal you to full health**, as in Fortnite, whatever health you're on. They used to heal 50.
- **Carry up to 500 Light and Medium ammo** (SMG, Assault Rifle and Pistol), up from 99. It works like materials: past 99 the ammo slot holds them all as one stack, and anything over 500 stays on the ground.
- **Sniper ammo (Heavy) carries up to 50.** Shells and Rockets still stop at 99.

### Behind the scenes
- **The game log says what closed the game:** the window being closed (its X, Alt+F4, the taskbar or Windows), the Quit Game button, or Minecraft's out-of-memory screen, with the screen that was open and how long the game had been running. Melty had flagged games on 2.1.0.1 that "closed right after starting" with no crash, and the log only said "Stopping!".

## v2.1.0.1 (2026-11-17)

Two fixes for 2.1.0. Reported by Ultraslayerz.

- **Sand and sandstone can't be broken any more:** a friend dug into the sand with the pickaxe and got stuck in the hole. Sand (and red sand) never breaks now, not even in buildings, and neither does any sandstone block (sandstone, red sandstone, cut, chiseled and smooth, and their stairs, slabs and walls). Before, sandstone counted as stone, which breaks anywhere, and sand inside a desert building broke like a wall. Desert buildings made of sandstone can't be broken either now, and neither can a desert pyramid's coloured terracotta (its floor and its stripes), so nobody can drop into its treasure shaft (an 11-block pit walled in sandstone) and get stuck there.
- **0 health means down:** after fall damage a friend was left on 0 health and 0 shield but didn't go down. Health underneath is a fraction, so a fall could leave a bit under half a point, which the health number rounds to 0. A hit that leaves health showing 0 now knocks you (team modes) or eliminates you, the same as any other hit that takes your last health. The same goes for bots.

## v2.1.0 (2026-11-17)

### Storm, cars and reboot vans (2.1.0-test1)
- **The storm hurts your health, not your shield** (from Ultraslayerz: "Storm does health damage not shield (like fortinte)"), as in Fortnite. It used to take the shield first. Shots, blasts and the pickaxe still hit the shield first.
- **Boosting into an enemy hurts them** (30 damage, credited to the driver, shield first) **and throws them** a few blocks forwards and up. It only counts while boosting, never for teammates, and hits each person once a second at most. Just driving into someone still does nothing.
- **Whoever is in a car can't be shot, hit or blown up.** Shots, pickaxe hits and blasts on the people inside go to the car instead and wear it down (a pickaxe hit still gives metal). When the car is wrecked, everyone inside is thrown out unhurt, as before.
- **Boosting cars don't break the ground:** paths, farmland and the mountains' rock (calcite, dripstone, basalt and the like) were added to the ground they leave alone. Trees, builds, walls and the island's buildings still break.
- **At least 2 reboot vans inside every safe circle:** each new circle is picked to hold at least two vans if it can, and any still missing are put inside it (never on top of anyone). Every circle gets them except the very last one, which closes to nothing.
- Only teammates can get into a car with you (already the rule in 2.0.0).

### Sounds (2.1.0-test2)
- **Skydiving:** the wind rushes past as you fall, louder and higher the faster you go and louder still diving head down, and softer under the glider. A whoosh as you jump out of the bus, and as you close the glider to dive again. All made from scratch for Mineblox Royale (Fortnite's own sounds stay in its encrypted files, which we never open).
- **The glider** has its own sounds: it snaps open with a flutter of cloth, and folds away when you close it or land. It used to use Minecraft's elytra sound.
- **Car tires** roll on the ground with a low rumble that rises with speed and a little more round turns. No more squealing.
- **A more urgent storm warning** each time the storm starts to close in: a deep hit, then a two-tone alarm pulsing faster over a siren that rises with the wind. The storm makes no sound of its own while it closes in (2.1.0-test5; test2's whirling loop while it shrank is gone).

### Looks (2.1.0-test2)
- **The reboot card you're holding** sits at the bottom of the screen in its own blue tile to the right of the hotbar. "Holding <name>'s reboot card" shows just above the hotbar, not in the middle of the screen.
- **Gun stats** (from Ultraslayerz: "Gun stats (reload time, fire rate, damage)"): hover a gun in your inventory or a chest to see its damage (for its rarity, a shotgun's per pellet, and a headshot's), shots a second, reload time and magazine.
- **The hub's What's New board** lists what's new in 2.1 (2.1.0-test3).
- **Gun stats on screen** (2.1.0-test3, creator's pick C of four mockups): while you hold a gun, one slim line just above your materials shows its damage, shots a second and reload time, each with its own icon.
- **Facial expressions:** a new Expressions page in the Locker, right after Face. There are 15 of our own: 6 free (Big Grin, Wink, Happy, Surprised, Smirk, Angry), 6 unlocked by playing (Determined: 10 kills; Tongue Out: finish the obby; Worried: 10 bullseyes; Laughing: score 30 at the range; Victory Smile: a win; Too Cool: 3 wins) and 3 for gold (Sleepy 300, Heart Eyes 350, Starstruck 400). Each one replaces your Roblox face, and every face accessory (glasses, masks, beards...) sits on it the same way. Hover one to see it on you. Half the bots wear one too.

### More buildings (2.1.0-test2)
- **More buildings on every island:** 36, up from 26. There are three new kinds, each at least twice an island: a **gas station** (a canopy over two pumps, often a car filling up that breaks for metal, and a little shop), a **campsite** (two tents round a campfire) and a **barn** (with hay and a hayloft up a ladder). The gas station and the barn have two chests each.

### The hub (2.1.0-test4)
- **The obby timer is part of the hub panel:** it's at the bottom of the panel at the top of the screen, under a gold line, instead of floating over the middle of the screen in front of the jumps.
- **No more waiting once you're out:** when every real player is out of the match and back in the hub (H or Back to hub), the round finishes straight away. The hub used to say "Match in progress" until the end screen ran out. The next island also starts the moment the last real player is out, instead of waiting for the hub and for the match's first 2 minutes, and it's made at full speed once you're back in the hub.
- **After a win you stay put until you go back to the hub:** the winner (or a teammate on the victory stage) was sometimes sent to the hub as if they'd fallen off the obby, still holding the match's inventory and HUD (2.1.0-test5).
- **Room codes stay your own:** a copy of someone's world (say, a folder passed between two PCs) used to have the same room code as the original, so /rc couldn't tell them apart. Now a copy opened under another player's name while the original is open gets a new code by itself (2.1.0-test6).
- **The obby timer keeps running when you fall before checkpoint 1** (2.1.0-test5): you're back on the blue start and it carries on until you finish. It only stops early if you step off the blue start into the hub.

## v2.0.0 (2026-11-11)

A big update on top of v1.0.1: new modes, new weapons, cars, bosses, a shop, and a new look and sound.

### Modes and the hub
- **No Build:** Solo, Duos, Trios and Squads without building. There are four new portals for them in their own zone of a bigger, calmer hub. No materials are gathered, and bots don't build either.
- **A roomier hub:** the floor is bigger (111 x 104), with every board, the Sky Tower and the obby start out at its edges. The rules board, the portals, the spawn and the walkway sit on the hub's centre line, and the Battle Bus floats high over the middle of the hub instead of parking on the floor.
- **What's New board:** a new board on the east wall lists v2's big changes, for players coming from 1.0.
- **First-time control tips:** the first time you're by a car, drive or ride in one, or hold a grenade or a rocket launcher, a short tip over the hotbar says what to press. Each shows once, then never again for that Minecraft account.
- **Three Sky Towers: Easy, Normal and Hard** (creator: "3 different sky towers, Easy Difficulty, Normal/Intermediate Difficulty, Hard Difficulty"). **Easy** (20 high, big steps side by side, no gaps) stands where the Sky Tower was; **Normal** (30 high, the old Sky Tower) moved behind the spawn; **Hard** (45 high, single-block steps with gaps of up to 2 blocks) is new, in the south-east corner. Reaching each one's gold top the first time earns its preset: **Cloud Hopper** (Easy), **Sky Climber** (Normal) and **Summit Legend** (Hard).
- **Obby timer:** it starts the moment you touch the first red jump and stops at the gold platform, under the hub's hint while you run. Falling back to a checkpoint keeps it running; going back to the blue start or onto the floor stops it. At the finish it shows your time with "New best!" or your best. Finishing in 45 seconds or less earns the **Quick Feet** preset, 30 or less **Speedster** and 15 or less **Lightning Runner**.
- **A welcome in chat** as you join a world: "v2.0.0 is here, full changelog at https://minebloxroyale.com", then "Join the Discord: https://discord.gg/7y2z4eB3SH", each address a link you can click.
- **Six new presets** from the towers and the obby timer, each a whole new outfit; every piece also shows in its own Locker section once earned, and they follow you into every world like gold purchases.
- **Obby checkpoint 0:** the blue obby start sits right on the floor's edge, and standing on it starts your run. Fall before the first checkpoint and you're put back on the blue start, not at the spawn. Step back onto the grey floor and it's cleared. The course starts a block closer, so the first jump is 3 blocks, not 4.
- **One-click party invites:** clicking **[Accept]** on a party invite joins the party straight away. It used to put the command in the chat box and wait for Enter.

### Gold and the Locker shop
- **Gold:** earned in matches for eliminations, a top 10 or top 5 finish, playing a match, a Victory Royale and eliminating a boss. Gold follows you into every world.
- **Shop tab in the Locker:** buy emotes, cosmetics, pickaxes and contrails with gold. What you buy is yours for good.
- **The Shop says what everything is:** its items sit under their category's title (Pickaxes, Contrails, Emotes...), and hovering one shows it on you: a pickaxe in your hand, a contrail trailing as you skydive, an emote danced. Something you've bought leaves the Shop and sits in its own tab, and buying it tells you which. Items you already own show on you too when hovered, and the Shop shows the pickaxe you have on in your hand.
- **The Pickaxes tab shows your pickaxe** in your hand on the preview, and hovering any pickaxe or contrail you own shows it on you.
- **Pickaxe skins, all made in Blender:** candy, ice, lava, lollipop and neon, plus Fortnite-style designs of our own. The Royal Cleaver (a gold crescent axe with a crown, it was the Golden Pick) and the Prism Breaker (a crystal axe, it was the Diamond Pick) keep their unlocks. New for gold: Riff Ripper (an electric guitar), Scoop Smasher (an ice cream cone), Pizza Slicer and Boom Pick (a firework rocket). New to unlock: Storm Splitter (5 wins), Bone Breaker (100 eliminations), Bullseye Breaker (30 bullseyes) and Flint Hunter (range 55).
- **Presets for gold:** Victory Royale (1500), Storm Raider (1200), Neon Rider (1000) and Sweet Tooth (900), with 25 new items among them: a Victory Crown, a Storm Hood, a Victory Banner and a Hoverboard made in Blender, and new looks for hair, faces, back bling, shirts, pants and shoes. Buying a preset makes every piece yours, each in its own tab. Those pieces only come with their preset. Hovering a preset shows the whole outfit on you. The old presets haven't changed.
- **New emotes:** the Griddy, Default Dance, Orange Justice, Boneless, Take the L, Electro Shuffle, Fresh and Hype (400 to 800 gold). All are animated in Blender with nothing clipping.

### Emotes
- **18 emotes redone after testing:** Wave and Double Wave (the arm up and out, waving from the elbow, no longer stubby), Salute (fingertips to the brow), Clap (the hands meet), Disco Point (from high overhead right down to the other hip), Drum Solo (at a drum kit), Air Guitar (the strumming arm across the body), Karate Chop (a jumping chop that lands in a wide stance), Swim (a real front crawl, no windmill), Flex (just flexing), Raise the Roof (pumping straight up with little jumps), Hula (hands on hips, the hips circling all the way round), Smooth Slide (one foot steps out, the other drags in, and the body moves with them), Wave Ripple (the arm wave), Griddy (slower, hands to the eyes), and Orange Justice, Boneless and Fresh (the Carlton) made like Fortnite's.
- **Emotes with props, made in Blender:** Drum Solo plays a drum kit with sticks; Rock Out plays a guitar (now a strumming rock emote, with a big overhead strum); Tap Dance has a top hat and a cane; Lasso Twirl has a rope; Boxing has gloves; Cheer has pom-poms; Breakdance Spin has a cardboard mat and a boombox; Hero Fly has a cape; Electro Shuffle has glow sticks. They show in matches, in the hub and in the Locker preview.
- **More emote fixes:** Wave and Double Wave swing the forearm side to side from the elbow (between their keyframes they used to swing it front to back). Clap claps smoothly, together and apart at the same pace. Boxing's gloves now cover the whole hand, with the thumbs on the inside. Breakdance Spin rests the head, and any hat or hair on it, on top of its mat. The Lasso Twirl's loop spins round as it's twirled. The Swim's arms come up and over smoothly (they used to flatten out sideways and curl over mid-stroke).
- **Emote music:** every emote has its own music, made from scratch to suit it: a whistled tune for the Wave, a robot groove for the Robot, a stomp-and-clap for the Clap, surf rock for the Swim, a cowboy banjo for the Lasso Twirl, a goofy kazoo for Boneless and Take the L, and more. It's in step with the dance, and the dance's moves make sounds: a clap on each Clap, the Drum Solo's stick strikes on the kit, Rock Out's strums on the guitar, the Tap Dance's taps, a whoosh with every turn of the lasso. While you dance, your own game music goes quiet and comes back when you stop. Players near you hear your emote music coming from you, and their own music keeps playing. The Locker preview plays it too.

### Gliders and contrails
- **Gliders now animate:** they pop open out of your back, sway as they ride the air, bank into turns, and fold away when you land. The animation is keyframed in Blender.
- **Contrails:** a new Locker tab with 14 of them. Light trails stream from your hands while skydiving and from your glider's wingtips while gliding: streak, rainbow, candy stripes, neon, sparkle, flame, ghost wave and bubbles. Some are free, some are unlocked, and some cost gold.
- **Smooth contrails:** every trail follows a smooth curve and starts right at your hand, and striped ones (Candy Stripe) have sharp stripes that slide along instead of jumping.
- **Ten more contrails, 24 in all**, with four new looks: a jagged lightning bolt that flickers, a twisting ribbon, retro pixel blocks and beating hearts. For gold: Lightning Strike, Twister, Pixel Trail, Lovestruck and Inferno. To unlock: Storm Surge (25 eliminations), Royal Ribbon (3 wins), Arcade (10 bullseyes), Sweet Hearts (range 40) and Frostbite (15 eliminations).
- **A new skydiving animation, made in Blender:** belly down with your arms spread wide, elbows and knees bent, and a little flutter. Look down and you tip into a head-first dive with your arms swept back.

### Shooting
- **Hip and aim:** a gun is carried at the hip and raised into the aim when you aim down the sights.
- **Recoil on every gun:** the arms and body kick on each shot, and so does your view, each gun by its own amount.
- **Visible bullets:** tracers fly from the muzzle to where each shot lands, with a muzzle flash, sparks and dust on impact, and a red puff on a hit. The sniper leaves a smoke trail.
- **Rocket launcher:** a slow rocket you can see, which explodes where it hits. It hurts players and bots, breaks builds and buildings, and does 300 damage to cars. Rockets have their own ammo slot, never a hotbar slot.
- **Grenades:** left click throws one in an arc. It bounces and explodes after 2.5 seconds. Up to 6 fit in one slot.
- **Aim grenades with a blue arc:** while you hold a grenade, a blue line shows exactly where it will fly, with a ring where it first lands. The grenade follows the line, bounces and all.
- **You can see grenades:** a thrown grenade tumbles through the air, bounces a little like a real one, then lies on its side until it goes off. Before, it was drawn far too small to see.
- Bots use both: grenades against players behind cover, rockets against players among builds or in groups.
- Rocket launchers, rockets and grenades turn up about twice as often as in the first test.

- **Shots come out of the barrel:** tracers and the muzzle flash start at the end of each gun's barrel, at the hip and aiming, and rockets leave the launcher's tube.
- **The grenade arc shows only while you aim** (right mouse held). Left click still throws.

### Cars
- **Drivable cars:** F gets in, W A S D drive, Space boosts and Shift gets out. Up to 4 fit in a car: the first one in drives, and only their teammates can join.
- **Fuel:** about 5 minutes per car, with no refuelling. Each car has 4 boosts, and each boost costs 30 seconds of fuel.
- **No shooting from a car.** Boosting smashes through buildings, but hills and water stop you.
- **Car HUD:** the fuel, boosts and the car's durability (out of 600) show where the ammo usually is.
- **Bots drive too,** heading for the safe zone.
- **Cars come alive:** the wheels turn with the speed and the front ones steer, and the body leans out of turns and dips when braking. Getting in, the door swings open, you climb in and it shuts behind you. This works for parked cars too.
- **Riders sit inside every car:** players and bots sit at the same height, and each kind of car has its own seats. A Roblox avatar sitting down is taller than most cars, so riders are drawn a little smaller once they're in, and nothing pokes through the roof. In a pickup truck, the two in the back ride in the open bed.
- **The camera pulls back while you drive,** so you can see your whole car and its boost trail.
- **Car sounds:** an engine that revs with your speed, squealing tires in fast turns, a boost of its own, and doors opening and shutting.
- **Boost trails:** a new Locker tab, all for gold. Your trail streams from the back of any car you drive while it boosts: Nitro Flame, Blue Blaze, Rainbow Rocket, Neon Streak, Gold Rush, Thunder Road, Candy Rush and Toxic Fumes. The tab shows a car from behind and the side with the trail you hover.

- **Nothing in your hands in a car:** no held item poking through the roof, no aiming, and no heals or shields while you ride.

### Bosses
- **Four bosses per match, out of six:** The Blockbuster (pump shotgun), Captain Bloxbeard (sniper), Agent Noob (assault rifle), Sergeant Bacon (SMG), Doctor Kaboom (rocket launcher) and Sheriff Noobly (pistol). They guard lairs you can see from a distance, and their icons show on the minimap and the map.
- **Boss health:** 200 health and 100 shield, shown on a bar over the boss's name (shield over health, both bars the same size).
- **Fair boss fights:** a boss can't take you out in one shot. Bosses aim at your chest with the odd headshot, their own shots do a little over half of what their gun does in your hands, and no single shot, blast or rocket from a boss does more than 90. Ordinary bots aim at your chest too, and none of their shots does more than 120, so no bot can take you from full shield and health in one shot (your own shots aren't capped).
- **Boss rarity:** a new red rarity above Mythic. Each boss holds and drops its own gun at Boss rarity, plus its loot and 50 gold for whoever eliminates it. Boss guns never come from chests. The hub's Gun Rarity board has the new row.

### The island
- **Bigger buildings:** warehouses, two-storey houses and forts, with more chests. There are now 26 buildings per island.
- **Reboot vans on every island, in every mode:** 8 of them, half near the middle and half out towards the edge, so some are inside the circle and some outside. They're all on the map and the minimap from the start. In Solo they're just there, with no one to bring back.

- **Buildings spread out:** at least about 16 blocks between buildings, on open, level ground with room round them. Trees in the way are felled whole and the ground round a building is sloped, so there are no half trees or sheer cuts.

### Matches
- **A smooth Battle Bus ride:** the bus no longer jumps back and forth while it flies. Your game used to snap it to every position the world sent while also moving it itself; now it glides at its own speed and only eases into step with the world.
- **Your team can still bring you back:** in Duos, Trios and Squads the match no longer ends the moment you (the only real player) are eliminated. While your reboot card is out and a teammate still stands, you watch your team and the match goes on; it ends when your team is out or the card runs out.
- **A picked-up reboot card never runs out:** a card only runs out while it lies on the ground (90 seconds, from the start again if whoever carries it is eliminated and drops it). The squad list says CARD PICKED UP while a teammate carries yours.
- **The Battle Bus drops everyone before the storm:** anyone still aboard jumps just before the bus would fly into the storm's wall, bots included.

- **A new Victory Royale screen.** Solo: a slanted gold #1 VICTORY ROYALE banner over the game, with light rays and confetti while the camera circles you, then a results card: eliminations, total damage, time survived and placement, the gold you earned counting up, and how close you are to the next Shop item. Duos, Trios and Squads: movie bars and your whole team on a stage with name plates, then the results with a row for each teammate (eliminations, damage, revives, reboots) and the team's totals. With a victory fanfare of our own.
- **Winners stand still:** after a Victory Royale you can't move, shoot, build or use items, but you can emote as much as you like, and bot teammates emote too.
- **The team's podium:** in Duos, Trios and Squads the winners stand on a stepped podium with gold trim, each on a pad of their own color, with lights and a backdrop. The screen stays black for a moment while the podium loads, then the camera sweeps across the team. When the results card comes up, it sits on the right with the team still in view. The podium always goes up high over the island, even when the match ends just after the bus leaves.
- **The results card fits:** it's laid out from what's on it, so the emote row and the buttons never overlap, and it closes by itself when you're back in the hub.
- **The results card stays up:** Esc doesn't close the Eliminated or Victory Royale card and drop you back into the island; it stays until you press Back to hub or Spectate, or you're back in the hub. Picking an emote with B brings it straight back.
- **Bots move like players:** they walk and sprint at a player's speeds, sprint-jump across open ground, crouch now and then, turn their aim smoothly, look around, and climb out of water.

### Look and sound
- **A cleaner, smoother HUD in Fortnite's style:** rounded panels, icons made in Blender, smooth lettering, and a Fortnite-style hotbar in matches. Fortnite's own HUD is locked in its encrypted files, so all of this is ours.
- **A bigger HUD:** every panel is about 15% bigger: health and shield, the hotbar, ammo and materials, the minimap, the compass, the storm banner, the teammate list and the "Hold F" prompts. On a screen narrower than 1920x1080 it shrinks just enough that nothing overlaps.
- **The bar under the minimap is exactly the minimap's width** in every mode, team modes too.
- **Launcher badges:** a small badge in front of every player's name shows the launcher they play from, for everyone to see: Melty, Prism Launcher, MultiMC, Modrinth App, Lunar Client, CurseForge, ATLauncher, GDLauncher or the Minecraft Launcher. The badges are our own designs in each launcher's colors.
- **Owner and Beta Tester badges:** a gold OWNER badge with a crown floats over Pixel2215YT's name tag, and a purple BETA TESTER badge with a flask over creaper89O1's and ultraslayerz's, on a line of their own, for everyone to see. They go by Minecraft account, so nobody gets one by taking the name.
- **Country flags:** a small flag after each player's name shows the country they're playing from. When the game starts it asks Cloudflare which country its internet connection is in, and only the country is shared, never the address. `/flag off` hides yours and `/flag on` shows it again; the first time yours shows, the chat says how, and the hub's What's New and Commands boards say so too. The flags are flag-icons' (MIT), every country's.
- **The hub panel is simpler:** no more player counts for each mode's portal.
- **Less lag:** models far away are drawn from lighter copies (made in Blender), models send half as many points to the graphics card, the HUD is drawn in a few pieces instead of hundreds, and the next island isn't built while the Battle Bus is flying and everyone is dropping in.
- **3D items in the hotbar and inventory:** every gun, heal, shield, grenade and pickaxe shows as its own 3D model, guns in their rarity color, instead of a flat pixel picture. The hub's Gun Rarity and Heals & Shields boards show the 3D models too.
- **3D ammo, materials and reboot card, made in Blender:** open ammo boxes with their rounds standing in them (Light, Medium and Heavy Bullets), three shotgun shells, a rocket lying across its slot with its fins and a pointed red warhead, a crossed stack of planks, a pile of bricks, riveted steel plates with an I-beam, and the reboot card with its portrait and gold chip. The HUD's rocket icon is the new rocket too.
- **Our own sounds:** a shot sound for each gun type (rarities sound the same), a new storm warning, rocket and grenade blasts, and two battle music tracks in matches. The harder track plays in the last circles.
- **Heal and shield sounds:** a bandage rustling while you heal and a fizzing gulp while you drink a shield (instead of Minecraft's eating and drinking), then a warm chime as your health goes up or a bright shimmer as your shield charges. You hear bots and other players heal too.

- **Chat sits above the health and shield panel** instead of over it.
- **A cleaner Locker:** it's drawn in the HUD's smooth style. The tabs are a clean list with the open one lit. Items are rounded tiles with their names in full, never cut off. What you have on (or picked for your wheel) gets a gold edge, locked items are dimmed with a lock, and the Shop shows prices with the coin. The match HUD stays out of the way while it's open, and the emote wheel (B) matches, its names centred and bigger. It grows with your window, up to about a third bigger, so the lettering is easy to read on a big screen.
- **Your gold in the Locker:** the gold you have shows at the top right of the Locker on every tab, even with everything unlocked.
- **NEW on what you've just unlocked:** an item you unlock by playing (eliminations, wins, the obby, the range) has a red NEW badge in the Locker until you hover it, its tab a red dot, and the hub's hint says "K: Locker (NEW)". Things bought with gold don't, as the Shop already shows them.
- **The Soldier preset redone:** a real woodland camo with big patches in four colors, the same size on the shirt, its sleeves, the pants and the helmet, and a plain webbed army pack.
- **Every hat fits every haircut:** all 1,176 hat and haircut pairs were checked from four sides, and nothing pokes through any more. Hair no longer shows on top of the Fire Helmet's and Explorer Hat's brims or the Top Hat's. The Party Hat is wider, so there's no bald ring round it. With an afro, the Top Hat, Traffic Cone, Fedora and Party Hat sit on top of it. Headphones go over curly hair and pigtails (the pigtails are tied behind the ear cups). The Halo floats higher over spikes and a mohawk. A mohawk's crest stays under hats and crowns, and its middle no longer shows the scalp. The bunny and cat ears' headband follows the head with no loose ends. The Tiara shows along the sides and ends neatly, also on an afro. The Storm Hood's trim lies flush. The Dominus wings fan out from a brooch, with no dent in the hood. And surfaces that flickered where a hat, haircut or face piece overlapped (Beanie, Viking, Pirate Hat, crowns, Knight Helmet with beards, the domino mask) are apart.

### Fixes
- **Skydiving without your glider hurts** (creator: "After skydiving, if the glider isn't deployed, fall damage should be taken"): the drop used to cancel fall damage all the way down, even with your glider put away (Space closes it). Now only an open glider saves you: close it and you take fall damage from where you closed it, as from any fall. It still opens by itself near the ground.
- **Eliminations nobody made say what did it**: fall damage, lava, fire, drowning, an explosion, the void or the storm (it always said the storm).
- **Chests never face a wall** (creator: "in some buildings, chests face the wall so some items glitch outside of building"): every chest faces its most open side, and when it's opened its loot comes out of its most open side (straight up if it's boxed in), so nothing goes through a wall.
- **Rockets, grenades and boosting cars leave the grass alone**, and loot chests stand on grass again: Minecraft 26.3 moved grass, podzol, mycelium, mud and moss out of the dirt group the game used for the ground, so blasts and boosts broke the grass and fewer chests were put out on grassy ground.
- **Building on Fortnite's grid** (also in 1.2.0; from a tester on 1.0.1: "In Fortnite the building is grid snapped so no matter where you try to place builds the builds will never be uneven or go into each other"): every piece now sits on the grid's lines, as Fortnite's do. A wall stands on the line between two tiles, so it's the same wall whichever side you build it from (before, walls from either side stood a block apart). A floor lies on its storey's line, and a ramp runs from one line to the next, so one ramp's top is the next one's bottom. Where pieces meet they share those blocks instead of fighting over them (a wall under a floor used to lose a row to it), and a shared block stays while any piece still has it. Ramp rush works from anywhere on a ramp, even mid-jump: the next ramp carries on up from the top of the one you're on, and a wall goes in front of it instead of across your way (before, you had to reach the very top edge first).
- **No more frame drops as the storm closes in** (also in 1.2.0; the drops were in 1.0.1 too): the minimap and the big map drew the storm's edge and the next circle a pixel at a time, thousands of separate pieces every frame once the circles were on the map, and Minecraft's HUD checks each new piece against the ones before it, so it got slower and slower. Now the storm, its rings and your arrow are one piece each. The sniper scope's dark surround (about 2,900 pieces a frame) is one piece too.
- **Better hitboxes** (a player's Melty review: "hitbox not so good"): shots now hit what you see.
  - **The body you see:** players and bots are drawn as blocky Roblox bodies, 1.44 blocks shoulder to shoulder with their arms, but Minecraft's hitbox is a 0.6-block column, so shots on the arms and the edges of the torso went straight through. Your shots now also hit the body's own legs, torso with arms and head, turned the way it faces (the column still counts too). A crouching, crawling, seated, skydiving or gliding body keeps the column.
  - **Lag:** you see other players and bots where they were a moment ago (your ping, plus Minecraft smoothing their movement), and your shot reaches the host later still. The host now remembers where everyone was over the last 0.6 seconds and counts your shot against where the target was on your screen.
  - **The crosshair:** the camera is over your right shoulder, so the line from your eyes and the crosshair's line aren't the same. The hit now follows the crosshair's own line from the camera, and the bullet still needs a clear path from your gun (a wall in the way takes the shot).
  - **Headshots** count from the neck up on a standing body (they used to start at the shoulders).
  - Bots' own shots keep the old column, so how often they hit you stays as it was.
- **Carry 500 of each material** (creator: "yeah, 500. DO what's easiest to ensure players have 500 of each Material. (Wood, Stone/Brick, and Metal)"): wood, brick and metal each go up to 500 instead of 99, still in their one slot. Minecraft can't stack past 99, so past that the slot holds one item that stands for them all; the HUD, the build bar and the inventory show the real number. An eliminated player drops their whole amount, picking it up fills you to 500 and leaves the rest on the ground, and bots carry 500 too. Checked offline first: 300 random games of harvesting, building, dropping, merging and picking up, with nothing ever copied or lost.
- **Every building key can be changed** (Ultraslayerz, via the creator: "custom keybinds for building (changing mats, open build gui, placing, changing type of build, etc."): Options > Controls has a Mineblox Royale: Building section with build mode on / off, place (hold to keep building), switch material, and a key each for wall, floor and ramp. Each starts on the key it always used (G, left mouse, right mouse, 1, 2, 3). While you're building, a build key wins over anything else on the same key, so they can go on Q, E, F or C as in Fortnite without dropping items or opening the inventory. The build bar shows the keys you picked.
- **Out of materials? Building carries on with the next one you have** (creator: "when you build and run out of mats it should automatically switch to whatever mats you have available so you dont have to do it manually"): run out of wood and the build bar switches to brick, then metal, by itself (wood, brick, metal, round again), even while you hold the button down. Right-click still switches by hand.
- **Slurp Juice heals health first, then shield** (from a tester: "Health first, then shield. not same time"): it used to fill both at once. Now it gives health until you're at full health, and only then shield: up to 100 health, then up to 100 shield (it was up to 75 of each; creator: "should be 100 and 100 for Slurp Juice"), 2 points a second. The hub's Heals board says so.
- Opening the creative inventory crashed the game (2.0.0-test1).
- The log notes for Minecraft's sign-in, Realms and e4mc from Melty's 1.0.0.3, so Melty doesn't mistake them for errors loading the mod.
- From Melty's 1.0.0.4: old islands are removed from the world folder when it opens (they used to fill the disk, about 100 MB a match), and a minimized window, Windows' performance counters being off and Windows blocking the bundled ffmpeg are each one plain log line instead of a long error.
- From 1.0.1.1 and 1.0.1.2 (the fixes for what players' Melty reported on 1.0.1): e4mc's relay libraries come with the game; when e4mc's relay can't be reached, friends still get in through Melty with the host PC's own address; a closed world's address is taken back; a Melty join that fails three times goes back to your own world; new islands wait for disk space; old islands are cleared in the demo world too; the Melty download carries only the mods and the minebloxroyale folder (Melty sets up Minecraft itself).
- From 1.0.1.3: friends can press Join in Melty while the host's game is still loading (Melty gives every game a port, so the host shares its address from the start); a friend who can't get in yet waits in their own world, with a [Join them] button (`/rejoin`) to try again.
- From 1.0.1.4: after a crash, the next start says what crashed, in the log and (for a graphics driver crash) in the chat with where to update the driver.
- From 1.2.0.1 (players' Melty on 1.2.0): **no more ffmpeg**, which Windows' Smart App Control blocked as unsigned so Melty couldn't start the game; Roblox sounds decode inside the game (OGG with Minecraft's own decoder, MP3 with Windows' own), the same sound, and the downloads are much smaller. **No crash in the world** from items, mobs or old hub text removed while Minecraft was still going through the land they loaded with ("Exception in server tick loop"). **The island waits while Windows is low on memory** and goes easier on 8 GB PCs, and **the next island's search waits** until 2 minutes into the match. **After Minecraft's own crash report the next start says what it was**, and the log notes what the game is doing once a minute.
- **Fall damage comes off your health, not your shield** (from 1.2.0, creator: "fall damage should take away from health not shield"), as in Fortnite. Shots, blasts and the rest still hit the shield first.
- From 1.2.0 (players' Melty, 1.0.1.5: a crash inside NVIDIA's OpenGL driver, `nvoglv64.dll`, about 3 minutes in): after a crash, the next start says what the game was doing (where you were, the screen open, frames per second, entities, render distance, window size, OpenGL or Vulkan), in the log and melty.log line, so players' reports carry it; a second graphics driver crash in a row also suggests Minecraft's own other graphics API in the chat (Options > Video Settings > Graphics API > Prefer Vulkan (Experimental), or back to Default). The heaviest drawing (the storm on the maps, far-away models) was already made much lighter in 2.0.0.
- From 1.0.1.5: no crash opening the Locker in a small window (Minecraft's own 854 x 480, or minimized), and graphics driver shader-compiler crashes get the update-your-driver line too.
- **Out of memory? A popup says what to do** (players' Melty, 1.2.0 and 1.2.0.1: games on PCs with no memory left closed by themselves, and the player was never told why; creator: "Rather than in the chat, make a popup on screen so they can't ignore it"): when a game closes because Windows had no memory left to give it, the next start puts up a popup saying so, with what to do: close other programs (web browsers, Discord, other games), or let Windows manage its page file size.
- **World storage** (creator: "an option in the menu ... to change the path drive of cache/island building that way it leaves everyone's C: drive alone if changed"): Options > World storage keeps your world and its islands on another drive, with the space free on each. Pick one and the world saves and closes, moves there (every file checked before the old copy is removed), and opens again. If that drive isn't plugged in when the game starts, the game says so and waits, with Try again or the game folder instead. Melty's own copy of Minecraft stays where Melty keeps it.

## v1.2.0.1 (2026-10-28)

Fixes for what players' Melty reported on 1.2.0 (creator: "lets fix all 7 bugs on v1.2.0 from melty reports, upload as v1.2.0.1").

- **Melty can start the game on PCs with Windows' Smart App Control** ("Windows' Smart App Control blocked this mashup's ffmpeg.exe because it isn't signed. Melty can't start it on this PC", and "Windows refused ffmpeg.exe"): the game no longer brings ffmpeg at all. The Roblox sounds from your own Roblox install are decoded inside the game instead: the OGG ones with the decoder Minecraft already has, the MP3 ones with Windows' own MP3 decoder. Checked against ffmpeg on all 7 Roblox sounds: the same sound. The ffmpeg an older version left in the game folder is removed, and the downloads are much smaller.
- **A crash in the world ("Exception in server tick loop", ConcurrentModificationException):** vanilla items, mobs and old hub text that turn up as land loads were removed on the spot, while Minecraft was still going through that land's entities, which broke it. They're removed a moment later instead.
- **Games on PCs with little memory closing by themselves** ("Closed right after starting": an 8 GB PC ran out of memory, Windows' page file down to 8 MB, while the first island was made): the island now waits while Windows is low on memory (the hub says "low on memory: close other programs"), and on PCs with 8 GB or less it makes fewer chunks at once.
- **Less going on as the bus flies:** the search for the next island (about 17 seconds of reading the land) also waits until 2 minutes into the match now, like making it already did. A crash inside NVIDIA's graphics driver came just after a drop began.
- **Crashes say more next time:** after Minecraft's own crash report (like "Loading native libraries"), the next start says what it was, and once a minute the game's log notes what it's doing (the menus, the hub or a match, the screen open, frames per second), so a crashed game's own log says what was happening.
- Not changed in the game: "Waiting for the host's game to open" and "That game has ended" are Melty telling a friend that the host has closed their world or their game; the host's address is shared the whole time a world is open.

## v1.2.0 (2026-10-20)

1.0.1.5 (every connection fix from 1.0.1.1 to 1.0.1.5) with Fortnite-style building, from a tester on 1.0.1 ("In Fortnite the building is grid snapped so no matter where you try to place builds the builds will never be uneven or go into each other").

- **Building on Fortnite's grid:** every piece now sits on the grid's lines, as Fortnite's do. A wall stands on the line between two tiles, so it's the same wall whichever side you build it from (before, walls from either side stood a block apart). A floor lies on its storey's line, and a ramp runs from one line to the next, so one ramp's top is the next one's bottom. Where pieces meet they share those blocks instead of fighting over them (a wall under a floor used to lose a row to it), and a shared block stays while any piece still has it.
- **Ramp rush from anywhere on a ramp:** building a ramp while you're on a ramp facing up it carries on up from its top, wherever you are on it and even mid-jump; a floor ahead does too, and a wall goes in front of the next piece instead of across your way up. Before, the next ramp started at the bottom of the one you were on until you'd reached its very top edge.
- Bots build on the same grid; one opening its box breaks the right wall (the corners are shared now).
- **Fall damage comes off your health, not your shield**, as in Fortnite (creator: "fall damage should take away from health not shield"). Shots, blasts and the rest still hit the shield first.
- **Less lag** (creator: "lag is bad in game for v1.2.0"), the speed-ups 2.0.0 already has:
  - **The next island waits until 2 minutes into a match.** It used to be made from the moment the bus took off, right through the bus ride, the drop and the first fights, when every game is busiest (in an earlier profile it took 43% of the processor).
  - **The storm on the minimap and the map is drawn in one piece.** Its edge and the next circle were drawn a pixel at a time, thousands of separate pieces every frame, and Minecraft checks each new piece against the ones before it, so it got slower as the circles came into view. The sniper scope's dark surround the same.
  - **Lighter models far away:** every model over 1,500 triangles has a copy a tenth the size or less, drawn once it's far enough that you can't tell (hats, hair, back bling, shoes, gliders, cars, chests, the bus, vans, items on the ground). Every model also sends about half as many corners as before (the same shapes).
- **The NVIDIA driver crash players' Melty reported on 1.0.1.5** (creator: "included in v1.2.0, add a fix for the latest Melty 1.0.1.5 crashlog"): the game closed inside NVIDIA's OpenGL driver (`nvoglv64.dll`, c0000409) about 3 minutes in, on an RTX 5070 (and once before on 1.0.1.3). Nothing in the mod leaks graphics memory (every texture is made once; everything is drawn through Minecraft), so the heaviest graphics work the mod does is what changed: the storm on the minimap and map, drawn as thousands of separate pieces every frame, is one piece now, and far-away models are a tenth the size (above). And so the next one can be pinned down:
  - **After a crash, the next start says what the game was doing:** every 5 seconds the game notes where you were (menus, hub or match), the screen open, frames per second, entities, render distance, window size and OpenGL or Vulkan, and after a crash that goes in the log and melty.log line, so players' Melty reports carry it.
  - **A second graphics driver crash in a row** also suggests Minecraft's own other graphics API in the chat line: Options > Video Settings > Graphics API > Prefer Vulkan (Experimental), or back to Default if it was already on Vulkan. Mojang marks Vulkan as experimental, so the game never switches by itself.

## v1.0.1.5 (2026-10-19)

Fixes from what players' Melty reported on 1.0.1.4.

- **No crash opening the Locker in a small window:** in a window narrower than the Locker's list (Minecraft's own 854 x 480 window, or a minimized one), the preview of you had no room, and the game asked the graphics card for a picture of no size and crashed (OpenGL error 1281). The preview now just waits until the window is big enough.
- **More graphics driver crashes recognised:** a crash in a graphics driver's shader compiler (NVIDIA's `nvgpucomp64.dll`, AMD's `amdxc64.dll`, Intel's `igc64.dll`) now also gets the chat line on the next start saying to update the driver.

## v1.0.1.4 (2026-10-18)

Help for crashes, from what players' Melty reported on 1.0.1.3 (a crash inside NVIDIA's graphics driver, and one that left no log).

- **What crashed, and how to fix it:** if your last game closed by itself, the next start finds out why: from Java's own crash file, or from Windows' crash report when Java couldn't write one, like a crash inside a graphics driver. If it was your graphics driver (NVIDIA, AMD or Intel), the chat says so once you're in your world, and where to update it, which usually fixes it.
- **Better reports:** the cause also goes into the game's log and melty.log, so the reports players' Melty sends say what crashed, not just that it did. Java's crash files are moved into `minebloxroyale/crashes` once read.

## v1.0.1.3 (2026-10-17)

Friends who press Join in Melty before the host's world is open no longer get stuck on "Waiting for the host's game to open".

- **The host can be joined from the start:** Melty gives every game a port to open its world on, so the host's game shares its address the moment it starts, not once its world has loaded. Melty only starts a friend's game once the host has an address; friends who pressed Join while the host was still loading used to get "Waiting for the host's game to open" and no game at all. e4mc's address still takes over once the world is open.
- **Waiting in your own world:** a friend whose game can't get into the host's yet (still loading, or unreachable) goes to their own world after three tries, and the chat says so with a **[Join them]** button. Clicking it, or typing `/rejoin`, tries the host again; if their world still isn't open, you're back in your own.
- A world opened again later (after `/rc` or the title screen) shares its address straight away too.

## v1.0.1.2 (2026-10-16)

A fix for friends who pressed Join in Melty and were left on "Waiting for the host's game to open".

- **Friends get in when e4mc can't:** the host's world used to wait for an address from e4mc's relay, and on networks that block it (or when it doesn't answer) that address never came, so friends sent by Melty waited for ever. Now, if e4mc can't be reached, or hasn't given an address 20 seconds after the world opens, the game gives Melty the host PC's own address and port: Melty brings friends in over its own connection, and friends on the same home network connect straight in. e4mc is still asked again in the background, and its address takes over once it comes.
- **No more dead addresses:** leaving your own world (back to the title screen, or into a friend's room with `/rc`) now takes its address away from Melty, so friends aren't sent to a world that has closed. Opening the world again gives Melty its new address.
- **A join that doesn't work ends in your own world:** when Melty's Join can't get you into your friend's game after three tries, you go to your own world after a few seconds (it used to stay on the error screen), and the chat says what happened and how to try again with `/rc`.

## v1.0.1.1 (2026-10-16)

Fixes for the problems players' Melty reported on 1.0.1.

- **Starting through Melty:** Melty now sets up Minecraft itself (its own Prism Launcher, Java and the player's sign-in), so the Melty download carries only the mods and the `minebloxroyale` folder (94 MB instead of 197 MB). The Prism copy the package used to carry sometimes gave up checking its Java on slow PCs, or stopped at a sign-in window, and the game closed right after starting. The first start moves the world and game settings across from the earlier install (on another drive it copies the world without its old islands).
- **Playing with friends:** e4mc's two relay libraries come with the game (`minebloxroyale/e4mc`, e4mc's own builds from natives.e4mc.link, checked by their SHA-256), so e4mc never has to download them. Where that download was blocked, the world never got an address and friends sent by Melty waited for ever ("Waiting for the host's game to open").
- **The relay unreachable:** when e4mc can't reach its relay (no internet yet), the game asks it again after 20 s, then 40, 80, 160 and every 5 minutes, and melty.log says why friends can't join yet.
- **Low disk space:** a new island is only made with 1 GB free; otherwise the next match is on the same island (the hub and chat say so). An island being made stops under 300 MB free: a next island is dropped for the one just played, and a world's first island waits for room. A full disk crashed the game mid-match.
- **Demo World:** old islands are removed in Minecraft's demo world too (an account that doesn't own Minecraft plays there), where they used to pile up until the disk was full.
- **Plain lines instead of errors:** a minimized window (wherever Minecraft logs it), e4mc's relay failing, and a file the game couldn't save (a full disk, another program holding it: the island restore list is now tried three times and swapped in whole) each write one plain line instead of an error with a stack trace.
- Roblox and Fortnite are found on the PC by the game itself (Melty no longer passes their folders, which stopped Play for players without Fortnite).

## v1.0.1 (2026-10-15)

A graphics update: almost everything you see in a match was remade in Blender.

### New models
- **Guns:** all 5 remade. The whole body of a gun is now in its rarity color, not a thin stripe: Common grey, Uncommon green, Rare blue, Epic purple, Legendary gold. This shows in your hand, on the ground and in the hotbar.
- **Heals and shields:** all 6 remade.
- **Pickaxe:** a Fortnite-style pickaxe replaces the iron pickaxe look.
- **Cars:** all 7 kinds remade, each with 4 damage stages: dents, scratches, cracked and then smashed glass, a hanging bumper, a lost hubcap and an open door.
- **Battle Bus:** more detail, including the grille, framed windows, door, ladder, roof rack and a striped balloon.
- **Reboot van:** new model. Its screens and roof light glow green when it's ready and red while it recharges.
- **Gliders:** all 46 remade, and 1.45x bigger.
- **Hair:** every style sculpted from real locks of hair: fringes, ponytails, pigtails, buns, ringlets, a soft afro. Each one fits cleanly under every hat.
- **Hats:** smoother, with the details real ones have: cap seams and stitching, knitted beanies with ribbed cuffs and pompoms, buckles, bands and brim binding, crown cushions and pearls, rivets and straps on helmets.
- **Shoes:** proper soles with tread, toe bumpers, laces and tongues on sneakers; lug soles, heels and hooks on boots; straps and tassels on loafers.
- **Back bling:** all 37 remade smoother.
- **Fixes found checking every new picture:** the army helmet's camo is painted flat on the helmet; the mohawk's crest is a thin fin and its crown has no bare disc; cap stitching sits on the brim; the halo has no stray sparkles; bunny and cat ears have one headband, and the bunny's pink insides no longer flicker; boot and loafer heels sit under the sole; pigtails no longer have strands like eyebrows over the temples; the Battle Bus door no longer covers the front wheel; the bandages' loose end is a flat strip; wrecked car bonnets buckle up into a peak.
- **Shirts and pants:** 3D collars, cuffs, belts and buckles, pockets, overall straps, suit lapels and ties, badges, sashes with medals, knee pads and side piping, on top of their printed designs.
- **Loot chests:** both chests remade in Blender: the wooden one with gold bands, corner brackets and a lock, and the rare one in deep blue with silver trim. Real planks with grooves between them, a rounded lid, and a glowing floor inside. When you search a chest, its lid swings open with a little bounce. A chest that's already open when you arrive is simply open.
- Cars, gliders and cosmetics use lighter models far away, so lots of bots on screen stay smooth.

### Animations
- **Knees and elbows:** every avatar's arms and legs now bend in the middle. The bend is smooth on the outside and keeps the limb the same length, so feet stay on the ground. Shirts, pants, shoes and their stripes, cuffs and knee pads bend with them. A held gun or pickaxe follows the forearm. The deeper a joint bends, the longer the stretch it curves over, so the inside of the knee or elbow is squeezed but never folds over itself (that fold made the pants and sleeves flicker behind the knees and inside the elbows).
- **Arms that twist, bodies that flip:** an arm can now turn along its length, so an elbow can fold any way (across the face for the Dab), and the whole body can turn over (a headspin).
- **New moves, all animated in Blender:**
  - Walking heel to toe with soft knees, arms swinging.
  - Running: leaning in, knees up, heels kicking back, arms pumping with bent elbows.
  - Sneaking: low on bent knees, leaning in.
  - Jumping and falling: knees tuck on the way up, legs reach for the ground coming down, arms and legs spread when falling fast.
  - Aiming: the forearm holding the gun follows exactly where you look, whether you look up or down, while standing, walking or sprinting.
  - Pickaxe: a big over-the-shoulder chop on every hit. The body turns and leans into it when you stand still; on the move only the arm chops, so the hips don't sink into the legs. Holding the button down to mine flows from one chop into the next.
  - Healing: bandages and med kits are wrapped in front of you; shield potions, Slurp Juice and the Chug Jug are drunk at the mouth.
  - Reviving: down on one knee next to your teammate, both hands working.
  - Rebooting: typing on the Reboot Van's screen.
  - Searching a chest: bent over it, rummaging.
  - Swimming front crawl, treading water, climbing ladders hand over hand, gliding with the legs dangling.
  - Changing from one move to another blends smoothly, including going straight from healing to drinking.
  - The moves mixed together in the game (aiming, chopping, healing or drinking while walking, sprinting or sneaking) are checked on the real body too: nothing goes through anything.
- **Everyone sees it:** you can see other players and bots reviving and rebooting, and other players searching chests.
- **Emotes:** all 40 animated again in Blender, now with elbows and knees: waving from the elbow, robot arms at 90 degrees, a boxing guard, double biceps, hands on hips, knees tucked in jumps. They're smoother, with the head nodding, turning and tilting and the body leaning, twisting and bouncing. Nothing goes through anything: every frame is checked on the real Roblox body, so arms and legs never go into the body, the head or each other, and dips bend the knees instead of sinking the feet into the floor. Emotes that crossed the arms over the body (like Arm Swing) now swing them to the middle, in front or behind, because a Roblox R6 arm can't cross in front without going into the chest.
  - **Floss:** slower, and the arms swing right across the body, in front and then behind, with the hips swaying the other way. Like Roblox's own R6 Floss, the arms pass a little into the edge of the body as they cross (the one emote allowed to).
  - **Dab:** a real dab: one arm straight out and up, the other folded across the face with the head bowed into the elbow.
  - **Raise the Roof:** palms up by the shoulders with the elbows forward, pushing up into a V overhead, twice a beat (it looked like flexing before).
  - **Breakdance Spin:** a headspin: upside down on the head, legs up in a V, spinning.
- **Knocked down:** a new crawl along the ground: one arm reaches ahead while the other pulls back, the legs push, the head looks up.

### Gameplay
- **Your team can still bring you back:** in Duos, Trios and Squads the match no longer ends the moment you (the only real player) are eliminated. While your reboot card is out and a teammate still stands, you watch your team and the match goes on; it ends when your team is out or the card runs out.
- **Cars:** hitting a parked car with the pickaxe works again (it wouldn't start breaking).
- **Reboot vans:** always placed out in the open, never inside or under a tree.
- **Fairer bots at the start:**
  - A bot without a gun loots instead of chasing players.
  - No bot comes after you while you have no gun.
  - At most 2 bots chase you at once.
  - A bot you shoot will still fight back.

### Other
- **Shirts and pants no longer flicker:** their printed designs were drawn twice in the same place, once facing each way, and Minecraft 26 shades a face seen from behind darker, so the two fought (white and grey speckles on the shirt). Now each is drawn once.
- **No dark patches on hats:** a few rims and brims (the tricorne's, the pith helmet's, the buzz cut's edge, some gliders) had triangles facing the wrong way, which Minecraft 26 draws dark. They're turned the right way when the game loads them.
- **Starting the game:** the Prism Launcher package now carries Minecraft's and Fabric's version details and Java 25, so Prism doesn't have to download them before the game starts. On some PCs that download never got through and the game closed right after starting. The same fix went to Melty as 1.0.0.1.
- **Playing with friends:** the host's game writes its join address the moment the relay gives it out, without waiting for the chat message, and starts a fresh note every launch, so friends are never sent an old address. (Also in 1.0.0.2.)
- **Sign-in errors:** when Minecraft can't check the Microsoft sign-in (an offline account, or one whose sign-in has run out), each check writes one plain line in the log instead of a long error. Playing works as normal; joining friends needs a signed-in account. (Also in 1.0.0.2.)
- **Fewer false errors in the log:** Realms and e4mc messages (as in 1.0.0.3), a minimized window, Windows performance counters being off, and Windows blocking the bundled ffmpeg (as in 1.0.0.4) each write one plain line instead of a long error.
- **Old islands off your disk:** every match is played on a new island, and the old ones used to stay in the world folder for good; they're removed when the world opens now. (Also in 1.0.0.4.)
- Test builds show their version on the hub's main board, for example "v1.0.1 - TEST 4".

## v1.0.0
The first public release.
