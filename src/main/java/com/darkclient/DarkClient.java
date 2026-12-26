package com.darkclient;

import com.darkclient.gui.KeybindManager;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;

public class DarkClient implements ClientModInitializer {

    public static final String NAME = "DarkClient";
    public static final String VERSION = "1.0.0";

    @Override
    public void onInitializeClient() {
        KeybindManager.register();
        System.out.println("[DarkClient] Loaded successfully!");
    }

    public static MinecraftClient getClient() {
        return MinecraftClient.getInstance();
    }
}
