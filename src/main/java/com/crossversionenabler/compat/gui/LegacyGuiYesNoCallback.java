package com.crossversionenabler.compat.gui;

/**
 * 1.12.2 の net.minecraft.client.gui.GuiYesNoCallback をエミュレートするインターフェース。
 * 古いModの画面が「はい/いいえ」画面の結果を受け取るために実装します。
 */
public interface LegacyGuiYesNoCallback {

    /**
     * 1.12.2 当時のコールバックメソッド
     * @param result 「はい」なら true、「いいえ」なら false
     * @param id ダイアログを呼び出す際に指定した識別用ID
     */
    void confirmClicked(boolean result, int id);
}