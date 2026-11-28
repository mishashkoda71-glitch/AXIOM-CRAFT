package dev.axiom.visuals;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Initial in-game hub. Feature controls will be connected incrementally;
 * this first screen deliberately reports implementation status honestly.
 */
public final class AxiomVisualsScreen extends Screen {
    public AxiomVisualsScreen() {
        super(Component.literal("AXIOM VISUALS"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addRenderableWidget(Button.builder(
                Component.literal("Hand Studio · next module"),
                button -> this.minecraft.player.displayClientMessage(
                        Component.literal("Hand Studio is being connected to the Minecraft renderer."),
                        false
                )
        ).bounds(centerX - 105, centerY - 12, 210, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Close"),
                button -> this.onClose()
        ).bounds(centerX - 105, centerY + 16, 210, 20).build());
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
