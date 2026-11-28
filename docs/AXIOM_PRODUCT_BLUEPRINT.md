# AXIOM CRAFT — product blueprint

> AXIOM CRAFT is an unofficial modified launcher based on the Zalith Launcher 2 codebase. It must remain clearly identified as an unofficial modified version and must preserve upstream copyright and license notices.

## Product structure

- **AXIOM CRAFT** — Android launcher for Minecraft: Java Edition.
- **AXIOM VISUALS** — a separate client-side Fabric mod for cosmetic presentation and quality-of-life visuals. Minimum planned Minecraft version: 1.21.4; older launcher versions remain launchable without VISUALS.
- **AXIOM BOOST** — conservative performance profiles and telemetry; it must not promise impossible FPS gains or kill Android system processes.
- **LUMI MUSIC** — an optional music feature inside AXIOM VISUALS, subject to a supported Lumi integration/API and its terms.
- **Mods** — in-launcher discovery and installation from supported catalog APIs, beginning with Modrinth and then CurseForge when API access and terms permit.
- **AXIOM AI** — optional modpack/build assistant. Never ship a provider API key in the APK; requests must go through a protected backend or user-supplied key stored securely.

## UX direction

Use a dark charcoal interface with restrained violet accents, readable contrast, touch-friendly controls, and responsive layouts. Do not copy third-party branding, artwork, source code, or proprietary assets. The AXIOM visual identity must be original.

## AXIOM VISUALS feature plan

### Hand Studio
1. Touch/mouse drag positioning of the first-person hand/item.
2. Hand scale.
3. Hand rotation on three axes.
4. Left/right hand display preference where supported.
5. Item inspect preview with 360-degree rotation where the item renderer permits it.

### HUD and interface
6. Movable custom HUD layout.
7. Keystrokes overlay (keyboard devices only).
8. CPS counter (optional, user-controlled).
9. Custom crosshair.
10. Target information HUD, limited to information already exposed by the game and not an unfair hidden-information feature.

### Effects and animation
11. Cosmetic hit particles.
12. First-person item/hand animation options.
13. Cosmetic player trails.
14. Jump landing/ring effect.
15. Local damage feedback effects.

### Graphics
16. World color filters.
17. Custom sky options.
18. Lighting presentation options.
19. Water presentation options.
20. Cinematic screenshot mode.

### Music and profiles
21. Lumi playback integration (only via an official/authorized interface).
22. Now-playing overlay (track and artist metadata only).
23. Visual presets.
24. Export/import visual profiles.
25. Low-overhead performance preset.

## AXIOM BOOST feature plan

1. FPS/frame-time monitor.
2. Memory usage monitor and safe RAM guidance.
3. Render-distance presets.
4. Entity-distance/visibility options only where supported by the game.
5. Particle density presets.
6. Shader quality presets.
7. Texture resolution guidance.
8. Background-work minimization within the app only.
9. Device-class profiles (Eco / Balanced / Quality).
10. Performance diagnostics and recommendations.

## Mods catalog

- Search and filter by Minecraft version, loader, category, and project type.
- Start with Modrinth's public API.
- Add CurseForge only through its documented API and required API key/approval; never scrape pages or embed a secret key in the client.
- Show source, author, license, version compatibility, dependencies, file size, and external project page.
- Verify downloaded file hashes when supplied; install into the selected game instance; provide uninstall and rollback.
- Respect each platform's redistribution, attribution, rate-limit, and API terms.

## Technical boundaries

- Keep the existing launcher/game runtime intact while introducing AXIOM modules behind clear interfaces.
- The launcher targets Minecraft Java Edition 1.16.5 and newer releases when available through version metadata and supported by the runtime. AXIOM VISUALS has a separate minimum target of Minecraft 1.21.4; versions 1.16.5–1.21.3 launch without the VISUALS mod. Develop each VISUALS adapter against explicit Minecraft + Fabric Loader + Fabric API versions. Do not guess compatibility across all Minecraft versions.
- Touch-first interaction is required for Android; mouse support is additive.
- The hand editor is a local visual transform only. It must not alter server-side reach, hitboxes, attack timing, player position, or other gameplay mechanics.
- Target HUD and overlays must not reveal hidden entities or otherwise provide prohibited competitive advantages.
- Music must respect audio focus, user controls, licensing, and Lumi's supported integration.
- Test on real Android devices and multiple GPU/renderer combinations before claiming compatibility.

## Delivery milestones

1. Repository safety and branding audit.
2. AXIOM design system and launcher navigation prototype.
3. Modrinth discovery client and safe install pipeline.
4. AXIOM VISUALS Fabric project for one pinned Minecraft version.
5. Hand Studio and HUD editor.
6. AXIOM BOOST monitoring and conservative profiles.
7. Lumi integration after API/access verification.
8. CurseForge integration after API credentials/terms are confirmed.
9. Android device QA, accessibility, crash handling, and release pipeline.

## Current status

This document is a product/engineering plan. It does not claim that these features are implemented, compiled, or tested yet.
