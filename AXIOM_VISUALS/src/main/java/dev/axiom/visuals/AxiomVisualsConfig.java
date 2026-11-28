package dev.axiom.visuals;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** User preferences stored in the Minecraft instance config directory. */
public final class AxiomVisualsConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("axiom-visuals.json");

    public boolean customCrosshairEnabled = false;
    public boolean showFps = false;
    public boolean showCoordinates = false;
    public int crosshairSize = 8;
    public int crosshairThickness = 2;
    public int crosshairGap = 3;
    public int crosshairColor = 0xFFFFFFFF;

    private static AxiomVisualsConfig instance;

    public static AxiomVisualsConfig get() {
        if (instance == null) {
            instance = load();
        }
        return instance;
    }

    private static AxiomVisualsConfig load() {
        if (Files.isRegularFile(FILE)) {
            try {
                AxiomVisualsConfig loaded = GSON.fromJson(Files.readString(FILE), AxiomVisualsConfig.class);
                if (loaded != null) {
                    loaded.sanitize();
                    return loaded;
                }
            } catch (Exception exception) {
                AxiomVisualsClient.LOGGER.warn("Could not read AXIOM VISUALS config; using defaults.", exception);
            }
        }
        return new AxiomVisualsConfig();
    }

    public void save() {
        sanitize();
        try {
            Files.createDirectories(FILE.getParent());
            Path temporary = FILE.resolveSibling(FILE.getFileName() + ".tmp");
            Files.writeString(temporary, GSON.toJson(this));
            try {
                Files.move(temporary, FILE, java.nio.file.StandardCopyOption.REPLACE_EXISTING,
                        java.nio.file.StandardCopyOption.ATOMIC_MOVE);
            } catch (java.nio.file.AtomicMoveNotSupportedException exception) {
                Files.move(temporary, FILE, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException exception) {
            AxiomVisualsClient.LOGGER.error("Could not save AXIOM VISUALS config.", exception);
        }
    }

    private void sanitize() {
        crosshairSize = Math.max(2, Math.min(24, crosshairSize));
        crosshairThickness = Math.max(1, Math.min(6, crosshairThickness));
        crosshairGap = Math.max(0, Math.min(16, crosshairGap));
        crosshairColor |= 0xFF000000;
    }
}
