package com.crossversionenabler.compat.network;

import io.netty.buffer.ByteBuf;

/**
 * 1.12.2 の net.minecraftforge.fml.common.network.simpleimpl.IMessage の完全模倣
 */
public interface LegacyIMessage {
    void fromBytes(ByteBuf buf);
    void toBytes(ByteBuf buf);
}