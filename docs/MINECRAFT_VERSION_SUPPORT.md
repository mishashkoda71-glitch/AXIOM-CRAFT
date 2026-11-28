# Minecraft version support policy

AXIOM has two independent compatibility ranges. A Minecraft version being launchable does not mean that every AXIOM mod feature is available on it.

## AXIOM CRAFT launcher

- **Requested baseline:** Minecraft Java Edition 1.16.5.
- **Newer releases:** versions newer than 1.16.5 should remain selectable when they are published in the official Minecraft version manifest and supported by the bundled runtime.
- The launcher must not hide a game version merely because AXIOM VISUALS does not support it.
- Actual launch compatibility still depends on the selected Minecraft version, Java runtime, Android device, renderer, and mod loader.

The version list is sourced from Minecraft's version metadata rather than a hard-coded list, so newly published releases can appear without an app update when the launcher/runtime supports them.

## AXIOM VISUALS Fabric mod

- **Minimum planned Minecraft version:** 1.21.4.
- **Primary target:** 1.21.11.
- Minecraft 1.16.5 through 1.21.3: the launcher may run the game, but AXIOM VISUALS is not offered as a compatible mod.
- Minecraft 1.21.4 and newer: AXIOM VISUALS support is added through version-specific builds/adapters. A version is marked compatible only after its own build and runtime checks pass.
- A single JAR must not be advertised as compatible with every Minecraft version. Minecraft API and Fabric toolchain changes require separate adapters where necessary.

### Planned adapter matrix

| Minecraft | AXIOM CRAFT launcher | AXIOM VISUALS |
|---|---|---|
| 1.16.5 | Launch target baseline | Not supported |
| 1.17.x–1.20.x | Available through version metadata/runtime | Not supported |
| 1.21.1–1.21.3 | Available through version metadata/runtime | Not supported |
| 1.21.4 | Launch target | Minimum VISUALS adapter |
| 1.21.5–1.21.10 | Launch target | Separate compatibility builds required |
| 1.21.11 | Launch target | Primary development target |
| Newer releases | Added through metadata/runtime when supported | Added after adapter build and verification |

"Launch target" describes the launcher/runtime path; it is not a promise that every Android device can run every Minecraft release.

## AXIOM VISUALS release gate

Do not label a Minecraft version as supported until:
1. the version-specific Gradle target resolves dependencies;
2. Java compilation succeeds;
3. a remapped JAR is produced;
4. a clean Fabric instance launches with the mod;
5. the Right Shift menu opens;
6. custom crosshair behavior and config persistence are checked;
7. no classes from another Minecraft adapter are included accidentally.

Until those checks pass, support is planned/in development, not released.
