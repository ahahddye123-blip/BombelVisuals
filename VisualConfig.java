package dev.bombel.visuals;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class VisualConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("bombelvisuals.json");

    public int background = 0xE9101018;
    public int panel = 0xFF191923;
    public int accent = 0xFF9B5CFF;
    public int text = 0xFFF2F0F7;
    public int muted = 0xFFAAA5B5;
    public int border = 0xFF343040;
    public int scale = 100;

    public boolean particles = true;
    public boolean hitVisuals = true;
    public boolean killEffects = true;
    public boolean enchantVisuals = true;
    public boolean trailEffects = false;
    public boolean totemVisuals = true;

    public String killSkinMode = "Victim Skin";
    public String killAnimation = "Fade";

    public static VisualConfig INSTANCE = new VisualConfig();

    public static void load() {
        try {
            if (Files.exists(FILE)) INSTANCE = GSON.fromJson(Files.readString(FILE), VisualConfig.class);
            if (INSTANCE == null) INSTANCE = new VisualConfig();
        } catch (Exception ignored) {
            INSTANCE = new VisualConfig();
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(INSTANCE));
        } catch (IOException e) {
            System.err.println("[BombelVisuals] Could not save config: " + e.getMessage());
        }
    }
}
