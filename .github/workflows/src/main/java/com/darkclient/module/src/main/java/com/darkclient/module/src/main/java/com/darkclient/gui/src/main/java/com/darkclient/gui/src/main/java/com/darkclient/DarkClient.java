package com.darkclient;

import com.darkclient.gui.KeybindManager;
import net.fabricmc.api.ClientModInitializer;

public class DarkClient implements ClientModInitializer {

    public static final String NAME = "DarkClient";
    public static final String VERSION = "1.0.0";

    @Override
    public void onInitializeClient() {
        KeybindManager.register();

        System.out.println("[DarkClient] Loaded successfully!");
    }
}
