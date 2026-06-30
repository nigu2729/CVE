package com.crossversionenabler.compat;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 1.12.2の FMLInitializationEvent のダミー。
 * 1.20.1には存在しないため、NoClassDefFoundError を回避するために存在する。
 */
public class FMLInitializationEventWrapper {
    private static final Logger LOGGER = LoggerFactory.getLogger("CrossVersionEnabler-Proxy");

    public Logger getModLog() {
        return LOGGER;
    }
}