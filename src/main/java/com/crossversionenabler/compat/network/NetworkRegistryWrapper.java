package com.crossversionenabler.compat.network;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

/**
 * 1.12.2 の net.minecraftforge.fml.common.network.NetworkRegistry をエミュレートする互換クラス
 */
public class NetworkRegistryWrapper {
    private static final Logger LOGGER = LogUtils.getLogger();

    // シングレトンインスタンス
    public static final NetworkRegistryWrapper INSTANCE = new NetworkRegistryWrapper();

    /**
     * ⭕ 修正: 戻り値の型を LegacySimpleNetworkWrapper に変更
     * これにより、リマッパーが変換した Mod 側の要求シグネチャと完全に一致します。
     */
    public LegacySimpleNetworkWrapper newSimpleChannel(String name) {
        LOGGER.info("[Bridge] 古いModがネットワークチャンネルの作成を要求しました: {}", name);
        // 新しく作ったアダプタークラスのインスタンスを生成して返す
        return new LegacySimpleNetworkWrapper(name);
    }

    public void registerGuiHandler(Object mod, Object handler) {
        LOGGER.warn("[Bridge] registerGuiHandler が呼び出されました。Mod: {}, Handler: {}",
                mod.getClass().getName(), handler.getClass().getName());
    }
}