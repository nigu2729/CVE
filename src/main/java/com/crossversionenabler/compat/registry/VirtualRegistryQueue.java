package com.crossversionenabler.compat.registry;

import net.minecraft.resources.ResourceLocation;
import java.util.ArrayList;
import java.util.List;

public class VirtualRegistryQueue {
    // レジストリ名付きエントリ（1.12.2の IForgeRegistryEntry#getRegistryName() で取得）
    public static final List<RegistryEntry<?>> QUEUED_ENTRIES = new ArrayList<>();

    public static record RegistryEntry<T>(ResourceLocation registryName, T value) {}

    // 従来のキュー（後方互換性のため残す）
    public static final List<Object> QUEUED_ITEMS = new ArrayList<>();
    public static final List<Object> QUEUED_BLOCKS = new ArrayList<>();
    public static final List<Object> QUEUED_ENTITIES = new ArrayList<>();
    public static final List<TileEntityEntry> QUEUED_TILE_ENTITIES = new ArrayList<>();
    public static record TileEntityEntry(Class<?> tileEntityClass, ResourceLocation registryName) {}
}