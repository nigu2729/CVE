package com.crossversionenabler.compat.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;

public class LegacyFontRenderer {
    private final Font font;

    public LegacyFontRenderer(Font font) {
        this.font = font;
    }

    // 古いModが呼ぶ drawString(text, x, y, color) の受け皿
    // ※1.20.1では本来 GuiGraphics が必要。一旦ダミーで返すか、Mixin等でGuiGraphicsをグローバルに保持するハックが必要になります。
    public int drawStringWithShadow(String text, float x, float y, int color) {
        // ダミー実装（本来は GuiGraphics.drawString を呼ぶ）
        return 0;
    }

    public int getStringWidth(String text) {
        return this.font.width(text);
    }
}