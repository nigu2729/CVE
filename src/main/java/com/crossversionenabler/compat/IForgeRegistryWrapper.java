package com.crossversionenabler.compat;

import com.crossversionenabler.compat.registry.VirtualRegistryQueue;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 1.12.2の IForgeRegistry のダミー。
 * register() が呼ばれたら、1.20.1の ForgeRegistries に登録を試みる。
 */
public class IForgeRegistryWrapper<V> {
    private static final Logger LOGGER = LoggerFactory.getLogger(IForgeRegistryWrapper.class);
    private final Class<V> type;

    public IForgeRegistryWrapper(Class<V> type) {
        this.type = type;
    }

    public void register(V value) {
        if (value == null) return;
        try {
            // 1.12.2のレジストリ名を取得 (あなたの既存コード)
            ResourceLocation name = (ResourceLocation) value.getClass().getMethod("getRegistryName").invoke(value);

            // ⭕ 直接登録せず、キューに貯める！
            if (value instanceof net.minecraft.world.item.Item item) {
                VirtualRegistryQueue.QUEUED_ITEMS.add(item);
                LOGGER.info("[Compat] Queued Item for later registration: {}", name);
            } else if (value instanceof net.minecraft.world.level.block.Block block) {
                VirtualRegistryQueue.QUEUED_BLOCKS.add(block);
                LOGGER.info("[Compat] Queued Block for later registration: {}", name);
            }
        } catch (Exception e) {
            LOGGER.error("[Compat] Failed to queue object", e);
        }
    }

    /**
     * 型に応じて1.20.1の ForgeRegistries から対象のレジストリを取得する。
     */
    @SuppressWarnings("unchecked")
    private IForgeRegistry<V> getTargetRegistry() {
        if (net.minecraft.world.item.Item.class.isAssignableFrom(type)) {
            return (IForgeRegistry<V>) ForgeRegistries.ITEMS;
        } else if (net.minecraft.world.level.block.Block.class.isAssignableFrom(type)) {
            return (IForgeRegistry<V>) ForgeRegistries.BLOCKS;
        }
        // 他の型（Entityなど）も必要に応じて追加
        return null;
    }
}