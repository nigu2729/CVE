package com.crossversionenabler.compat.util;

/**
 * 1.12.2 の net.minecraftforge.fml.relauncher.Side を完全にエミュレートするEnum
 */
public enum LegacySide {
    CLIENT,
    SERVER;

    /**
     * Modがサイドの判定を文字列などから行う場合を想定した互換用メソッド
     */
    public boolean isClient() {
        return this == CLIENT;
    }

    public boolean isServer() {
        return this == SERVER;
    }
}