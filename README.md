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

![DuskZ click GUI](docs/click-gui.png)

## Download

**[Download the latest release](https://github.com/bobby67676/DuskclientNEW/releases/latest)** – grab `duskz-client-1.0.0.jar`.

## Install

1. Install [Fabric Loader](https://fabricmc.net/use/installer/) for Minecraft **1.21.11**.
2. Drop [Fabric API](https://modrinth.com/mod/fabric-api) (0.141.7+1.21.11 or newer) into `.minecraft/mods`.
3. Put `duskz-client-1.0.0.jar` in `.minecraft/mods`.
4. Start the game with the Fabric 1.21.11 profile, then press **Right Shift** in game.

## Build it on GitHub

Every push runs [`.github/workflows/build.yml`](.github/workflows/build.yml):

* **Build jar** — sets up JDK 21, runs `./gradlew build`, uploads `build/libs/*.jar` as the `duskz-client-jar` artifact.
* **Client game test** — launches a real Minecraft client on Xvfb with software OpenGL, then asserts that zoom
  changes and restores the field of view, opens the click GUI, toggles a module and round trips the config.
  Screenshots land in the `client-test-screenshots` artifact. (Automated world generation is too slow on the CI
  runner, so the in game HUD itself is not screenshotted there.)
* **Release jar** — pushing a `v*` tag attaches the built jar to a GitHub release.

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
  module/                   Module, HudModule, ModuleManager, ZoomModule (vanilla FOV based)
  module/hud/               Watermark, FPS, Coordinates, Status, Keystrokes, Held Item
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
