# AXIOM VISUALS Minecraft version support

## Priority

1. **Minecraft 1.21.11 is the primary release target.**
2. Minecraft 1.21.4 is the oldest planned compatibility target.
3. Intermediate 1.21.x releases are added as separate build targets after the two endpoints pass CI.

## Why separate builds are required

Minecraft 1.21.11 is the final obfuscated Minecraft release. Minecraft 26.1 and newer are unobfuscated and use a different Fabric Loom plugin variant and changed game APIs. A single JAR must not be advertised as compatible across 1.21.4, 1.21.11 and 26.x without compiling and testing the version-specific adapters.

The primary source tree has now been ported from the experimental 26.3-era API to the Minecraft 1.21.11 Yarn API. This is a source-level migration, **not yet a verified build**. CI must resolve dependencies and compile the remapped JAR before compatibility can be claimed. Minecraft 1.21.4 will use a separate adapter/build after 1.21.11 passes.

## Pinned toolchain references

### 1.21.11 (primary)
- Minecraft: 1.21.11
- Java: 21
- Fabric Loader: 0.18.1
- Fabric Loom: 1.14.0
- Fabric API: 0.141.6+1.21.11
- Yarn mappings: 1.21.11+build.6
- Loom plugin family: `net.fabricmc.fabric-loom-remap`
- Gradle: 9.2 or newer (CI currently uses 9.6.0)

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
