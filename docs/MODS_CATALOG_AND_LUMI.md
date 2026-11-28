# Mods catalog and LUMI MUSIC integration

## Modrinth

Use the official Modrinth API for search and project/version metadata. Filter results by Minecraft version, loader, and project type. Keep attribution and link users to the original project page. Validate version compatibility and required dependencies before installation.

## CurseForge

Use CurseForge's documented API only when the project has an authorized API key and permission to use it. The key must be stored server-side or supplied through a secure configuration mechanism; never commit it or embed it in the APK. Do not scrape CurseForge pages as a substitute for API access.

## Installation pipeline

1. Search catalog.
2. Fetch project and version metadata.
3. Confirm Minecraft version and loader compatibility.
4. Resolve dependencies and conflicts.
5. Show permissions/source/license and file details.
6. Download from the official file URL.
7. Verify available checksum.
8. Install into the selected instance with rollback support.
9. Record source and version for update/uninstall.

## LUMI MUSIC

The user experience is: enable LUMI MUSIC in AXIOM VISUALS, open its settings, search/select a track through Lumi, and keep playback running while Minecraft is active. Show a small animated now-playing title/artist overlay in-game.

Implementation is blocked until an official Lumi API, SDK, deep-link, or other authorized integration is identified. Do not scrape the service, bypass access controls, or bundle copyrighted music. Respect audio focus and provide pause/stop/volume controls.

## AXIOM AI

A future DeepSeek-powered assistant may recommend compatible mod combinations and explain crash logs. It must not contain a hard-coded API key. Use a protected backend or a user-managed key, disclose data sent to the provider, and let users opt out.
