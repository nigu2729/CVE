package com.crossversionenabler.compat;

import net.minecraftforge.eventbus.api.Event;

/**
 * 1.12.2の RegistryEvent のダミー。
 * 内部クラス Register を持ち、getRegistry() でダミーのレジストリを返す。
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
         * ダミーの IForgeRegistryWrapper を返す。
         */
        public IForgeRegistryWrapper<T> getRegistry() {
            return new IForgeRegistryWrapper<>(type);
        }
    }
}