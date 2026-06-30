package com.crossversionenabler.compat.adapter;

import net.minecraft.world.item.Item;

/**
 * 1.20.1の正規の Item クラスを継承した互換クラス。
 * 1.20.1のシステムからは「本物のアイテム」として扱われ、
 * 1.12.2のModからは「古いアイテムクラス」として認識される。
 */
public class LegacyItem extends Item {

    // 1.12.2のModは引数なしのコンストラクタを呼ぶので、それを用意する
    public LegacyItem() {
        // ここで、1.20.1が要求するプロパティを勝手に補って親クラス（本物のItem）に渡す
        super(new Item.Properties());
    }

    // 1.12.2のアイテム名設定メソッド
    public LegacyItem setUnlocalizedName(String unlocalizedName) {
        // 1.20.1では翻訳キーの扱いは変わっているが、
        // 古いModがメソッドチェーン( new Item().setUnlocalizedName(...) )を行うため
        // エラーにならないように自分自身を返す
        return this;
    }

    // 1.12.2のクリエイティブタブ設定メソッド
    public LegacyItem setCreativeTab(Object tab) {
        // クリエイティブタブの処理は後で実装するため、今は素通りさせる
        return this;
    }

    // 古いModが「最大スタック数」などを設定するメソッドを呼んできたら、
    // 1.20.1の仕様に合わせて変換する処理をここに書いていく
    public LegacyItem setMaxStackSize(int maxStackSize) {
        // ※本来は Item.Properties にアクセスして書き換える複雑なリフレクションが必要になりますが、
        // まずはクラッシュ回避のガワとして用意します。
        return this;
    }
}