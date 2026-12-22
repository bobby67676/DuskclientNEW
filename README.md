# DuskZ Client

A clean, purple themed **client side** mod for **Minecraft 1.21.11 (Fabric)**, built from scratch.
Everything in here is original DuskZ code — the jar is built by GitHub Actions, not by hand.

## What it does

| Feature | Keys / notes |
| --- | --- |
| **Click GUI** | Right Shift — dark purple panel, click any module to toggle it |
| **Zoom** | Hold `C` — smooth camera zoom, configurable in Controls |
| **Watermark** | `DuskZ 1.0.0` in the top left |
| **FPS** | Current frame rate |
| **Coordinates** | Your block XYZ |
| **Status** | Health and hunger bars |
| **Keystrokes** | WASD, LMB/RMB, space and shift |
| **Held item** | Main hand item plus a durability bar |

Module states are saved to `.minecraft/config/duskz.json`.

## Install

1. Install [Fabric Loader](https://fabricmc.net/use/installer/) for Minecraft **1.21.11**.
2. Drop [Fabric API](https://modrinth.com/mod/fabric-api) (0.141.7+1.21.11 or newer) into `.minecraft/mods`.
3. Download `duskz-client-1.0.0.jar` from the **Actions** tab (latest green run → `duskz-client-jar`) and put it in `.minecraft/mods`.
4. Start the game with the Fabric 1.21.11 profile.

## Build it on GitHub

Every push runs [`.github/workflows/build.yml`](.github/workflows/build.yml):

* **Build jar** — sets up JDK 21, runs `./gradlew build`, uploads `build/libs/*.jar` as the `duskz-client-jar` artifact.
* **Client game test** — launches a real Minecraft client on Xvfb, loads a single player world, enables every
  HUD module, opens the click GUI and stores screenshots as the `client-test-screenshots` artifact. This catches
  HUD, GUI and mixin crashes that a plain compile would miss.

To grab a build: open the repo → **Actions** → pick a run → **Artifacts** → `duskz-client-jar`.

## Local build

```bash
./gradlew build          # -> build/libs/duskz-client-1.0.0.jar
./gradlew runClient      # dev client
./gradlew runClientGameTest
```

## Project layout

```
src/main/java/com/duskz/
  DuskZClient.java          entrypoint: keybinds, HUD registration, ticks
  config/Config.java        config/duskz.json load + save
  gui/ClickGuiScreen.java   the click GUI
  hud/HudOverlay.java       lays out the enabled HUD modules
  module/                   Module, HudModule, ModuleManager, ZoomModule
  module/hud/               Watermark, FPS, Coordinates, Status, Keystrokes, Held Item
  mixin/CameraMixin.java    applies the zoom factor to the camera FOV
  util/Draw.java            shared purple theme helpers
src/gametest/java/          client game test used by CI
```

## Notes

* Client side only: it never changes gameplay, networking or world data, so it is safe on any server.
* No telemetry, no account handling, no auto updating.
* `DuskZ-Client-Source.zip` in the repo root is the old upload and is **not** part of this build —
  it can be deleted safely.

## License

MIT — see [LICENSE](LICENSE).
