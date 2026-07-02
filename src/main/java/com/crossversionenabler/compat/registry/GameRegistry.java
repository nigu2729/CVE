package com.crossversionenabler.compat.registry;

import com.crossversionenabler.compat.IWorldGeneratorWrapper;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import org.slf4j.Logger;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameRegistry {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static Object register(Object entry) {
        try {
            // 1.12.2の IForgeRegistryEntry#getRegistryName() をリフレクションで呼び出し
            Method getRegistryName = entry.getClass().getMethod("getRegistryName");
            ResourceLocation registryName = (ResourceLocation) getRegistryName.invoke(entry);

            if (registryName != null) {
                VirtualRegistryQueue.QUEUED_ENTRIES.add(
                        new VirtualRegistryQueue.RegistryEntry<>(registryName, entry)
                );
                LOGGER.info("[Bridge] GameRegistry経由でキューに登録: {} -> {}", registryName, entry.getClass().getSimpleName());
            }
        } catch (Exception e) {
            LOGGER.warn("[Bridge] GameRegistry.register でエラー: {}", entry.getClass().getName(), e);
        }
        return entry;
    }

    public static Block registerBlock(Block block, String name) {
        VirtualRegistryQueue.QUEUED_BLOCKS.add(block);
        LOGGER.info("[Bridge] GameRegistry.registerBlock経由で登録しました: {}", name);
        return block;
    }

    public static Item registerItem(Item item, String name) {
        VirtualRegistryQueue.QUEUED_ITEMS.add(item);
        LOGGER.info("[Bridge] GameRegistry.registerItem経由で登録しました: {}", name);
        return item;
    }

    /**
     * ⭕ 追加: 1.12.2の GameRegistry.registerTileEntity を本物としてエミュレート
     */
    public static void registerTileEntity(Class<?> tileEntityClass, ResourceLocation key) {
        VirtualRegistryQueue.QUEUED_TILE_ENTITIES.add(new VirtualRegistryQueue.TileEntityEntry(tileEntityClass, key));
        LOGGER.info("[Bridge] TileEntity クラスをレジストリキューに保留しました: {} -> {}", key, tileEntityClass.getName());
    }

    private static final List<IWorldGeneratorWrapper> GENERATORS = new ArrayList<>();
    private static boolean isRegisteredListener = false;

    public static void registerWorldGenerator(IWorldGeneratorWrapper generator, int weight) {
        LOGGER.info("[Bridge] 鉱石ジェネレーターが登録されました: {}, Weight: {}", generator.getClass().getName(), weight);
        GENERATORS.add(generator);

        // 最初の一回だけ、Forgeのイベントバスに自身を登録して生成処理をフックする
        if (!isRegisteredListener) {
            MinecraftForge.EVENT_BUS.register(GameRegistry.class);
            isRegisteredListener = true;
        }
    }

    /**
     * ⭕ 修正版: 鉱石生成フック
     */
    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        // 新規生成されたチャンクのみを対象にする
        if (event.isNewChunk() && !GENERATORS.isEmpty()) {
            ChunkAccess chunk = event.getChunk();

            // 💡 Level ではなく、シード値を持つ net.minecraft.server.level.ServerLevel にキャスト
            if (event.getLevel() instanceof net.minecraft.server.level.ServerLevel serverWorld) {
                int chunkX = chunk.getPos().x;
                int chunkZ = chunk.getPos().z;

                // serverWorld.getSeed() が正常に解決できるようになります
                Random random = new Random(serverWorld.getSeed());
                long xSeed = random.nextLong() >> 2 + 1L;
                long zSeed = random.nextLong() >> 2 + 1L;
                random.setSeed(xSeed * chunkX + zSeed * chunkZ ^ serverWorld.getSeed());

                // 登録されているすべての古いジェネレーターを実行
                for (IWorldGeneratorWrapper generator : GENERATORS) {
                    try {
                        generator.generate(random, chunkX, chunkZ, serverWorld, null, null);
                    } catch (Exception e) {
                        LOGGER.error("[Bridge] 鉱石の生成中にエラーが発生しました: " + generator.getClass().getName(), e);
                    }
                }
            }
        }
    }
}