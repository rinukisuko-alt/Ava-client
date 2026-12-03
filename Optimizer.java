package com.avaclient;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;

/** Applies every vanilla-available performance setting in one go. */
public class Optimizer {

    public static void apply() {
        Minecraft mc = Minecraft.getMinecraft();
        GameSettings gs = mc.gameSettings;

        gs.renderDistanceChunks = 6;      // short render distance = biggest FPS win
        gs.fancyGraphics = false;         // fast leaves/graphics
        gs.ambientOcclusion = 0;          // smooth lighting off
        gs.clouds = false;                // no clouds
        gs.particleSetting = 2;           // minimal particles
        gs.entityShadows = false;         // no entity shadows
        gs.mipmapLevels = 0;              // no mipmaps
        gs.enableVsync = false;           // no vsync cap
        gs.limitFramerate = 260;          // unlimited FPS
        gs.advancedOpengl = true;         // occlusion culling
        gs.anaglyph = false;
        gs.snooperEnabled = false;        // no telemetry thread
        gs.fboEnable = true;

        gs.saveOptions();
        // Apply the changes that need a refresh
        mc.renderGlobal.loadRenderers();
    }
}
