package com.crossversionenabler.compat;

import java.util.Random;

/**
 * 1.12.2の IWorldGenerator のダミーインターフェース。
 * 1.20.1ではコードベースのワールド生成フックが削除されたため、
 * NoClassDefFoundError を回避するための空のマーカインターフェースとして機能する。
 */
public interface IWorldGeneratorWrapper {

    /**
     * 1.12.2の generate メソッドを模倣したスタブ。
     * 1.20.1のForgeはこのメソッドを呼び出さないため、中身は空で良い。
     *
     * ※ 引数の World, IChunkGenerator などは1.20.1に存在しないため、
     *    ここでは Object 型にしてコンパイルを通している。
     *    バイナリレベルでは ASM がシグネチャを解決するため、
     *    このスタブが直接呼ばれることはない。
     */
    default void generate(Object random, Object chunkX, Object chunkZ,
                          Object world, Object chunkGenerator, Object provider) {
        // No Operation (1.20.1ではワールド生成フックは無効)
    }
}