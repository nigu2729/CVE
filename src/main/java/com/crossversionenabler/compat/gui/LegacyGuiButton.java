package com.crossversionenabler.compat.gui;

import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class LegacyGuiButton extends Button {
    public int id;
    public boolean enabled = true; // 旧Modが直接フィールドアクセスする場合の受け皿

    public LegacyGuiButton(int buttonId, int x, int y, int widthIn, int heightIn, String buttonText) {
        super(x, y, widthIn, heightIn, Component.literal(buttonText), (btn) -> {}, Button.DEFAULT_NARRATION);
        this.id = buttonId;
        this.active = enabled;
    }
}