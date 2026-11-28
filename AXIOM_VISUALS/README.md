# AXIOM VISUALS

An original client-side Fabric mod for Minecraft: Java Edition. It is a separate product from the AXIOM CRAFT Android launcher.

## Implemented in the Fabric client

- [x] Standalone Fabric/Loom project
- [x] Client entrypoint and mod metadata
- [x] Right Shift keybind (rebindable in Minecraft Controls)
- [x] In-game AXIOM VISUALS menu
- [x] Custom crosshair toggle that replaces the vanilla crosshair while enabled
- [x] Crosshair size control
- [x] Persistent client config in the Minecraft instance `config/axiom-visuals.json`
- [ ] Hand Studio renderer and transform controls
- [ ] HUD editor and additional cosmetic effects
- [ ] Profile import/export and compatibility testing

The first Fabric milestone is a real client mod, not just a launcher-side settings model. The custom crosshair is the first feature connected to Minecraft's HUD renderer. Hand Studio and the other listed features are not implemented yet.

## Primary development target

| Component | Version |
|---|---:|
| Minecraft | 1.21.11 |
| Java toolchain | 21 |
| Fabric Loader | 0.18.1 |
| Fabric API | 0.141.6+1.21.11 |
| Fabric Loom | 1.14.0 (remapping plugin) |
| Yarn mappings | 1.21.11+build.6 |
| Gradle | 9.6.0 |

Minecraft 1.21.11 uses the remapping Loom plugin ID `net.fabricmc.fabric-loom-remap`. The project currently uses Yarn names for Minecraft classes. This target is intentionally separate from Minecraft 26.x, which uses a different plugin family and APIs.

## Build and run

From the repository root, with JDK 21 and Gradle 9.2+ installed:

```bash
gradle -p AXIOM_VISUALS build
gradle -p AXIOM_VISUALS runClient
```

The remapped mod JAR is produced in `AXIOM_VISUALS/build/libs/`. Install it in a Minecraft 1.21.11 Fabric instance together with the matching Fabric API.

## Controls

- Press **Right Shift** to open the AXIOM VISUALS menu.
- Use **Custom crosshair** to switch between the vanilla crosshair and AXIOM's local custom crosshair.
- Use **Crosshair size** to cycle the crosshair size.
- The menu does not pause single-player.

The key is registered as a normal Minecraft key binding and can be rebound in Options → Controls.

## Architecture and next milestones

- `src/main/java/dev/axiom/visuals/`: Fabric client entrypoint, menu, config and HUD renderer.
- `src/main/resources/`: Fabric metadata and translations.
- Launcher-side profile models remain under `ZalithLauncher/.../axiom/visuals/`; they are not yet shared with the Fabric JAR.

Next: compile and verify the 1.21.11 adapter in CI, then create a separate 1.21.4 adapter/build. After that, connect Hand Studio to the first-person item renderer and add a movable HUD editor.

All features remain client-side presentation. No reach, hitbox, attack, server-state, or hidden-information manipulation is in scope.

**Verification status:** source has been ported to the 1.21.11 Yarn API, but a successful Gradle build and in-game launch have not yet been confirmed. Do not treat this as a release-ready JAR until CI and runtime checks pass.
