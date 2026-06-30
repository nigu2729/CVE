package com.crossversionenabler.compat.network;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;
import org.slf4j.Logger;

/**
 * LegacyItemたちと同じアダプター設計。
 * 1.12.2のModからは「いつものSimpleNetworkWrapper」に見え、
 * 内部では1.20.1のSimpleChannelを動かす。
 */
public class LegacySimpleNetworkWrapper {
    private static final Logger LOGGER = LogUtils.getLogger();
    private final SimpleChannel realChannel;
    private static final String PROTOCOL_VERSION = "1";

    // 1.12.2のModがコンストラクタを直接呼ぶケース（new SimpleNetworkWrapper("channel")）に対応
    public LegacySimpleNetworkWrapper(String channelName) {
        ResourceLocation channelId = new ResourceLocation("crossversionenabler", channelName.toLowerCase().replaceAll("[^a-z0-9_.-]", ""));
        this.realChannel = NetworkRegistry.newSimpleChannel(
                channelId,
                () -> PROTOCOL_VERSION,
                PROTOCOL_VERSION::equals,
                PROTOCOL_VERSION::equals
        );
        LOGGER.info("[Bridge] LegacyNetworkAdapter: 内部 SimpleChannel を初期化しました: {}", channelId);
    }

    /**
     * 1.12.2の registerMessage メソッドチェーンを壊さないための実装
     */
    public void registerMessage(Class<?> messageHandlerClass, Class<?> messageClass, int id, com.crossversionenabler.compat.util.LegacySide side) {
        LOGGER.info("[Bridge] LegacyNetworkAdapter: パケット登録を受け付けました: ID={}, Message={}, Side={}", id, messageClass.getSimpleName(), side);

        // 1.20.1のSimpleChannelへダミーのコーデックと共に繋ぎ込む
        this.realChannel.registerMessage(
                id,
                (Class<Object>) messageClass,
                (msg, buf) -> {}, // 後ほどリフレクションでmsg.toBytes(buf)を呼ぶように拡張
                (buf) -> {
                    try {
                        return messageClass.getDeclaredConstructor().newInstance();
                    }
                    catch (Exception e) { // ⭕ 修正: マルチキャッチを解消し、Exceptionで一括受取
                        return null;
                    }
                },
                (msg, contextSupplier) -> {
                    contextSupplier.get().setPacketHandled(true);
                }
        );
    }

    public SimpleChannel getRealChannel() {
        return this.realChannel;
    }
}