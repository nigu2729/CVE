package com.crossversionenabler.compat.wrapper;

import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 1.12.2の IForgeRegistry をエミュレート
 * 古いModが古いレジストリAPI（登録、取得等）を使用する際に、
 * 新規1.20.1のレジストリシステムへの橋渡しを行う
 *
 * 使用例:
 *   IForgeRegistry<Block> blockRegistry = ...
 *   Block myBlock = blockRegistry.getValue(new ResourceLocation("modid:myblock"))
 *   blockRegistry.register(myNewBlock);
 */
public class IForgeRegistryWrapper<V extends IForgeRegistryEntryWrapper<V>> {
    private static final Logger LOGGER = LogUtils.getLogger();

    private final Map<ResourceLocation, V> entries = new LinkedHashMap<>();
    private final String registryName;
    private final Class<V> elementType;
    private V defaultValue = null;

    /**
     * レジストリの構築
     *
     * @param registryName レジストリ名 (例: "minecraft:blocks")
     * @param elementType レジストリの要素型クラス
     */
    public IForgeRegistryWrapper(String registryName, Class<V> elementType) {
        this.registryName = registryName;
        this.elementType = elementType;
        LOGGER.debug("[IForgeRegistry] {} レジストリを初期化", registryName);
    }

    // ==========================================
    // 古いModが呼ぶメソッド
    // ==========================================

    /**
     * キーに対応する値を取得
     *
     * @param key ResourceLocation キー
     * @return 対応する値、見つからない場合はnull
     */
    public V getValue(ResourceLocation key) {
        if (key == null) {
            return defaultValue;
        }
        V value = entries.get(key);
        if (value == null) {
            LOGGER.warn("[IForgeRegistry] {} で '{}' が見つかりません", registryName, key);
        }
        return value;
    }

    /**
     * キー（文字列）に対応する値を取得
     *
     * @param key キー ("modid:name" 形式)
     * @return 対応する値
     */
    public V getValue(String key) {
        return getValue(new ResourceLocation(key));
    }

    /**
     * すべての値を取得
     *
     * @return 値のコレクション
     */
    public Collection<V> getValues() {
        return Collections.unmodifiableCollection(entries.values());
    }

    /**
     * すべてのキーを取得
     *
     * @return キーのセット
     */
    public Set<ResourceLocation> getKeys() {
        return Collections.unmodifiableSet(entries.keySet());
    }

    /**
     * レジストリに値を登録
     * 古いModが呼ぶ register メソッド
     *
     * @param value 登録する値（setRegistryName()で名前が設定されていることが前提）
     */
    public void register(V value) {
        if (!value.hasRegistryName()) {
            throw new IllegalArgumentException("Register value must have a registry name! Value: " + value);
        }

        ResourceLocation name = value.getRegistryName();
        if (entries.containsKey(name)) {
            LOGGER.warn("[IForgeRegistry] {} '{}' を再登録します（上書き）", registryName, name);
        }

        entries.put(name, value);
        LOGGER.debug("[IForgeRegistry] {} '{}' を登録しました", registryName, name);
    }

    /**
     * デフォルト値を設定
     *
     * @param defaultValue デフォルト値
     */
    public void setDefaultValue(V defaultValue) {
        this.defaultValue = defaultValue;
        if (defaultValue != null && defaultValue.hasRegistryName()) {
            LOGGER.debug("[IForgeRegistry] {} のデフォルト値を設定: {}", registryName, defaultValue.getRegistryName());
        }
    }

    /**
     * デフォルト値を取得
     *
     * @return デフォルト値
     */
    public V getDefaultValue() {
        return defaultValue;
    }

    /**
     * レジストリが空かチェック
     *
     * @return 空の場合true
     */
    public boolean isEmpty() {
        return entries.isEmpty();
    }

    /**
     * レジストリのサイズを取得
     *
     * @return エントリ数
     */
    public int size() {
        return entries.size();
    }

    /**
     * キーが含まれているかチェック
     *
     * @param key キー
     * @return 含まれている場合true
     */
    public boolean containsKey(ResourceLocation key) {
        return entries.containsKey(key);
    }

    /**
     * 値が含まれているかチェック
     *
     * @param value 値
     * @return 含まれている場合true
     */
    public boolean containsValue(V value) {
        return entries.containsValue(value);
    }

    /**
     * キーを削除（古いModで稀に使用される）
     *
     * @param key キー
     * @return 削除された値、見つからない場合はnull
     */
    public V remove(ResourceLocation key) {
        LOGGER.debug("[IForgeRegistry] {} から '{}' を削除", registryName, key);
        return entries.remove(key);
    }

    /**
     * すべてをクリア
     */
    public void clear() {
        LOGGER.debug("[IForgeRegistry] {} をクリア", registryName);
        entries.clear();
    }

    /**
     * キーのリストを取得（古いModとの互換性）
     *
     * @return キーのリスト
     */
    public List<ResourceLocation> getKeys(Class<?> clazz) {
        return new ArrayList<>(entries.keySet());
    }

    /**
     * デバッグ用: レジストリの内容を出力
     */
    @Override
    public String toString() {
        return String.format("IForgeRegistry{name=%s, entries=%d}", registryName, entries.size());
    }

    /**
     * レジストリの詳細を出力
     */
    public String toDetailedString() {
        String entriesStr = entries.keySet().stream()
                .map(ResourceLocation::toString)
                .collect(Collectors.joining(", "));
        return String.format("IForgeRegistry{name=%s, entries=[%s]}", registryName, entriesStr);
    }
}
