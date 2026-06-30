package com.crossversionenabler.compat.common;

import net.minecraftforge.common.MinecraftForge;

public class LegacyMinecraftForge {
    // IEventBusではなく、自作の「クラス」にする
    public static final LegacyEventBus EVENT_BUS = new LegacyEventBus(MinecraftForge.EVENT_BUS);
}