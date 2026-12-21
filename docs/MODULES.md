# DuskZ Client v0.4.0 — Ported Module List

104 modules, ported/adapted from the Mochi and Anubis sources (see `SOURCE-INVENTORY.md` / `MODULE-SPECS.md` for the originals in `docs/porting/`). Duplicates between the two clients were combined into one module (e.g. Totem Offhand was folded into Auto Totem's Offhand mode).

## Combat
Aim Assist, TriggerBot, AutoCrystal, AutoHitCrystal, AutoWeb, AutoAnchor, Anchor, SilentSafeAnchor, BreachSwap, AutoMace, AutoStun, TotemHit, SpearReach, HitSelect, AutoCombo, AntiMiss, RightClickShield, PearlCatch, PearlSwitch, AutoDrain, HitCob, HitFx, KnockbackDisplace, LungeSwap, KeyAnchor, DiveBomb, InstaCart, XbowCart, SwingSpeed

## Render
Watermark, Stats, Coordinates, Potions, Armor, Keystrokes, ArrayList, Keybinds, TargetHUD, DynamicIsland, ESP, OutlineESP, Outlines, Nametags, Tracers, TargetESP, AimVisualizer, Trajectories, JumpCircles, LightESP, AntiDebuff, NoHurtCam, NoRender, Freecam, FullBright, Ambience, Zoom

## Player
AutoTotem, TotemHand, AutoPot, PotRefill, AutoTool, AttributeMine, AutoBuff, Re-buff Notifier, FastEXP, ElytraSwap, BlockBruteforcer, AntiTrap, AutoEat, AutoRespawn, AutoMLG, AutoWindCharge, HoverTotem, KeyLava, KeyPearl, AutoCartRefill, NoBreakDelay

## Movement
Sprint, KeepSprint, Velocity, NoJumpDelay, JumpReset, GuiMove, MoveFix, SnapTap, Speed, Scaffold, ElytraFly

## Misc
Click GUI, Notifications, Friends, ChestStealer, InvManager, AutoMend, Panic, Timer, AutoPlay, AutoReconnect, Capes, Nick, MouseTweaks, ClickSimulation, KeyCharge, SelfDestruct

## Unfinished / experimental

These are implemented but simplified or not yet verified against a running client; they may need adjustment after in-game testing:

- **Capes** — the custom cape texture hook targets `PlayerEntityRenderer.getCapeTexture`, which may have moved in 1.21.11; the mixin is fail-soft (`require=0`).
- **Mouse Tweaks** — right-click pick-up-whole-stack and LMB merge tweaks are implemented; the original wheel tweak is not yet ported (scroll handling changed in 1.21.9+).
- **No Break Delay** — uses an accessor for the (unnamed in Yarn) block-breaking-cooldown field; verify the field if breaking feels unchanged.
- **Timer** — adjusts the client tick-time relative to the captured value; many servers detect this.
- **Velocity** — knockback scaling is done by detecting hurt-time velocity spikes rather than intercepting the velocity packet.
- **Freecam** — the camera does not collide with blocks; your character stays frozen at the activation point.
- **InstaCart / XbowCart / Anchor / SilentSafeAnchor / PearlCatch / BlockBruteforcer / DiveBomb** — simplified macro versions of the originals; treat as starting points and tune in-game.
- **CrystalOptimizer** (Mochi) — not ported; its behaviour overlapped AutoCrystal's delay settings.
- **HudEditor / ThemeManager / Grouped modules** — framework features, not standalone modules; the ClickGUI covers layout/theme needs for now (dark/light mode + UI scale).
