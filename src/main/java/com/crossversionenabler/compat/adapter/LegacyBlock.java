package com.crossversionenabler.compat.adapter;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class LegacyBlock extends Block {

    // 1.12.2の引数なし、またはMaterialを引数に取るコンストラクタを模倣
    public LegacyBlock() {
        super(BlockBehaviour.Properties.of());
    }

    public LegacyBlock(Object material) {
        super(BlockBehaviour.Properties.of());
    }

    public LegacyBlock setUnlocalizedName(String name) {
        return this;
    }

    public LegacyBlock setRegistryName(String name) {
        return this;
    }

    public LegacyBlock setCreativeTab(Object tab) {
        return this;
    }

    public LegacyBlock setHardness(float hardness) {
        return this;
    }

    public LegacyBlock setResistance(float resistance) {
        return this;
    }
}