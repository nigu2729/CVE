package com.crossversionenabler.compat.event;

// 旧Modが参照する古いクラスパスを模倣したクラス
public class GuiScreenEvent {
    public static class InitGuiEvent {
        public static class Post {
            // 1.20.1の実際のイベント（例: ScreenEvent.Init.Post）を保持
            private final net.minecraftforge.client.event.ScreenEvent.Init.Post event;

            public Post(net.minecraftforge.client.event.ScreenEvent.Init.Post event) {
                this.event = event;
            }

            // 旧Modがアクセスするメソッドを実装し、1.20.1のイベントへ転送
            public net.minecraft.client.gui.screens.Screen getGui() {
                return event.getScreen();
            }
        }
    }
}