package com.avaclient;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.Display;

@Mod(modid = "avaclient", name = "Ava Client", version = "1.0", acceptableRemoteVersions = "*")
public class AvaClient {

    public static KeyBinding menuKey;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent e) {
        AvaConfig.load(e.getSuggestedConfigurationFile());
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent e) {
        if (!FMLCommonHandler.instance().getSide().isClient()) return;

        Display.setTitle("Ava Client - 1.7.10");

        menuKey = new KeyBinding("Ava Client Menu", Keyboard.KEY_RSHIFT, "Ava Client");
        ClientRegistry.registerKeyBinding(menuKey);

        ClientEvents events = new ClientEvents();
        MinecraftForge.EVENT_BUS.register(events);
        FMLCommonHandler.instance().bus().register(events);

        if (AvaConfig.optimizeOnStart) {
            Optimizer.apply();
        }
    }
}
