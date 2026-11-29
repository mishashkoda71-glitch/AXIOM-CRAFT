# AXIOM VISUALS Minecraft version support

## Compatibility target

AXIOM VISUALS targets Minecraft **1.21.4 through 1.21.11 inclusive**.

- Minecraft 1.16.5–1.21.3: AXIOM VISUALS is unavailable.
- Minecraft 1.21.4–1.21.11: the launcher may offer the AXIOM VISUALS installation option, but must select a version-specific compatible build for the exact Minecraft version.
- Do not install a JAR built for a different Minecraft version unless its metadata explicitly declares compatibility.
- Minecraft versions newer than 1.21.11 require a new adapter and verification.

The compatibility range is the product target. It is not permission to reuse one universal JAR: each Minecraft/Fabric API generation must have a matching adapter/build.

## Version adapter matrix

| Minecraft version | AXIOM VISUALS target | Required build |
|---|---|---|
| 1.16.5–1.21.3 | Not supported | None |
| 1.21.4 | Supported target | Dedicated 1.21.4 adapter |
| 1.21.5 | Supported target | Dedicated 1.21.5 adapter |
| 1.21.6 | Supported target | Dedicated 1.21.6 adapter |
| 1.21.7 | Supported target | Dedicated 1.21.7 adapter |
| 1.21.8 | Supported target | Dedicated 1.21.8 adapter |
| 1.21.9 | Supported target | Dedicated 1.21.9 adapter |
| 1.21.10 | Supported target | Dedicated 1.21.10 adapter |
| 1.21.11 | Supported target | Dedicated 1.21.11 adapter |
| Newer versions | Not yet targeted | Add after porting |

## Existing pinned toolchains

### 1.21.11
- Java: 21
- Fabric Loader: 0.18.1
- Fabric Loom: 1.14.0
- Fabric API: 0.141.6+1.21.11
- Yarn mappings: 1.21.11+build.6
- Gradle: 9.2 or newer (CI currently uses 9.6.0)

The source migration exists, but compilation and in-game runtime verification must pass before release.

### 1.21.4
- Java: 21
- Fabric Loader: 0.16.9
- Fabric Loom: 1.9
- Fabric API: 0.111.0+1.21.4
- Yarn mappings: 1.21.4+build.8

A separate adapter project exists under `AXIOM_VISUALS_1_21_4/`. Its CI compile and in-game behavior must pass verification before release.

## Release gate

A version-specific build is installable only after it:
1. Resolves its pinned dependencies.
2. Compiles successfully.
3. Produces a remapped JAR.
4. Launches in a clean Fabric instance for that exact Minecraft version.
5. Opens the AXIOM VISUALS menu with Right Shift.
6. Verifies crosshair behavior and config persistence.

Until these checks pass for an individual version, show it as part of the supported target range but do not offer a broken or mismatched JAR. The launcher must fail closed: if the exact version's artifact is unavailable, disable the install option and explain that its build is not ready.
