package com.crossversionenabler.compat.common;

import net.minecraftforge.eventbus.api.IEventBus;

/**
 * 旧Modから「クラス」として扱われるためのラッパー
 */
public class LegacyEventBus {
    private final IEventBus parent;

    public LegacyEventBus(IEventBus parent) {
        this.parent = parent;
    }

    // 旧Modが呼び出す主要なメソッド（registerなど）をすべて定義し、本物に委譲する
    public void register(Object target) {
        this.parent.register(target);
    }

    public void unregister(Object target) {
        this.parent.unregister(target);
    }

    // その他、Waystonesが内部で呼んでいるメソッドがあればここに追記
}