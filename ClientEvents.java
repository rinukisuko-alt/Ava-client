package com.avaclient;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.InputEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;

public class ClientEvents {

    private boolean loadingShown = false;
    private int frames = 0;
    private int fps = 0;
    private long lastFpsTime = System.currentTimeMillis();

    /** Show the Ava Client loading screen once, before the main menu. */
    @SubscribeEvent
    public void onGuiOpen(GuiOpenEvent e) {
        if (!loadingShown && e.gui instanceof GuiMainMenu) {
            loadingShown = true;
            e.gui = new GuiAvaLoading();
        }
    }

    @SubscribeEvent
    public void onMouse(MouseEvent e) {
        if (e.buttonstate) CpsTracker.click(e.button);
    }

    @SubscribeEvent
    public void onKey(InputEvent.KeyInputEvent e) {
        Minecraft mc = Minecraft.getMinecraft();
        if (AvaClient.menuKey.isPressed() && mc.currentScreen == null) {
            mc.displayGuiScreen(new GuiAvaMenu());
        }
    }

    @SubscribeEvent
    public void onRender(RenderGameOverlayEvent.Post e) {
        if (e.type != RenderGameOverlayEvent.ElementType.ALL) return;

        frames++;
        long now = System.currentTimeMillis();
        if (now - lastFpsTime >= 1000L) {
            fps = frames;
            frames = 0;
            lastFpsTime = now;
        }

        Minecraft mc = Minecraft.getMinecraft();
        if (mc.gameSettings.showDebugInfo) return;

        FontRenderer fr = mc.fontRenderer;
        int x = AvaConfig.hudX;
        int y = AvaConfig.hudY;

        if (AvaConfig.showFps) {
            fr.drawStringWithShadow("FPS: " + fps, x, y, 0xFFFFFF);
            y += 10;
        }
        if (AvaConfig.showCps) {
            fr.drawStringWithShadow("CPS: " + CpsTracker.left() + " | " + CpsTracker.right(), x, y, 0xFFFFFF);
        }
    }
}
