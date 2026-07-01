package com.crossversionenabler.compat.event;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraftforge.eventbus.api.Event;

public class LegacyActionPerformedEvent extends Event {
    public static class Pre extends LegacyActionPerformedEvent {
        // 古いModがアクセスする可能性があるフィールド
        public Screen gui;
        public Button button;

        public Pre() {
            // ダミーコンストラクタ
        }
    }

    public static class Post extends LegacyActionPerformedEvent {
        public Screen gui;
        public Button button;

        public Post() {
        }
    }
}