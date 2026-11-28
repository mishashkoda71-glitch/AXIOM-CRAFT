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
                Text.translatable("text.axiom_visuals.crosshair_size", config.crosshairSize),
                button -> {
                    config.crosshairSize = config.crosshairSize >= 20 ? 4 : config.crosshairSize + 4;
                    config.save();
                    button.setMessage(Text.translatable("text.axiom_visuals.crosshair_size", config.crosshairSize));
                }
        ).dimensions(centerX - 110, centerY + 2, 220, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                fpsLabel(config),
                button -> {
                    config.showFps = !config.showFps;
                    config.save();
                    button.setMessage(fpsLabel(config));
                }
        ).dimensions(centerX - 110, centerY + 30, 220, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                coordinatesLabel(config),
                button -> {
                    config.showCoordinates = !config.showCoordinates;
                    config.save();
                    button.setMessage(coordinatesLabel(config));
                }
        ).dimensions(centerX - 110, centerY + 56, 220, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
                Text.translatable("gui.axiom_visuals.close"),
                button -> this.close()
        ).dimensions(centerX - 110, centerY + 82, 220, 20).build());
    }

    private static Text coordinatesLabel(AxiomVisualsConfig config) {
        return Text.translatable("text.axiom_visuals.show_coordinates", Text.translatable(config.showCoordinates ? "options.on" : "options.off"));
    }

    private static Text fpsLabel(AxiomVisualsConfig config) {
        return Text.translatable("text.axiom_visuals.show_fps", Text.translatable(config.showFps ? "options.on" : "options.off"));
    }

    private static Text crosshairLabel(AxiomVisualsConfig config) {
        return Text.translatable("text.axiom_visuals.custom_crosshair", Text.translatable(config.customCrosshairEnabled ? "options.on" : "options.off"));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
