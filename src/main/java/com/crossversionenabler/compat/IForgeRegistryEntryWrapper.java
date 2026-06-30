package com.crossversionenabler.compat;

import net.minecraft.resources.ResourceLocation;

/**
 * 1.12.2の IForgeRegistryEntry インターフェースを模倣したダミークラス。
 * 1.20.1ではこの概念自体が削除されているため、
 * 古いModが呼び出してもクラッシュしないように「何もしない（スタブ）」メソッドを用意する。
 */
public interface IForgeRegistryEntryWrapper {

    // 1.12.2で使われていた主要なメソッドのシグネチャを模倣
    default ResourceLocation getRegistryName() {
        return null; // 適当なnullを返しておく
    }

    // 1.12.2の setRegistryName(String) に相当するメソッド
    default IForgeRegistryEntryWrapper setRegistryName(String name) {
        return this; // 何もしない
    }

    // 1.12.2の setRegistryName(ResourceLocation) に相当するメソッド
    default IForgeRegistryEntryWrapper setRegistryName(ResourceLocation name) {
        return this; // 何もしない
    }
}