package com.crossversionenabler.compat.wrapper;

import net.minecraft.resources.ResourceLocation;

/**
 * 1.12.2の IForgeRegistryEntry をエミュレート
 * すべてのレジストリアイテム（ブロック、アイテム等）の親インターフェース
 *
 * 古いModが古い方式でレジストリエントリを扱う際に、
 * 新規1.20.1の ResourceLocation ベースのレジストリシステムへの橋渡しを行う
 */
public interface IForgeRegistryEntryWrapper<V> {

    /**
     * 古いModが呼ぶ setRegistryName(ResourceLocation)
     * エントリにレジストリ名を設定する
     *
     * @param name レジストリ名 (例: new ResourceLocation("modid", "block_name"))
     * @return このオブジェクト (メソッドチェーン対応)
     */
    V setRegistryName(ResourceLocation name);

    /**
     * 古いModが呼ぶ setRegistryName(String)
     * 文字列版のレジストリ名設定
     *
     * @param name レジストリ名 ("modid:name" 形式)
     * @return このオブジェクト
     */
    V setRegistryName(String name);

    /**
     * 古いModが呼ぶ getRegistryName()
     * レジストリ名を取得する
     *
     * @return 現在のレジストリ名、設定されていない場合はnull
     */
    ResourceLocation getRegistryName();

    /**
     * レジストリ名が設定されているかチェック
     *
     * @return レジストリ名が設定されている場合true
     */
    default boolean hasRegistryName() {
        return getRegistryName() != null;
    }
}
