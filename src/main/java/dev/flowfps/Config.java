package dev.flowfps;

import com.google.gson.Gson;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("flowfps.json");

    public boolean enabled = true;
    public int particlesPerTick = 150;
    public int entityDistance = 48;
    public int blockEntityDistance = 48;
    public boolean hideWeather = false;
    public int backgroundFps = 15;

    public static final Config INSTANCE = load();

    private static Config load() {
        try {
            if (Files.exists(FILE)) {
                Config c = new Gson().fromJson(Files.readString(FILE), Config.class);
                if (c != null) return c;
            }
        } catch (IOException | RuntimeException e) {
            System.err.println("[FlowFPS] config error: " + e);
        }
        return new Config();
    }

    public void save() {
        try {
            Files.writeString(FILE, new Gson().toJson(this));
        } catch (IOException e) {
            System.err.println("[FlowFPS] config error: " + e);
        }
    }
}
