package com.avaclient;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.opengl.GL11;

public class GuiAvaLoading extends GuiScreen {

    private static final long DURATION = 3000L;
    private static final String[] STATUS = {
        "Starting Ava Client...",
        "Applying performance settings...",
        "Loading FPS module...",
        "Loading CPS module...",
        "Ready!"
    };

    private long start;
    private boolean optimized = false;

    @Override
    public void initGui() {
        start = System.currentTimeMillis();
    }

    @Override
    protected void keyTyped(char c, int key) { /* block ESC during load */ }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        float p = Math.min(1f, (System.currentTimeMillis() - start) / (float) DURATION);

        if (p > 0.3f && !optimized) {
            optimized = true;
            if (AvaConfig.optimizeOnStart) Optimizer.apply();
        }

        drawGradientRect(0, 0, width, height, 0xFF0A0E1A, 0xFF1B1040);

        // Title
        GL11.glPushMatrix();
        GL11.glTranslatef(width / 2f, height / 2f - 40, 0);
        GL11.glScalef(4f, 4f, 1f);
        String title = "AVA CLIENT";
        fontRendererObj.drawStringWithShadow(title, -fontRendererObj.getStringWidth(title) / 2, 0, 0xFFB46BFF);
        GL11.glPopMatrix();

        String sub = "1.7.10 PvP Edition";
        drawCenteredString(fontRendererObj, sub, width / 2, height / 2 - 4, 0xAAAAAA);

        // Progress bar
        int barW = 200, barH = 6;
        int bx = width / 2 - barW / 2, by = height / 2 + 24;
        Gui.drawRect(bx - 1, by - 1, bx + barW + 1, by + barH + 1, 0xFF333355);
        Gui.drawRect(bx, by, bx + barW, by + barH, 0xFF0A0E1A);
        Gui.drawRect(bx, by, bx + (int) (barW * p), by + barH, 0xFFB46BFF);

        int idx = Math.min(STATUS.length - 1, (int) (p * STATUS.length));
        drawCenteredString(fontRendererObj, STATUS[idx], width / 2, by + 14, 0xCCCCCC);

        if (p >= 1f) {
            mc.displayGuiScreen(new GuiMainMenu());
        }
    }
}
