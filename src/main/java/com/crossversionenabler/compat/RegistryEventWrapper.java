package com.crossversionenabler.compat;

import com.crossversionenabler.compat.wrapper.IForgeRegistryWrapper;
import net.minecraftforge.eventbus.api.Event;

/**
 * 1.12.2の RegistryEvent のダミー。
 */
public class RegistryEventWrapper extends Event {

    /**
     * 1.12.2の RegistryEvent.Register<T> を模倣したダミークラス。
     */
    public static class Register<T> extends RegistryEventWrapper {
        private final Class<T> type;

        public Register(Class<T> type) {
            this.type = type;
        }

        /**
         * 1.12.2の getRegistry() を模倣。
         */
        public IForgeRegistryWrapper<T> getRegistry() {
            // ⭐ Class<T> を取るコンストラクタを呼び出す
            return new IForgeRegistryWrapper<>(type);
        }
    }
}