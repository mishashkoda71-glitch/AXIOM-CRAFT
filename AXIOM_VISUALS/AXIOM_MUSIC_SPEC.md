# AXIOM MUSIC — In-Game Feature Specification

Status: Product specification; implementation has not started.

## Product boundary

AXIOM MUSIC is a feature inside the AXIOM VISUALS Minecraft client-side mod. It is not a separate launcher screen or a standalone streaming service. The player opens the AXIOM VISUALS menu with Right Shift, selects the Music tab, and opens a compact music window while remaining in the game.

The launcher (AXIOM CRAFT), in-game visual mod (AXIOM VISUALS), and performance module (AXIOM BOOST) remain separate components.

## Entry points and windows

- Right Shift opens/closes the AXIOM VISUALS main menu.
- Music is a tab in that menu.
- Enabling Music reveals a separate compact music window.
- The compact window can be hidden independently of playback.
- A persistent, configurable lyrics overlay may remain visible while the main menu and music window are closed.
- The window and lyrics overlay must support drag positioning, scale, opacity, and a visibility toggle.
- Keyboard and touch/controller interaction must be considered; Right Shift is the default desktop shortcut and must be configurable to avoid conflicts.

## Identity and persistence

- Display the current Minecraft profile name in the music UI as the visible player identity.
- A Minecraft nickname alone is not a secure cross-device account identifier. Persistent likes, playlists, and listening history require an authenticated service identity or a supported account-linking flow.
- Never request or store Microsoft/Minecraft passwords or session tokens.
- Account linking must use an official supported OAuth/device authorization flow where available.
- Provide sign-out and clear local cache controls.

## Music library features

1. Search tracks and artists.
2. Like/unlike tracks.
3. View liked tracks.
4. Create, rename, reorder, and delete playlists.
5. Add/remove tracks from playlists.
6. Browse the user's music library.
7. View recently played tracks and resume the last queue.
8. Play, pause, seek, skip, and control volume.
9. Persist library metadata and playback queue locally; synchronize to the account when authorized.

## My Wave

"My Wave" is a personalized radio feed.

- Use the user's liked tracks, saved artists, and listening history as recommendation signals.
- When the user has no likes or history, show a clearly labeled starter mix/popular discovery feed.
- Include controls to dislike/skip a recommendation and to reset personalization.
- Explain that recommendations improve as the user listens.
- Do not imply that a recommendation engine exists until a real source and ranking implementation are connected.

## Synchronized lyrics

- Lyrics appear automatically in-game while a supported track is playing, without requiring the Music window to remain open.
- Prefer time-synchronized, licensed lyric data with per-line timestamps.
- Highlight the current line and animate transitions gently.
- If synchronized lyrics are unavailable, show plain lyrics only when licensed and clearly indicate that timing is unavailable; otherwise show a no-lyrics state.
- Provide overlay position, scale, font, color, background, animation, and opacity settings.
- Lyrics overlay is independently toggleable and must not obscure essential game HUD elements by default.

## Playback and rights

- Playback must use an authorized provider, licensed catalog, or user-authorized local audio source.
- Do not scrape streaming sites, bypass DRM, extract protected streams, or redistribute copyrighted audio/lyrics.
- Provider support must be verified before promising search, playback, account login, likes, playlists, or synchronized lyrics. Some providers may expose only a subset through official APIs.
- Show provider attribution and follow each provider's branding, API, caching, and playback rules.
- Do not embed private API keys in the mod or APK. Use a secure backend for secrets where a backend is required.

## Suggested module boundaries

- `music-ui`: in-game screens, compact player, settings, lyrics overlay.
- `music-domain`: track, artist, playlist, queue, profile, and playback state models.
- `music-provider-api`: provider-neutral interfaces for search, playback capability, library, and lyrics.
- `music-storage`: local cache and persistence.
- `music-auth`: provider authorization integration; no password collection.
- `music-recommendations`: "My Wave" ranking and fallback discovery feed.

Keep the UI independent of any single provider. Provider adapters must declare capabilities so unsupported operations are hidden or disabled rather than simulated.

## Acceptance criteria

- Right Shift opens the AXIOM VISUALS menu without breaking Minecraft's existing controls.
- Music tab opens a separate compact window.
- Closing the window does not stop playback unless the user chooses that behavior.
- Minecraft profile name is displayed, while persistent account data is bound to a real authenticated identity.
- Likes and playlists survive game restarts for signed-in users.
- "My Wave" has a useful first-run empty state and becomes personalized from permitted signals.
- Lyrics overlay can remain visible independently and follows timestamped lyrics when available.
- Unsupported provider capabilities are clearly communicated.
- No copyrighted audio or lyrics are bundled without permission.
- No provider credentials, signing secrets, or user passwords are hard-coded in the client.

## Current implementation status

This document records the agreed product behavior only. It does not claim that playback, provider login, recommendations, or lyric synchronization are implemented.
