package com.crossversionenabler.compat;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;

/**
 * 1.12.2の net.minecraft.creativetab.CreativeTabs の呼び出しを吸収するラッパークラス
 */
public abstract class CreativeTabsWrapper {

    private final String label;
    // 1.20.1の実際のクリエイティブタブを保持するフィールド
    private CreativeModeTab modernTab;

    // 1.12.2でModが呼び出すコンストラクタを再現
    public CreativeTabsWrapper(String label) {
        this.label = label;
        // ここで 1.20.1 形式の CreativeModeTab のビルド/登録処理をキューに入れるなどして
        // 古いシステムの登録を 1.20.1 の DeferredRegister 等にブリッジします。
        // （まずはクラッシュを回避するために空でもOKです）
    }

    // 1.12.2でModがアイコンを指定するために必ず実装させられる抽象メソッドのガワ
    // 1.20.1の環境に合わせて ItemStack のインポートを調整してください
    public abstract ItemStack getTabIconItem(); // 1.12.2 MCPマッピングのメソッド名

    // 古いModが呼び出すその他のメソッドのガワも、必要に応じて追加していく
    public String getTabLabel() {
        return this.label;
    }
}