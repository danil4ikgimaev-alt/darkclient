package com.darkclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class DarkClient implements ClientModInitializer {

    public static final String NAME = "DarkClient";
    public static final String VERSION = "1.0.0";

    private static boolean initialized = false;

    @Override
    public void onInitializeClient() {
        if (initialized) return;
        initialized = true;

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            // DarkClient client tick
        });

        System.out.println(
            "[DarkClient] Loaded successfully!"
        );
    }

    public static MinecraftClient getClient() {
        return MinecraftClient.getInstance();
    }
}
