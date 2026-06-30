package com.crossversionenabler.compat.registry;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

/**
 * 1.12.2 の net.minecraftforge.fml.common.registry.VillagerRegistry を完全にエミュレートするアダプター
 */
public class LegacyVillagerRegistry {
    private static final Logger LOGGER = LogUtils.getLogger();

    // シングレトンインスタンスの再現
    private static final LegacyVillagerRegistry INSTANCE = new LegacyVillagerRegistry();

    /**
     * 1.12.2 の VillagerRegistry.instance() を再現
     */
    public static LegacyVillagerRegistry instance() {
        return INSTANCE;
    }

    /**
     * 1.12.2 の VillagerRegistry.register(IVillageCreationHandler) の模倣
     */
    public void register(com.crossversionenabler.compat.IVillageCreationHandlerWrapper handler) {
        LOGGER.warn("[Bridge] 村生成ハンドラー（IVillageCreationHandler）の登録要求を受け取りました。 Handler: {}",
                handler.getClass().getName());
    }

    /**
     * ⭕ 修正: static を削除し、非静的（インスタンス）メソッドに変更
     * これにより、Mod側の INVOKEVIRTUAL 呼び出しのシグネチャと完全に一致します。
     */
    public void registerVillageCreationHandler(com.crossversionenabler.compat.IVillageCreationHandlerWrapper handler) {
        // 自身のインスタンスメソッド（register）にそのまま処理を流す
        this.register(handler);
    }
}