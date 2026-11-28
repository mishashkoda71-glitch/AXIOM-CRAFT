package dev.axiom.visuals;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/** First interactive AXIOM VISUALS settings screen for Minecraft 1.21.4. */
public final class AxiomVisualsScreen extends Screen {
    public AxiomVisualsScreen() {
        super(Text.literal("AXIOM VISUALS"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;
        AxiomVisualsConfig config = AxiomVisualsConfig.get();

        this.addDrawableChild(ButtonWidget.builder(
                crosshairLabel(config),
                button -> {
                    config.customCrosshairEnabled = !config.customCrosshairEnabled;
                    config.save();
                    button.setMessage(crosshairLabel(config));
                }
        ).dimensions(centerX - 110, centerY - 24, 220, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Crosshair size: " + config.crosshairSize),
                button -> {
                    config.crosshairSize = config.crosshairSize >= 20 ? 4 : config.crosshairSize + 4;
                    config.save();
                    button.setMessage(Text.literal("Crosshair size: " + config.crosshairSize));
                }
        ).dimensions(centerX - 110, centerY + 2, 220, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Close"),
                button -> this.close()
        ).dimensions(centerX - 110, centerY + 30, 220, 20).build());
    }

    private static Text crosshairLabel(AxiomVisualsConfig config) {
        return Text.literal("Custom crosshair: " + (config.customCrosshairEnabled ? "ON" : "OFF"));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
