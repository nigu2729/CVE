package com.crossversionenabler.compat.network;

/**
 * 1.12.2 の net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler の完全模倣
 */
public interface LegacyIMessageHandler<REQ extends LegacyIMessage, REPLY extends LegacyIMessage> {

    REPLY onMessage(REQ message, MessageContext ctx);

    /**
     * 1.12.2 の MessageContext のエミュレート用インナークラス
     */
    public static class MessageContext {
        // 必要に応じて 1.20.1 の NetworkEvent.Context への参照などを保持させる
        public final boolean sideIsServer;

        public MessageContext(boolean sideIsServer) {
            this.sideIsServer = sideIsServer;
        }
    }
}