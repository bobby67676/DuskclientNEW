# DuskZ Client v0.4.0

A PvP-focused custom Minecraft client for **Minecraft Java 1.21.11** (Fabric, Java 21), built in the black / purple (`#8B5CF6`) / cyan (`#06B6D4`) style from the reference designs.

DuskZ is a real client built from scratch: core framework (module / settings / keybind / HUD / config / notification systems), a full ClickGUI, a custom animated main menu with your actual skin, and **104 modules ported from the Mochi and Anubis client sources** (downloaded and inventoried for this project — see `docs/SOURCE-INVENTORY.md` and `docs/MODULE-SPECS.md`).

## Install

1. Install **Fabric Loader 0.19.2** for Minecraft 1.21.11.
2. Install **Fabric API 0.141.2+1.21.11**.
3. Use **Java 21**.
4. Drop the DuskZ JAR (`duskz-client-0.4.0.jar`) into your `mods` folder.
5. Launch Minecraft 1.21.11.

## Usage

- **Right Shift** opens/closes the ClickGUI.
- In the ClickGUI: click a module name to expand its settings, use the switch to toggle it, drag sliders, click mode arrows to cycle, click a color swatch to cycle colors (RGB sliders below), click a text value to edit it. **Right-click a module** (or click its Keybind row) to capture a new keybind — mouse buttons work too, right-click while capturing clears it.
- Settings save automatically; module states, binds and friends persist across restarts in `config/duskz/config.json`.
- Chat commands: `/duskz help`, `/duskz gui`, `/duskz toggle <module>`, `/duskz bind <module> <key|none|mouseN>`, `/duskz friend add|remove|list`, `/duskz config save|load|reset`, `/duskz modules`.

## Highlights

- **ClickGUI** — five category columns (Combat / Render / Player / Movement / Misc) with independent smooth scrolling, instant search, animated toggles and per-module keybinds.
- **Main menu** — cinematic automotive backgrounds with slow motion, left menu (Singleplayer / Multiplayer / Minecraft Realms / Customize / Options / Quit), live clock, and a paperdoll rendering **your actual Minecraft skin**.
- **HUD** — Watermark, Stats, Coordinates (with Nether conversion), Potions, Armor, Keystrokes, ArrayList, Keybinds list, TargetHUD, DynamicIsland, plus toggle notifications.
- **Combat** — Aim Assist (silent rotations, prediction, target lock), TriggerBot, AutoCrystal / AutoHitCrystal, AutoWeb, AutoAnchor, Anchor, SilentSafeAnchor, BreachSwap, AutoMace, AutoStun, TotemHit, SpearReach, HitSelect, AutoCombo, AntiMiss, PearlCatch/PearlSwitch, AutoDrain, HitCob, HitFx, KnockbackDisplace, LungeSwap, KeyAnchor, DiveBomb, InstaCart, XbowCart, SwingSpeed, RightClickShield.
- **Render** — ESP, OutlineESP, Outlines, Nametags, Tracers, TargetESP, AimVisualizer, Trajectories, JumpCircles, LightESP, Freecam, FullBright (smooth fade), Ambience, Zoom, AntiDebuff, NoHurtCam, NoRender.
- **Player** — AutoTotem (Offhand/Hotbar mode), TotemHand, AutoPot, PotRefill, AutoTool, AttributeMine, AutoBuff, Re-buff Notifier, FastEXP, ElytraSwap, BlockBruteforcer, AntiTrap, AutoEat, AutoRespawn, AutoMLG, AutoWindCharge, HoverTotem, KeyLava, KeyPearl, AutoCartRefill, NoBreakDelay.
- **Movement** — Sprint, KeepSprint, Velocity, NoJumpDelay, JumpReset, GuiMove, MoveFix, SnapTap, Speed, Scaffold, ElytraFly.
- **Misc** — Friends, Notifications, ChestStealer, InvManager, AutoMend, Panic, Timer, AutoPlay, AutoReconnect, Capes, Nick, MouseTweaks, ClickSimulation, KeyCharge, SelfDestruct.

Full ported-module list: [`docs/MODULES.md`](docs/MODULES.md).

## Building from source

```bash
./gradlew build
```

Requires Java 21. The mod JAR lands in `build/libs/`. Versions are pinned in `gradle.properties` (Minecraft 1.21.11, Yarn `1.21.11+build.5`, Loader 0.19.2, Fabric API `0.141.2+1.21.11`, Loom `1.20-SNAPSHOT`).

## Credits & license

DuskZ modules were ported/adapted from the **Mochi** client sources and the **Anubis** client sources supplied for this project (see `docs/SOURCE-INVENTORY.md`). Anubis is GPL-3.0; DuskZ is therefore distributed under **GPL-3.0-only**. Full license texts and porting notes live in `docs/porting/`.

## Known limitations / unfinished

This is a fast-moving port; a few features are best-effort and not yet exercised in-game. See [`docs/MODULES.md`](docs/MODULES.md#unfinished--experimental) for the experimental list (Capes texture hook, Mouse Tweaks wheel tweak, NoBreakDelay field, Timer, Freecam collision, and simplified versions of the cart/anchor macros).
