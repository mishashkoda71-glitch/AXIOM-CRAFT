package com.movtery.zalithlauncher.axiom.visuals

import kotlinx.serialization.Serializable

/**
 * Game-independent AXIOM VISUALS profile model.
 *
 * This is a configuration contract only. It is not yet connected to Fabric,
 * Minecraft rendering, persistence, or launcher UI.
 */
@Serializable
data class AxiomVisualProfile(
    val schemaVersion: Int = CURRENT_SCHEMA_VERSION,
    val name: String = "Default",
    val hand: HandPresentation = HandPresentation(),
    val crosshair: CrosshairPresentation = CrosshairPresentation(),
    val hud: HudPresentation = HudPresentation()
) {
    companion object {
        const val CURRENT_SCHEMA_VERSION = 1
    }

    fun validate(): List<String> = buildList {
        if (schemaVersion != CURRENT_SCHEMA_VERSION) add("Unsupported profile schema version: $schemaVersion")
        if (name.isBlank()) add("Profile name must not be blank")
        if (name.length > 40) add("Profile name must be 40 characters or fewer")
        if (!hand.scale.isFinite() || hand.scale !in 0.5f..1.5f) add("Hand scale must be between 0.5 and 1.5")
        if (!hand.rotationX.isFinite() || hand.rotationX !in -180f..180f) add("Hand X rotation must be between -180 and 180 degrees")
        if (!hand.rotationY.isFinite() || hand.rotationY !in -180f..180f) add("Hand Y rotation must be between -180 and 180 degrees")
        if (!hand.rotationZ.isFinite() || hand.rotationZ !in -180f..180f) add("Hand Z rotation must be between -180 and 180 degrees")
        if (!crosshair.size.isFinite() || crosshair.size !in 1f..32f) add("Crosshair size must be between 1 and 32")
        if (!crosshair.thickness.isFinite() || crosshair.thickness !in 0.5f..8f) add("Crosshair thickness must be between 0.5 and 8")
        if (!crosshair.gap.isFinite() || crosshair.gap !in 0f..24f) add("Crosshair gap must be between 0 and 24")
        if (!hud.scale.isFinite() || hud.scale !in 0.5f..2f) add("HUD scale must be between 0.5 and 2")
        if (!hud.opacity.isFinite() || hud.opacity !in 0f..1f) add("HUD opacity must be between 0 and 1")
        if (hud.anchorX !in 0f..1f || !hud.anchorX.isFinite()) add("HUD X anchor must be between 0 and 1")
        if (hud.anchorY !in 0f..1f || !hud.anchorY.isFinite()) add("HUD Y anchor must be between 0 and 1")
    }
}

@Serializable
data class HandPresentation(
    val enabled: Boolean = true,
    val scale: Float = 1f,
    val rotationX: Float = 0f,
    val rotationY: Float = 0f,
    val rotationZ: Float = 0f,
    val side: HandSide = HandSide.RIGHT
)

@Serializable
enum class HandSide { LEFT, RIGHT }

@Serializable
data class CrosshairPresentation(
    val enabled: Boolean = false,
    val style: CrosshairStyle = CrosshairStyle.PLUS,
    val size: Float = 8f,
    val thickness: Float = 1.5f,
    val gap: Float = 3f,
    val colorArgb: Long = 0xFFFFFFFFL,
    val outline: Boolean = true
)

@Serializable
enum class CrosshairStyle { PLUS, DOT, CIRCLE, T_SHAPE }

@Serializable
data class HudPresentation(
    val enabled: Boolean = true,
    /** Normalized screen coordinates, independent of device resolution. */
    val anchorX: Float = 0.5f,
    val anchorY: Float = 0.5f,
    val scale: Float = 1f,
    val opacity: Float = 1f
)
