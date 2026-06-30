package com.crossversionenabler.compat;

import net.minecraftforge.eventbus.api.Event;

/**
 * 1.12.2の ModelRegistryEvent のダミー。
 * 1.20.1には存在しないため、NoClassDefFoundError を回避するために存在する。
 */
public class ModelRegistryEventWrapper extends Event {
    // 1.12.2のこのイベントは主にマーカーとして使われるため、
    // 中身は空で問題ない（クラッシュしなければOK）。
}