package com.crossversionenabler.compat.world;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

/**
 * 1.12.2 の net.minecraft.world.gen.structure.MapGenStructureIO をエミュレートするクラス
 */
public class LegacyMapGenStructureIO {
    private static final Logger LOGGER = LogUtils.getLogger();

    /**
     * 1.12.2 の MapGenStructureIO.registerStructureComponent(Class, String)
     */
    public static void registerStructureComponent(Class<?> componentClass, String componentId) {
        LOGGER.info("[Bridge] 構造物コンポーネントの登録要求: ID={}, Class={}", componentId, componentClass.getName());
    }

    /**
     * ⭕ 追加: 難読化名（func_143031_a）での呼び出しをそのまま受け止めるエイリアス
     * static は消さず、そのまま本命のメソッドへ処理を横流しします。
     */
    public static void func_143031_a(Class<?> componentClass, String componentId) {
        // 本命のメソッドを呼び出す
        registerStructureComponent(componentClass, componentId);
    }

    /**
     * 1.12.2 の registerStructure
     */
    public static void registerStructure(Class<?> structureClass, String structureName) {
        LOGGER.info("[Bridge] 構造物全体の登録要求: Name={}, Class={}", structureName, structureClass.getName());
    }

    /**
     * 念のため、registerStructure の難読化名（func_143034_b）も呼ばれる可能性が高いため先回りして定義
     */
    public static void func_143034_b(Class<?> structureClass, String structureName) {
        registerStructure(structureClass, structureName);
    }
}