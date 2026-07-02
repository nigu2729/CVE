package com.crossversionenabler.compat.wrapper;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;

/**
 * 1.12.2の CreativeTabs クラスの定数を 1.20.1の CreativeModeTabs にマップ
 */
public class CreativeTabsWrapper {

    // 1.12.2の CreativeTabs 定数 → 1.20.1の CreativeModeTabs
    public static final ResourceKey<CreativeModeTab> BUILDING_BLOCKS = CreativeModeTabs.BUILDING_BLOCKS;
    public static final ResourceKey<CreativeModeTab> DECORATIONS = CreativeModeTabs.NATURAL_BLOCKS;
    public static final ResourceKey<CreativeModeTab> REDSTONE = CreativeModeTabs.REDSTONE_BLOCKS;
    public static final ResourceKey<CreativeModeTab> TRANSPORTATION = CreativeModeTabs.TOOLS_AND_UTILITIES;
    public static final ResourceKey<CreativeModeTab> MISC = CreativeModeTabs.INGREDIENTS;
    public static final ResourceKey<CreativeModeTab> ALL_SEARCH = CreativeModeTabs.SEARCH;
    public static final ResourceKey<CreativeModeTab> FOOD = CreativeModeTabs.FOOD_AND_DRINKS;
    public static final ResourceKey<CreativeModeTab> TOOLS = CreativeModeTabs.TOOLS_AND_UTILITIES;
    public static final ResourceKey<CreativeModeTab> COMBAT = CreativeModeTabs.COMBAT;
    public static final ResourceKey<CreativeModeTab> BREWING = CreativeModeTabs.FOOD_AND_DRINKS;
    public static final ResourceKey<CreativeModeTab> MATERIALS = CreativeModeTabs.INGREDIENTS;
    public static final ResourceKey<CreativeModeTab> INVENTORY = CreativeModeTabs.HOTBAR;

    // 1.13以降追加
    public static final ResourceKey<CreativeModeTab> COLORED_BLOCKS = CreativeModeTabs.COLORED_BLOCKS;
    public static final ResourceKey<CreativeModeTab> NATURAL_BLOCKS = CreativeModeTabs.NATURAL_BLOCKS;
    public static final ResourceKey<CreativeModeTab> FUNCTIONAL_BLOCKS = CreativeModeTabs.FUNCTIONAL_BLOCKS;
    public static final ResourceKey<CreativeModeTab> SPAWN_EGGS = CreativeModeTabs.SPAWN_EGGS;
    public static final ResourceKey<CreativeModeTab> OP_BLOCKS = CreativeModeTabs.OP_BLOCKS;

    /**
     * 1.12.2: getTabByName
     */
    public static ResourceKey<CreativeModeTab> getTabByName(String name) {
        switch (name.toUpperCase()) {
            case "BUILDING_BLOCKS": return BUILDING_BLOCKS;
            case "DECORATIONS": return DECORATIONS;
            case "REDSTONE": return REDSTONE;
            case "TRANSPORTATION": return TRANSPORTATION;
            case "MISC": return MISC;
            case "ALL_SEARCH": return ALL_SEARCH;
            case "FOOD": return FOOD;
            case "TOOLS": return TOOLS;
            case "COMBAT": return COMBAT;
            case "BREWING": return BREWING;
            case "MATERIALS": return MATERIALS;
            case "INVENTORY": return INVENTORY;
            default: return MISC;
        }
    }
}