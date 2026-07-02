package com.crossversionenabler.compat.event;

import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.IEventBus;
import com.crossversionenabler.compat.wrapper.IForgeRegistryEntryWrapper;
import com.crossversionenabler.compat.wrapper.IForgeRegistryWrapper;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

/**
 * 1.12.2の RegistryEvent をエミュレート
 * 古いModが新規1.20.1のレジストリシステムを使う際の橋渡し
 *
 * 使用例:
 *   @SubscribeEvent
 *   public static void registerBlocks(RegistryEventWrapper<Block> event) {
 *       IForgeRegistryWrapper<Block> registry = event.getRegistry();
 *       registry.register(myBlock);
 *   }
 */
public class RegistryEventWrapper<T extends IForgeRegistryEntryWrapper<T>> extends Event {
    private static final Logger LOGGER = LogUtils.getLogger();
    
    private final IForgeRegistryWrapper<T> registry;
    private final String registryName;
    private final Class<T> registryType;
    
    /**
     * RegistryEventWrapperの構築
     *
     * @param registry 1.20.1のレジストリオブジェクト
     * @param registryName レジストリ名 (例: "minecraft:blocks")
     * @param registryType レジストリの要素型
     */
    public RegistryEventWrapper(IForgeRegistryWrapper<T> registry, String registryName, Class<T> registryType) {
        this.registry = registry;
        this.registryName = registryName;
        this.registryType = registryType;
        
        LOGGER.debug("[RegistryEvent] {} レジストリイベント生成", registryName);
    }
    
    /**
     * 古いModが呼ぶ getRegistry()
     *
     * @return レジストリオブジェクト
     */
    public IForgeRegistryWrapper<T> getRegistry() {
        return registry;
    }
    
    /**
     * レジストリ名を取得
     *
     * @return レジストリ名
     */
    public String getRegistryName() {
        return registryName;
    }
    
    /**
     * レジストリの要素型を取得
     *
     * @return 要素型のClass
     */
    public Class<T> getRegistryType() {
        return registryType;
    }
    
    @Override
    public String toString() {
        return String.format("RegistryEvent{name=%s, type=%s, entries=%d}", 
                registryName, registryType.getSimpleName(), registry.size());
    }
    
    // ==========================================
    // 内部クラス: 古いModが予期する派生イベント
    // ==========================================
    
    /**
     * ブロックレジストリイベント
     */
    public static class Register<T extends IForgeRegistryEntryWrapper<T>> extends RegistryEventWrapper<T> {
        public Register(IForgeRegistryWrapper<T> registry, String registryName, Class<T> registryType) {
            super(registry, registryName, registryType);
            LOGGER.debug("[RegistryEvent.Register] {}", registryName);
        }
    }
    
    /**
     * アイテムレジストリイベント
     */
    public static class MissingMappings<T extends IForgeRegistryEntryWrapper<T>> extends RegistryEventWrapper<T> {
        private final String missingName;
        
        public MissingMappings(IForgeRegistryWrapper<T> registry, String registryName, 
                              Class<T> registryType, String missingName) {
            super(registry, registryName, registryType);
            this.missingName = missingName;
            LOGGER.warn("[RegistryEvent.MissingMappings] {} にマップが見つかりません: {}", 
                       registryName, missingName);
        }
        
        public String getMissingName() {
            return missingName;
        }
    }
}
