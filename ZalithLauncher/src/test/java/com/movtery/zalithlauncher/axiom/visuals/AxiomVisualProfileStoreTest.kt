package com.movtery.zalithlauncher.axiom.visuals

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Test
import java.nio.file.Files

class AxiomVisualProfileStoreTest {
    @Test
    fun `profile survives JSON round trip and file storage`() {
        val directory = Files.createTempDirectory("axiom-visuals").toFile()
        val profile = AxiomVisualProfile(
            name = "PvP preset",
            hand = HandPresentation(scale = 1.2f, rotationY = 12f, side = HandSide.LEFT),
            crosshair = CrosshairPresentation(enabled = true, style = CrosshairStyle.DOT, colorArgb = 0xFFAA55FFL),
            hud = HudPresentation(anchorX = 0.25f, anchorY = 0.75f, opacity = 0.8f)
        )
        val store = AxiomVisualProfileStore(directory)

        store.save(profile)

        assertEquals(profile, AxiomVisualProfileCodec.decode(AxiomVisualProfileCodec.encode(profile)))
        assertEquals(profile, store.load(profile.name))
        assertEquals(listOf(profile.name), store.listNames())
        directory.deleteRecursively()
    }

    @Test
    fun `invalid profile values are rejected`() {
        val invalid = AxiomVisualProfile(hand = HandPresentation(scale = 9f))
        assertNotNull(invalid.validate().firstOrNull())
        assertThrows(IllegalArgumentException::class.java) {
            AxiomVisualProfileCodec.encode(invalid)
        }
    }

    @Test
    fun `profile names cannot escape the profile directory`() {
        val directory = Files.createTempDirectory("axiom-visuals").toFile()
        val store = AxiomVisualProfileStore(directory)
        assertThrows(IllegalArgumentException::class.java) {
            store.load("../outside")
        }
        assertNull(store.load("missing"))
        directory.deleteRecursively()
    }
}
