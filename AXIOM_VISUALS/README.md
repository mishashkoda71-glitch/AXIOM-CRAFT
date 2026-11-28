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
- [x] Separate launcher-side profile model, validation, JSON codec and file store
- [ ] Hand Studio renderer and transform controls
- [ ] HUD editor and additional cosmetic effects
- [ ] Profile import/export and compatibility testing

The first Fabric milestone is a real client mod, not just a launcher-side settings model. The custom crosshair is the first feature connected to Minecraft's HUD renderer. Hand Studio and the other listed features are not implemented yet.

## Pinned development target

| Component | Version |
|---|---:|
| Minecraft | 26.3 |
| Java toolchain | 25 |
| Fabric Loader | 0.20.1 |
| Fabric API | 0.166.0+26.3 |
| Fabric Loom | 1.19-SNAPSHOT |
| Gradle | 9.6.0 or newer compatible 9.x |

Minecraft 26.3 uses the unobfuscated game and the newer Fabric Loom plugin ID `net.fabricmc.fabric-loom`. This is a deliberate new target for the standalone mod; it does not change the Android launcher's own Gradle dependencies.

## Build and run

From the repository root, with JDK 25 and Gradle 9.6+ installed:

```bash
gradle -p AXIOM_VISUALS build
gradle -p AXIOM_VISUALS runClient
```

The remapped mod JAR is produced in `AXIOM_VISUALS/build/libs/`. Install it in a Minecraft 26.3 Fabric instance together with the matching Fabric API.

## Controls

- Press **Right Shift** to open the AXIOM VISUALS menu.
- Use **Custom crosshair** to switch between the vanilla crosshair and AXIOM's local custom crosshair.
- Use **Crosshair size** to cycle the crosshair size.
- The menu does not pause single-player.

The key is registered as a normal Minecraft key mapping and can be rebound in Options → Controls. Some 26.3 input-method combinations have a known Right Shift recognition issue; if affected, rebind the action to another key.

## Architecture and next milestones

- `src/main/java/dev/axiom/visuals/`: Fabric client entrypoint, menu, config and HUD renderer.
- `src/main/resources/`: Fabric metadata and translations.
- Launcher-side profile models remain under `ZalithLauncher/.../axiom/visuals/`; they are not yet shared with the Fabric JAR.

Next: connect Hand Studio to the first-person item renderer, then add a movable HUD editor and profile import/export.

All features remain client-side presentation. No reach, hitbox, attack, server-state, or hidden-information manipulation is in scope.
