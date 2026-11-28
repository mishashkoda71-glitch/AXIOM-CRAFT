# AXIOM CRAFT — Release Readiness and Security Checklist

This checklist is for the AXIOM CRAFT fork before any public APK distribution. It is not a statement that the app is ready to release.

## Blocking items found during repository review

- The project contains inherited launcher signing keystores and hard-coded signing passwords in Gradle configuration. Treat those credentials and keystores as compromised.
- Do not use inherited signing identities for AXIOM builds.
- Remove signing credentials from tracked files and use GitHub Actions secrets or local environment variables.
- Create a new AXIOM signing identity on a trusted device, back it up securely offline, and never commit the keystore or passwords.
- Removing files from the latest commit does not erase them from Git history. Rotate/revoke the old signing identity where possible and consider repository-history cleanup after preserving a safe backup.
- The app currently retains inherited Zalith branding/package metadata. Before distributing a modified build, complete a licensing and attribution review and ensure the product name, app label, package identity, website, and version metadata are consistent with the fork's obligations.
- The upstream project is GPL-3.0 and its repository describes additional fork/distribution conditions. Review the exact current license and upstream notices before publishing binaries or source.

## Signing and secret-management target

- No passwords, API keys, OAuth client secrets, or private signing material in source files.
- Local development uses the standard Android debug signing flow unless a developer explicitly supplies a local test keystore.
- Release signing is configured only from protected CI secrets and a keystore stored outside the repository.
- CurseForge or other provider API credentials must not be embedded in the APK. Use an authorized backend or omit features that cannot be supported securely.
- Validate that build logs do not print secrets.
- Restrict who can access release signing secrets and require review before publishing.

## Functional release gates

### Launcher
- Install and launch on Android 8+ (API 26) and current supported Android versions.
- Verify Microsoft account authentication using the official supported flow.
- Install, select, launch, and relaunch supported Minecraft versions.
- Verify Java/runtime downloads, storage permissions, crash reporting, and recovery after interrupted downloads.
- Test arm64-v8a first; test other ABIs only where supported by the native runtime.

### AXIOM VISUALS
- Build as a separate client-side mod with documented Minecraft and mod-loader compatibility.
- Verify Right Shift menu behavior and configurable keybinds.
- Keep cosmetic rendering changes separate from gameplay mechanics and server-side state.
- Test performance impact and provide a safe disable/reset path.

### AXIOM MUSIC
- Confirm provider/API rights and capabilities before implementing provider-specific features.
- Verify account authorization, search, playback, likes, playlists, and lyrics independently.
- Test lyrics overlay without obscuring core HUD or causing frame-time spikes.
- Provide an explicit no-provider/no-lyrics fallback instead of fake controls.

### AXIOM BOOST
- Measure frame-time and FPS before/after each setting under repeatable conditions.
- Apply reversible settings only; do not claim guaranteed FPS gains.
- Never terminate unrelated Android processes or modify protected system settings.

## Build and QA evidence

For every candidate release, record:
- commit SHA and branch;
- Gradle task and build variant;
- Android SDK/NDK/JDK versions;
- ABI and device tested;
- build result and artifact checksum;
- installation and launch test result;
- known limitations.

A successful CI compile is not a substitute for testing on a physical Android device.

## Release decision

Do not publish a paid or public release until signing, licensing, branding, authentication, provider rights, and physical-device testing have passed review.
