package com.movtery.zalithlauncher.axiom

/**
 * AXIOM product feature registry.
 *
 * This is a descriptive catalog for future launcher navigation/settings.
 * It intentionally does not claim that the listed features are implemented.
 */
data class AxiomFeature(
    val id: String,
    val title: String,
    val group: AxiomFeatureGroup,
    val description: String,
    val status: AxiomFeatureStatus = AxiomFeatureStatus.PLANNED
)

enum class AxiomFeatureGroup {
    HAND_STUDIO,
    HUD,
    EFFECTS,
    GRAPHICS,
    MUSIC,
    BOOST
}

enum class AxiomFeatureStatus {
    PLANNED,
    IN_DESIGN,
    IN_DEVELOPMENT,
    EXPERIMENTAL,
    AVAILABLE
}

object AxiomFeatureCatalog {
    val features: List<AxiomFeature> = listOf(
        AxiomFeature("hand-studio", "AXIOM HAND STUDIO", AxiomFeatureGroup.HAND_STUDIO, "Touch-first drag editor for first-person hand/item placement."),
        AxiomFeature("hand-scale", "Hand Scale", AxiomFeatureGroup.HAND_STUDIO, "Adjust the visual scale of the first-person hand/item."),
        AxiomFeature("hand-rotation", "Hand Rotation", AxiomFeatureGroup.HAND_STUDIO, "Adjust local first-person hand/item rotation."),
        AxiomFeature("hand-side", "Hand Side", AxiomFeatureGroup.HAND_STUDIO, "Choose the displayed hand side where supported."),
        AxiomFeature("item-inspect", "Item Inspect", AxiomFeatureGroup.HAND_STUDIO, "Rotate a local item preview for inspection."),
        AxiomFeature("custom-hud", "Custom HUD", AxiomFeatureGroup.HUD, "Move and scale supported HUD elements."),
        AxiomFeature("keystrokes", "Keystrokes", AxiomFeatureGroup.HUD, "Show keyboard input when a physical keyboard is connected."),
        AxiomFeature("cps-counter", "CPS Counter", AxiomFeatureGroup.HUD, "Optional local click-rate display."),
        AxiomFeature("crosshair", "Custom Crosshair", AxiomFeatureGroup.HUD, "Customize the appearance of the crosshair."),
        AxiomFeature("target-hud", "Target HUD", AxiomFeatureGroup.HUD, "Display permitted information about the current target."),
        AxiomFeature("hit-particles", "Hit Particles", AxiomFeatureGroup.EFFECTS, "Cosmetic particles on local hit events."),
        AxiomFeature("animations", "Animations", AxiomFeatureGroup.EFFECTS, "Customize first-person item presentation animations."),
        AxiomFeature("player-trails", "Player Trails", AxiomFeatureGroup.EFFECTS, "Cosmetic local trail effects."),
        AxiomFeature("jump-circle", "Jump Circle", AxiomFeatureGroup.EFFECTS, "Cosmetic landing/jump ring effect."),
        AxiomFeature("damage-effects", "Damage Effects", AxiomFeatureGroup.EFFECTS, "Customize local damage feedback visuals."),
        AxiomFeature("world-colors", "World Colors", AxiomFeatureGroup.GRAPHICS, "Adjust world color presentation."),
        AxiomFeature("custom-sky", "Custom Sky", AxiomFeatureGroup.GRAPHICS, "Choose supported sky presentation options."),
        AxiomFeature("lighting", "Lighting Effects", AxiomFeatureGroup.GRAPHICS, "Adjust supported lighting presentation effects."),
        AxiomFeature("water-effects", "Water Effects", AxiomFeatureGroup.GRAPHICS, "Adjust supported water presentation effects."),
        AxiomFeature("cinematic-mode", "Cinematic Mode", AxiomFeatureGroup.GRAPHICS, "Enable a cinematic presentation preset."),
        AxiomFeature("axiom-music", "AXIOM MUSIC", AxiomFeatureGroup.MUSIC, "In-game music controls through an authorized provider or user-authorized local audio."),
        AxiomFeature("music-overlay", "Music Overlay", AxiomFeatureGroup.MUSIC, "Show now-playing track and artist metadata."),
        AxiomFeature("visual-presets", "Visual Presets", AxiomFeatureGroup.GRAPHICS, "Apply curated visual configurations."),
        AxiomFeature("visual-profiles", "Visual Profiles", AxiomFeatureGroup.GRAPHICS, "Save, export, and import personal visual profiles."),
        AxiomFeature("visual-performance", "Visual Performance Mode", AxiomFeatureGroup.BOOST, "Reduce optional visual effects for lower-end devices."),
        AxiomFeature("fps-monitor", "FPS Monitor", AxiomFeatureGroup.BOOST, "Display measured FPS and frame time."),
        AxiomFeature("ram-manager", "RAM Guidance", AxiomFeatureGroup.BOOST, "Show memory usage and safe allocation recommendations."),
        AxiomFeature("render-distance", "Render Distance", AxiomFeatureGroup.BOOST, "Offer conservative render-distance presets."),
        AxiomFeature("entity-optimizer", "Entity Visibility", AxiomFeatureGroup.BOOST, "Adjust supported entity visibility/distance options."),
        AxiomFeature("particle-optimizer", "Particle Density", AxiomFeatureGroup.BOOST, "Offer particle density presets."),
        AxiomFeature("shader-optimizer", "Shader Quality", AxiomFeatureGroup.BOOST, "Recommend shader quality based on device capability."),
        AxiomFeature("texture-optimizer", "Texture Guidance", AxiomFeatureGroup.BOOST, "Recommend texture resolutions for device memory."),
        AxiomFeature("background-control", "Background Work", AxiomFeatureGroup.BOOST, "Reduce AXIOM-owned background work while gaming."),
        AxiomFeature("device-presets", "Device Profiles", AxiomFeatureGroup.BOOST, "Offer Eco, Balanced, and Quality profiles."),
        AxiomFeature("performance-diagnostics", "Performance Diagnostics", AxiomFeatureGroup.BOOST, "Summarize measurements and reversible recommendations.")
    )
}
