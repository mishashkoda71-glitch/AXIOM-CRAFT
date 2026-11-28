package dev.axiom.visuals;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** First interactive AXIOM VISUALS settings screen. */
public final class AxiomVisualsScreen extends Screen {
    public AxiomVisualsScreen() {
        super(Component.literal("AXIOM VISUALS"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;
        AxiomVisualsConfig config = AxiomVisualsConfig.get();

        this.addRenderableWidget(Button.builder(
                crosshairLabel(config),
                button -> {
                    config.customCrosshairEnabled = !config.customCrosshairEnabled;
                    config.save();
                    button.setMessage(crosshairLabel(config));
                }
        ).bounds(centerX - 110, centerY - 24, 220, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Crosshair size: " + config.crosshairSize),
                button -> {
                    config.crosshairSize = config.crosshairSize >= 20 ? 4 : config.crosshairSize + 4;
                    config.save();
                    button.setMessage(Component.literal("Crosshair size: " + config.crosshairSize));
                }
        ).bounds(centerX - 110, centerY + 2, 220, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Close"),
                button -> this.onClose()
        ).bounds(centerX - 110, centerY + 30, 220, 20).build());
    }

    private static Component crosshairLabel(AxiomVisualsConfig config) {
        return Component.literal("Custom crosshair: " + (config.customCrosshairEnabled ? "ON" : "OFF"));
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
