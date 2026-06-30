package com.crossversionenabler.compat.adapter;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;

/**
 * 1.12.2の TileEntity を継承するModクラスのためのアダプター。
 * 1.20.1の BlockEntity として振る舞う。
 */
public class LegacyTileEntity extends BlockEntity {

    public LegacyTileEntity() {
        // 1.12.2は引数なしコンストラクタだったが、1.20.1は情報を要求される。
        // クラスロード時のクラッシュを回避するため、ひとまずダミー値（nullとAIR）を渡す。
        super(null, BlockPos.ZERO, Blocks.AIR.defaultBlockState());
    }

    // 古いModが呼ぶかもしれない NBT 関連のガワ（必要に応じて拡張）
    public void readFromNBT(Object nbt) {
    }

    public Object writeToNBT(Object nbt) {
        return nbt;
    }
}