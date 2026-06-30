package com.crossversionenabler.compat;

/**
 * 1.12.2の VillagerRegistry$IVillageCreationHandler のダミーインターフェース。
 * 1.20.1では村生成システムが完全に異なるため、中身は空（マーカー）で良い。
 *
 * ※ 1.12.2のModはこのインターフェースを実装しようとするが、
 *    1.20.1のForge側がこのメソッドを呼ぶことはないため、
 *    NoClassDefFoundErrorを回避できればOK。
 */
public interface IVillageCreationHandlerWrapper {
    // 1.12.2のメソッドシグネチャは、1.20.1に存在しないクラス（StructureVillagePieceWeightなど）を
    // 引数や戻り値に含むため、ここではあえて定義しない。
}