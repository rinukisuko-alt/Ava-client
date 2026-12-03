package com.avaclient;

import net.minecraftforge.common.config.Configuration;
import java.io.File;

public class AvaConfig {
    public static boolean showFps = true;
    public static boolean showCps = true;
    public static boolean optimizeOnStart = true;
    public static int hudX = 4;
    public static int hudY = 4;

    private static Configuration cfg;

    public static void load(File file) {
        cfg = new Configuration(file);
        sync();
    }

    private static void sync() {
        showFps = cfg.getBoolean("showFps", "hud", true, "Show FPS counter");
        showCps = cfg.getBoolean("showCps", "hud", true, "Show CPS counter");
        hudX = cfg.getInt("hudX", "hud", 4, 0, 4000, "HUD X position");
        hudY = cfg.getInt("hudY", "hud", 4, 0, 4000, "HUD Y position");
        optimizeOnStart = cfg.getBoolean("optimizeOnStart", "performance", true,
                "Apply all performance settings at startup");
        if (cfg.hasChanged()) cfg.save();
    }

    public static void save() {
        cfg.get("hud", "showFps", true).set(showFps);
        cfg.get("hud", "showCps", true).set(showCps);
        cfg.get("performance", "optimizeOnStart", true).set(optimizeOnStart);
        cfg.save();
    }
}
