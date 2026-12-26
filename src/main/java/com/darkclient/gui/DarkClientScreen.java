package com.darkclient.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class DarkClientScreen extends Screen {

    private static final int BACKGROUND = 0xEE100D17;
    private static final int PANEL = 0xFF21192D;
    private static final int ACCENT = 0xFF9B59D0;
    private static final int TEXT = 0xFFFFFFFF;

    public DarkClientScreen() {
        super(Text.literal("DarkClient"));
    }

    @Override
    public void render(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta
    ) {
        this.renderBackground(context, mouseX, mouseY, delta);

        int centerX = width / 2;
        int centerY = height / 2;

        int left = centerX - 160;
        int top = centerY - 110;

        context.fill(
                left, top,
                left + 320, top + 220,
                BACKGROUND
        );

        context.fill(
                left, top,
                left + 320, top + 2,
                ACCENT
        );

        context.drawText(
                textRenderer,
                "DARK CLIENT",
                left + 15,
                top + 14,
                ACCENT,
                false
        );

        context.drawText(
                textRenderer,
                "Minecraft 1.21.11",
                left + 15,
                top + 32,
                TEXT,
                false
        );

        String[] categories = {
                "Combat",
                "Visuals",
                "Movement",
                "Player",
                "Misc"
        };

        int y = top + 65;

        for (String category : categories) {
            context.fill(
                    left + 12,
                    y - 4,
                    left + 308,
                    y + 18,
                    PANEL
            );

            context.drawText(
                    textRenderer,
                    category,
                    left + 22,
                    y + 2,
                    TEXT,
                    false
            );

            y += 28;
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
