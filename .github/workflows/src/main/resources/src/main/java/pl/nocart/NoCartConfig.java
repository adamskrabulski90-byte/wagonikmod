package pl.nocart;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class NoCartConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("nocartinteract.json");

    public static boolean enabled = true;

    private static final class Data {
        boolean enabled = true;
    }

    private NoCartConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }
        try {
            Data d = GSON.fromJson(Files.readString(FILE), Data.class);
            if (d != null) enabled = d.enabled;
        } catch (Exception e) {
            enabled = true;
            save();
        }
    }

    public static void save() {
        Data d = new Data();
        d.enabled = enabled;
        try {
            Files.writeString(FILE, GSON.toJson(d));
        } catch (IOException ignored) {
        }
    }
}
