package com.crossversionenabler.compat;

import net.minecraftforge.eventbus.api.Event;

/**
 * 1.12.2の ConfigChangedEvent のダミー。
 * 1.20.1には存在しないため、NoClassDefFoundError を回避するために存在する。
 */
public class ConfigChangedEventWrapper extends Event {

    /**
     * 1.12.2の OnConfigChangedEvent を模倣したダミークラス。
     */
    public static class OnConfigChangedEvent extends ConfigChangedEventWrapper {
        private final String modId;
        private final String configID;

        public OnConfigChangedEvent(String modId, String configID) {
            this.modId = modId;
            this.configID = configID;
        }

        public String getModID() {
            return modId;
        }

        public String getConfigID() {
            return configID;
        }
    }
}