package com.crossversionenabler.compat;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 1.12.2の FMLInterModComms のダミークラス。
 * 古いModが他Mod（WailaやJEIなど）と連携しようとする際の呼び出しを吸収する。
 */
public class FMLInterModCommsWrapper {
    private static final Logger LOGGER = LoggerFactory.getLogger(FMLInterModCommsWrapper.class);

    // 1.12.2で非常によく使われるIMCメソッドのダミー
    public static boolean sendFunctionMessage(String modId, String key, String className) {
        LOGGER.info("[Compat] Ignored IMC function message to {} (key: {})", modId, key);
        return true;
    }

    public static boolean sendMessage(String modId, String key, String value) {
        LOGGER.info("[Compat] Ignored IMC message to {} (key: {})", modId, key);
        return true;
    }

    // ※もし実行後に「NoSuchMethodError (引数が ItemStack や NBT のものが見つからない)」
    // が出た場合は、ここにその型に対応した sendMessage のオーバーロードを追記します。
}