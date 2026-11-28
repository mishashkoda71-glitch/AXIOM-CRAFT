# AXIOM VISUALS Minecraft version support

## Compatibility rule

AXIOM VISUALS is a separate Fabric client mod. Its minimum planned Minecraft version is **1.21.4**.

Minecraft 1.16.5–1.21.3 can be launched by AXIOM CRAFT where the runtime supports them, but those versions do **not** receive AXIOM VISUALS. Do not show the mod as installable for those versions.

## Priority targets

1. **Minecraft 1.21.4 — minimum compatibility target.**
2. **Minecraft 1.21.11 — primary development/release target.**
3. Minecraft 1.21.5–1.21.10 — separate version-specific builds/adapters.
4. Newer Minecraft releases — add after adapting and testing their Fabric APIs.

A universal JAR is not assumed. Minecraft/Fabric APIs and Loom toolchains change between releases, so each supported range needs its own compatible build.

## Pinned toolchain references

### 1.21.11 (primary)
- Minecraft: 1.21.11
- Java: 21
- Fabric Loader: 0.18.1
- Fabric Loom: 1.14.0
- Fabric API: 0.141.6+1.21.11
- Yarn mappings: 1.21.11+build.6
- Loom plugin: `net.fabricmc.fabric-loom-remap`
- Gradle: 9.2 or newer (CI currently uses 9.6.0)

The 1.21.11 source migration is present, but compilation and in-game runtime verification still need to pass before release.

### 1.21.4 (minimum)
- Minecraft: 1.21.4
- Java: 21
- Fabric Loader: 0.16.9
- Fabric Loom: 1.9
- Fabric API: 0.111.0+1.21.4 (pinned baseline)
- Yarn mappings: 1.21.4+build.8
- Loom plugin: legacy/remapping `fabric-loom`

The 1.21.4 adapter is implemented as a separate build target under `AXIOM_VISUALS_1_21_4/` and does not reuse 1.21.11 compiled classes. It uses `HudLayerRegistrationCallback` and the 1.21.4 string-based keybinding category API. Its CI compile and in-game behavior still need to pass verification.

## Version matrix

| Minecraft version | Launcher | VISUALS |
|---|---|---|
| 1.16.5–1.21.3 | Launch where runtime supports it | Not supported |
| 1.21.4 | Launch | Minimum adapter planned |
| 1.21.5–1.21.10 | Launch | Individual adapters/builds required |
| 1.21.11 | Launch | Primary target; not release-verified yet |
| Newer versions | Metadata/runtime dependent | Add after port and verification |

## Release gate

A version is supported only after its dedicated build resolves dependencies, compiles, produces a remapped JAR, launches in a clean Fabric instance, opens the Right Shift menu, and verifies crosshair behavior/config persistence.

Until then, compatibility is planned/in development, not released.
