# AXIOM VISUALS

An original client-side Fabric mod for Minecraft: Java Edition. It is a separate product from the AXIOM CRAFT Android launcher.

## Current implementation status

- [x] Game-independent Kotlin profile model and validation contract
- [x] JSON codec and app-private file-backed profile storage
- [x] Unit tests for round-trip, validation and safe profile names
- [ ] Profile persistence and import/export
- [ ] Fabric client module and entrypoint
- [ ] In-game editor and keybind
- [ ] Minecraft rendering adapters and compatibility tests

The checked-in profile model is a source-level foundation only. It is not wired to Minecraft, Fabric, launcher UI, or disk persistence, and it does not yet change anything in-game.

## Initial feature scope

- Touch-friendly Hand Studio for first-person hand/item presentation.
- Local item inspection preview.
- HUD positioning and scaling.
- Custom crosshair and keyboard/CPS overlays.
- Cosmetic particles, trails, jump effects, and first-person animations.
- World presentation presets and low-cost visual modes.
- AXIOM MUSIC now-playing/controls only through an authorized provider integration.

All features are client-side presentation. No reach, hitbox, attack, server-state, or hidden-information manipulation is in scope.

## Proposed module boundaries

- `common/`: game-independent settings models, profile validation, transform math.
- `fabric/`: Fabric entrypoint, keybinds, client lifecycle and render integration.
- `ui/`: in-game editor and draggable handles.
- `compat/`: Minecraft-version-specific adapters.
- `test/`: model, serialization and transform tests.

## Compatibility gate

Before creating the Fabric build, pin a Minecraft version, Java target, Fabric Loader, Fabric API, mappings and Fabric Loom version together. Keep version-specific rendering hooks behind adapters. Do not claim compatibility until each target is built and tested.

## Interaction goals

The proposed `/axiom hand` command opens Hand Studio. The editor should capture pointer/touch input only while open, support drag-to-move and pinch/gesture scaling, and provide Save, Cancel and Reset. It must not hijack normal movement or chat input outside the editor.
