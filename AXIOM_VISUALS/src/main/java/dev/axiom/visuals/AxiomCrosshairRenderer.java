package dev.axiom.visuals;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

/** Replaces the vanilla crosshair only while the AXIOM custom crosshair is enabled. */
public final class AxiomCrosshairRenderer {
    private AxiomCrosshairRenderer() {}

    public static void register() {
        HudElementRegistry.replaceElement(
                VanillaHudElements.CROSSHAIR,
                vanilla -> (context, tickCounter) -> {
                    AxiomVisualsConfig config = AxiomVisualsConfig.get();
                    if (config.customCrosshairEnabled) {
                        draw(context, config);
                    } else {
                        vanilla.render(context, tickCounter);
                    }
                    drawFps(context, config);
                    drawCoordinates(context, config);
                }
        );
    }

    private static void drawCoordinates(DrawContext context, AxiomVisualsConfig config) {
        if (!config.showCoordinates) return;
        var client = net.minecraft.client.MinecraftClient.getInstance();
        if (client.player == null) return;
        var pos = client.player.getBlockPos();
        int y = config.showFps ? 18 : 6;
        context.drawTextWithShadow(client.textRenderer,
                net.minecraft.text.Text.translatable("text.axiom_visuals.coordinates", pos.getX(), pos.getY(), pos.getZ()),
                6, y, 0xFFFFFFFF);
    }

    private static void drawFps(DrawContext context, AxiomVisualsConfig config) {
        if (!config.showFps) return;
        var client = net.minecraft.client.MinecraftClient.getInstance();
        context.drawTextWithShadow(client.textRenderer,
                net.minecraft.text.Text.translatable("text.axiom_visuals.fps", client.getCurrentFps()),
                6, 6, 0xFFFFFFFF);
    }

    private static void draw(DrawContext context, AxiomVisualsConfig config) {
        int centerX = context.getScaledWindowWidth() / 2;
        int centerY = context.getScaledWindowHeight() / 2;
        int half = config.crosshairSize / 2;
        int thickness = config.crosshairThickness;
        int gap = config.crosshairGap;
        int color = config.crosshairColor;

        context.fill(centerX - half, centerY - gap - thickness,
                centerX + half, centerY - gap, color);
        context.fill(centerX - half, centerY + gap,
                centerX + half, centerY + gap + thickness, color);
        context.fill(centerX - gap - thickness, centerY - half,
                centerX - gap, centerY + half, color);
        context.fill(centerX + gap, centerY - half,
                centerX + gap + thickness, centerY + half, color);
    }
}
