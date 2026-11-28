package dev.axiom.visuals;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;

/** Replaces the vanilla crosshair only while the AXIOM custom crosshair is enabled. */
public final class AxiomCrosshairRenderer {
    private AxiomCrosshairRenderer() {}

    public static void register() {
        HudElementRegistry.replaceElement(
                VanillaHudElements.CROSSHAIR,
                vanilla -> (graphics, deltaTracker) -> {
                    AxiomVisualsConfig config = AxiomVisualsConfig.get();
                    if (!config.customCrosshairEnabled) {
                        vanilla.extractRenderState(graphics, deltaTracker);
                        return;
                    }
                    draw(graphics, config);
                }
        );
    }

    private static void draw(GuiGraphicsExtractor graphics, AxiomVisualsConfig config) {
        int centerX = graphics.guiWidth() / 2;
        int centerY = graphics.guiHeight() / 2;
        int half = config.crosshairSize / 2;
        int thickness = config.crosshairThickness;
        int gap = config.crosshairGap;
        int color = config.crosshairColor;

        graphics.fill(centerX - half, centerY - gap - thickness,
                centerX + half, centerY - gap, color);
        graphics.fill(centerX - half, centerY + gap,
                centerX + half, centerY + gap + thickness, color);
        graphics.fill(centerX - gap - thickness, centerY - half,
                centerX - gap, centerY + half, color);
        graphics.fill(centerX + gap, centerY - half,
                centerX + gap + thickness, centerY + half, color);
    }
}
