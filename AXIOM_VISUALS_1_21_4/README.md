# AXIOM VISUALS — Minecraft 1.21.4

This is a separate Fabric build of AXIOM VISUALS for Minecraft 1.21.4. Do not install the 1.21.11 JAR on 1.21.4 or vice versa.

## Toolchain

- Minecraft 1.21.4
- Java 21
- Fabric Loader 0.16.9
- Fabric API 0.119.4+1.21.4
- Fabric Loom 1.9.2
- Yarn 1.21.4+build.8

## Features in this adapter

- Right Shift opens the AXIOM VISUALS screen (rebindable in Controls).
- Custom crosshair can be enabled/disabled.
- Crosshair size can be adjusted.
- Settings persist in `config/axiom-visuals.json`.

The crosshair replaces the vanilla crosshair through Fabric's 1.21.4 `HudLayerRegistrationCallback` / `LayeredDrawerWrapper` API.

## Build

From repository root:

```bash
gradle -p AXIOM_VISUALS_1_21_4 clean build
gradle -p AXIOM_VISUALS_1_21_4 runClient
```

The JAR is generated in `AXIOM_VISUALS_1_21_4/build/libs/`.

**Verification:** source and dependencies are pinned, but no successful CI build or in-game test has been recorded yet.
