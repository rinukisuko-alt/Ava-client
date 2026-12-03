package com.avaclient;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class GuiAvaMenu extends GuiScreen {

    private GuiButton fpsBtn, cpsBtn, optBtn;

    @Override
    public void initGui() {
        buttonList.clear();
        int cx = width / 2 - 100;
        int y = height / 2 - 50;

        buttonList.add(fpsBtn = new GuiButton(1, cx, y, 200, 20, ""));
        buttonList.add(cpsBtn = new GuiButton(2, cx, y + 26, 200, 20, ""));
        buttonList.add(optBtn = new GuiButton(3, cx, y + 52, 200, 20, ""));
        buttonList.add(new GuiButton(4, cx, y + 78, 200, 20, "Apply FPS Optimizations Now"));
        buttonList.add(new GuiButton(0, cx, y + 110, 200, 20, "Done"));
        refresh();
    }

    private void refresh() {
        fpsBtn.displayString = "FPS Counter: " + (AvaConfig.showFps ? "ON" : "OFF");
        cpsBtn.displayString = "CPS Counter: " + (AvaConfig.showCps ? "ON" : "OFF");
        optBtn.displayString = "Optimize on Startup: " + (AvaConfig.optimizeOnStart ? "ON" : "OFF");
    }

    @Override
    protected void actionPerformed(GuiButton b) {
        switch (b.id) {
            case 1: AvaConfig.showFps = !AvaConfig.showFps; break;
            case 2: AvaConfig.showCps = !AvaConfig.showCps; break;
            case 3: AvaConfig.optimizeOnStart = !AvaConfig.optimizeOnStart; break;
            case 4: Optimizer.apply(); break;
            case 0:
                AvaConfig.save();
                mc.displayGuiScreen(null);
                return;
        }
        refresh();
    }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        drawGradientRect(0, 0, width, height, 0xC00A0E1A, 0xC01B1040);
        drawCenteredString(fontRendererObj, "AVA CLIENT", width / 2, height / 2 - 80, 0xB46BFF);
        drawCenteredString(fontRendererObj, "Mods", width / 2, height / 2 - 68, 0xAAAAAA);
        super.drawScreen(mx, my, pt);
    }

    @Override
    public void onGuiClosed() {
        AvaConfig.save();
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
