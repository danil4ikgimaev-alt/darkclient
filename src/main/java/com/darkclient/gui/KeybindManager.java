package com.darkclient.gui;

import com.darkclient.DarkClient;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class KeybindManager {

    private static KeyBinding openGui;

    public static void register() {

        openGui = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.darkclient.opengui",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_7,
                        KeyBinding.Category.MISC
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.wasPressed()) {
                client.setScreen(
                        new DarkClientScreen()
                );
            }
        });
    }
}
