package com.crossversionenabler.compat.adapter;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class LegacyItem extends Item {
    // 1.12.2の引数なしコンストラクタを吸収し、1.20.1のPropertiesをでっち上げる
    public LegacyItem() {
        super(new Item.Properties());
    }

    @Override
    public ItemStack getDefaultInstance() {
        return new ItemStack(this);
    }

    // 古いModがチェーンメソッドで呼ぶ設定系をすべて吸収
    public LegacyItem setUnlocalizedName(String name) {
        return this;
    }

    public LegacyItem setRegistryName(String name) {
        // IForgeRegistryEntryWrapper相当の処理。VirtualRegistryQueue側で処理するためここでは無視でOK
        return this;
    }

    public LegacyItem setCreativeTab(Object tab) {
        return this;
    }

    public LegacyItem setMaxStackSize(int maxStackSize) {
        return this;
    }
}