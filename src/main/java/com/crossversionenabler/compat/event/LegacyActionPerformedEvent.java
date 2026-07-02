package com.crossversionenabler.compat.event;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraftforge.eventbus.api.Event;

/**
 * 1.12.2の GuiScreenEvent$ActionPerformedEvent をエミュレート
 * 1.12.2の構造:
 * GuiScreenEvent (gui フィールドを持つ)
 *   └─ ActionPerformedEvent (button フィールドを持つ)
 *        ├─ Pre
 *        └─ Post
 */
public class LegacyActionPerformedEvent extends Event {

    // 1.12.2の GuiScreenEvent が持っていたフィールド
    public Screen gui;

    public LegacyActionPerformedEvent(Screen gui) {
        this.gui = gui;
    }

    // 古いModが getter でアクセスしてくる場合に対応
    public Screen getGui() {
        return gui;
    }

    /**
     * 1.12.2の GuiScreenEvent$ActionPerformedEvent$Pre
     */
    public static class Pre extends LegacyActionPerformedEvent {
        // 1.12.2の ActionPerformedEvent が持っていたフィールド
        public Button button;

        public Pre(Screen gui, Button button) {
            super(gui);
            this.button = button;
        }

        public Button getButton() {
            return button;
        }
    }

    /**
     * 1.12.2の GuiScreenEvent$ActionPerformedEvent$Post
     */
    public static class Post extends LegacyActionPerformedEvent {
        public Button button;

        public Post(Screen gui, Button button) {
            super(gui);
            this.button = button;
        }

        public Button getButton() {
            return button;
        }
    }
}