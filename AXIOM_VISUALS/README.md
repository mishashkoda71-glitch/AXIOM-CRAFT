# AXIOM VISUALS

A planned original client-side Fabric mod for Minecraft: Java Edition. This project is separate from the Android launcher and is intended to be installed/updated by AXIOM CRAFT.

## Initial scope

- Touch-first Hand Studio: drag the first-person hand/item preview; rotate, scale, mirror/swap side where the game API allows; save named profiles.
- Item Inspect: local 3D preview/rotation of the held item. It is a presentation mode, not an attack or reach modification.
- HUD editor: reposition and scale supported overlays.
- Cosmetic particles, trails, jump effects, and first-person animations.
- World presentation presets and low-cost visual modes.
- LUMI MUSIC: optional playback and now-playing overlay, only after an authorized Lumi integration is identified.

## Architecture proposal

- `common/`: game-independent settings models, profile serialization, feature registry.
- `fabric/`: Fabric entrypoint, keybind/chat command, client lifecycle hooks, render integration.
- `ui/`: in-game touch/mouse editor screens and draggable handles.
- `compat/`: version-specific adapters kept separate from feature logic.
- `test/`: settings serialization and transform math tests.

## Interaction

The in-game chat command (proposed: `/axiom hand`) opens Hand Studio. The editor captures pointer/touch input while open, supports drag-to-move and pinch/gesture scaling on touch devices, and provides Save, Cancel, and Reset actions. It must not hijack normal movement or chat input outside the editor.

## Compatibility gate

Before implementation, pin one Minecraft version, Java target, Fabric Loader, Fabric API, and mappings. Keep version-specific rendering hooks behind adapters. Do not claim broad version support until each target is built and tested.

## Status

Design and architecture only. No compiled JAR or implemented in-game rendering is included yet.
