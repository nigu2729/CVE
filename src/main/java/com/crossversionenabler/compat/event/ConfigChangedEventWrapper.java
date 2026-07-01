// src/main/java/com/crossversionenabler/compat/event/ConfigChangedEventWrapper.java
package com.crossversionenabler.compat.event;

import net.minecraftforge.eventbus.api.Event;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

/**
 * 1.12.2の ConfigChangedEvent をエミュレート
 * 古いModのコンフィグ変更イベント購読に対応
 */
public class ConfigChangedEventWrapper extends Event {
    private static final Logger LOGGER = LogUtils.getLogger();

    private final String modID;
    private final boolean isWorldRunning;
    private final boolean requiresMcRestart;
    private final boolean requiresModelReload;

    public ConfigChangedEventWrapper(String modID, boolean isWorldRunning,
                                     boolean requiresMcRestart, boolean requiresModelReload) {
        this.modID = modID;
        this.isWorldRunning = isWorldRunning;
        this.requiresMcRestart = requiresMcRestart;
        this.requiresModelReload = requiresModelReload;

        LOGGER.debug("[ConfigChangedEvent] modID={}, world={}, mcRestart={}, modelReload={}",
                modID, isWorldRunning, requiresMcRestart, requiresModelReload);
    }

    // ==========================================
    // Getters
    // ==========================================
    public String getModID() {
        return this.modID;
    }

    public boolean isWorldRunning() {
        return this.isWorldRunning;
    }

    public boolean requiresMcRestart() {
        return this.requiresMcRestart;
    }

    public boolean requiresModelReload() {
        return this.requiresModelReload;
    }

    /**
     * OnConfigChangedEvent - 古い内部クラス互換
     */
    public static class OnConfigChangedEvent extends ConfigChangedEventWrapper {
        public OnConfigChangedEvent(String modID, boolean isWorldRunning,
                                    boolean requiresMcRestart, boolean requiresModelReload) {
            super(modID, isWorldRunning, requiresMcRestart, requiresModelReload);
        }
    }
}