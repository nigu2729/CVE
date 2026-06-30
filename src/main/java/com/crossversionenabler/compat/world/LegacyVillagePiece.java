package com.crossversionenabler.compat.world;

import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.nbt.CompoundTag;

/**
 * 1.12.2 の net.minecraft.world.gen.structure.StructureVillagePieces$Village をエミュレートするクラス。
 * 古いModが村の建造物パーツを追加するために継承します。
 */
public abstract class LegacyVillagePiece extends StructurePiece {

    /**
     * 1.12.2のModが引数なし、または古い特定の引数でスーパーコンストラクタを呼ぶため、
     * 1.20.1のStructurePieceが要求する初期値をダミーとして補って親に渡します。
     */
    public LegacyVillagePiece() {
        // 第1引数: StructurePieceType (nullで一旦クラッシュ回避)
        // 第2引数: CompoundTag (ダミー)
        super(null, new CompoundTag());
    }

    // 1.12.2のコンポーネントが持っていたかもしれないダミーメソッド（必要に応じて拡張）
    // 古いModがパーツ内でNBTを読み書きする際のエラーを防止します。
    protected void writeStructureToNBT(CompoundTag tag) {
    }

    protected void readStructureFromNBT(CompoundTag tag, Object templateManager) {
    }
}