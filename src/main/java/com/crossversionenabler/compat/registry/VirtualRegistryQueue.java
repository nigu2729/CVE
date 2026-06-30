package com.crossversionenabler.compat.registry;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

/**
 * 1.12.2のModが登録しようとしたオブジェクトを一時保管するキュー
 */
public class VirtualRegistryQueue {
    public static final List<Item> QUEUED_ITEMS = new ArrayList<>();
    public static final List<Block> QUEUED_BLOCKS = new ArrayList<>();
    public static final List<Entity> QUEUED_ENTITIES = new ArrayList<>();
    public static final List<TileEntityEntry> QUEUED_TILE_ENTITIES = new ArrayList<>();
    public static record TileEntityEntry(Class<?> tileEntityClass, ResourceLocation registryName) {}
    public static final List<Biome> QUEUED_BIOMES = new ArrayList<>();
    public static final List<Sound>  QUEUED_SOUNDS = new ArrayList<>();
}