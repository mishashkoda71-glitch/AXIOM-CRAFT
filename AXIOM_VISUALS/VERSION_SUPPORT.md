# AXIOM VISUALS Minecraft version support

## Priority

1. **Minecraft 1.21.11 is the primary release target.**
2. Minecraft 1.21.4 is the oldest planned compatibility target.
3. Intermediate 1.21.x releases are added as separate build targets after the two endpoints pass CI.

## Why separate builds are required

Minecraft 1.21.11 is the final obfuscated Minecraft release. Minecraft 26.1 and newer are unobfuscated and use a different Fabric Loom plugin variant and changed game APIs. A single JAR must not be advertised as compatible across 1.21.4, 1.21.11 and 26.x without compiling and testing the version-specific adapters.

The current experimental client source was initially written against the 26.3-era GUI/HUD API. It is **not yet a verified 1.21.11 build**. The first production compatibility milestone is to port the keybind, screen and crosshair adapters to 1.21.11 and compile them against the 1.21.11 toolchain. Then port the 1.21.4 adapter separately.

## Pinned toolchain references

### 1.21.11 (primary)
- Minecraft: 1.21.11
- Java: 21
- Fabric Loader: 0.18.1 or newer stable 0.18.x
- Fabric Loom: 1.14
- Fabric API: 0.141.6+1.21.11
- Loom plugin family: `net.fabricmc.fabric-loom-remap`

### 1.21.4 (compatibility target)
- Minecraft: 1.21.4
- Java: 21
- Fabric Loader: 0.16.9 or newer stable compatible loader
- Fabric Loom: 1.9
- Loom plugin family: legacy/remapping `fabric-loom`
- Fabric API must be pinned to a published 1.21.4 build when the target adapter is created.

## Release gate

A version is supported only after:
- its dedicated Gradle target resolves dependencies;
- Java compilation succeeds;
- a remapped mod JAR is produced;
- a clean Fabric instance launches with the mod;
- the Right Shift menu opens;
- custom crosshair enable/disable and config persistence are verified;
- no other target's classes are accidentally included in the JAR.

Until then, compatibility is planned, not claimed.
