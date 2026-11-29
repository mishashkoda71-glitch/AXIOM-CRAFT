# AXIOM VISUALS

An original client-side Fabric mod for Minecraft: Java Edition. It is a separate product from the AXIOM CRAFT Android launcher.

## Minecraft compatibility

- AXIOM VISUALS targets Minecraft **1.21.4 through 1.21.11 inclusive**.
- Minecraft 1.16.5–1.21.3 can be launched by AXIOM CRAFT where the runtime supports them, but AXIOM VISUALS is unavailable for those versions.
- Every Minecraft version from 1.21.4 to 1.21.11 requires its matching version-specific build/adapter. Do not install a JAR built for another Minecraft version unless its compatibility metadata explicitly allows it.
- Versions newer than 1.21.11 are not yet targeted.
- See [VERSION_SUPPORT.md](VERSION_SUPPORT.md) for the adapter matrix and verification status.

## Implemented in the current 1.21.11 source

- [x] Standalone Fabric/Loom project
- [x] Client entrypoint and mod metadata
- [x] Right Shift keybind (rebindable in Minecraft Controls)
- [x] In-game AXIOM VISUALS menu
- [x] Custom crosshair drawing and toggle
- [x] Crosshair size control
- [x] Persistent client config in the Minecraft instance `config/axiom-visuals.json`
- [ ] Hand Studio renderer and transform controls
- [ ] HUD editor and additional cosmetic effects
- [ ] Profile import/export
- [ ] Verified 1.21.4 adapter
- [ ] CI compile and clean-instance runtime verification for release

The current source is ported to the Minecraft 1.21.11 Yarn API, but successful compilation and in-game launch have not yet been confirmed. Do not treat it as a release-ready JAR.

## 1.21.11 development toolchain

| Component | Version |
|---|---:|
| Minecraft | 1.21.11 |
| Java toolchain | 21 |
| Fabric Loader | 0.18.1 |
| Fabric API | 0.141.6+1.21.11 |
| Fabric Loom | 1.14.0 (remapping plugin) |
| Yarn mappings | 1.21.11+build.6 |
| Gradle | 9.6.0 |

## Build and run

From the repository root, with JDK 21 and Gradle 9.2+ installed:

```bash
gradle -p AXIOM_VISUALS build
gradle -p AXIOM_VISUALS runClient
```

The remapped JAR is produced in `AXIOM_VISUALS/build/libs/`. This project currently targets Minecraft 1.21.11 only.

## Controls

- Press **Right Shift** to open the AXIOM VISUALS menu.
- Use **Custom crosshair** to switch between vanilla and AXIOM crosshair drawing.
- Use **Crosshair size** to cycle the crosshair size.
- The menu does not pause single-player.

The key is registered as a normal Minecraft key binding and can be rebound in Options → Controls.

## Next milestones

1. Complete and verify the 1.21.11 build.
2. Create the separate 1.21.4 adapter/build.
3. Add separate adapters for 1.21.5–1.21.10.
4. Connect Hand Studio to the first-person item renderer, then add a movable HUD editor.

All features remain client-side presentation. No reach, hitbox, attack, server-state, or hidden-information manipulation is in scope.
