package com.crossversionenabler;

import com.crossversionenabler.compat.FMLInitializationEventWrapper;
import com.crossversionenabler.compat.registry.VirtualRegistryQueue;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;
import org.slf4j.Logger;

import java.lang.reflect.Field; // ⭕ 追加
import java.lang.reflect.Method;

@Mod(CrossVersionEnabler.MODID)
public class CrossVersionEnabler {
    public static final String MODID = "crossversionenabler";
    private static final Logger LOGGER = LogUtils.getLogger();

    public CrossVersionEnabler() {
        var bus = FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener(this::setup);
        bus.addListener(this::onRegister);
    }

    private void setup(final FMLCommonSetupEvent event) {
        LOGGER.info("[CrossVersionEnabler] 古いModの強制初期化を開始します...");
        forceInitOldMod();
    }

    private void onRegister(RegisterEvent event) {
        // アイテムの登録
        if (event.getRegistryKey().equals(ForgeRegistries.Keys.ITEMS)) {
            LOGGER.info("[Bridge] 1.20.1のアイテム登録イベントを受信。キューから流し込みます... (個数: {})", VirtualRegistryQueue.QUEUED_ITEMS.size());

            // ⭐ Object として受け取り、instanceof で Item にキャスト
            for (Object obj : VirtualRegistryQueue.QUEUED_ITEMS) {
                if (obj instanceof Item item) {
                    ResourceLocation name = getRegistryNameReflection(item);
                    if (name != null) {
                        event.register(ForgeRegistries.Keys.ITEMS, name, () -> item);
                        LOGGER.info("[Bridge] 古いアイテムを1.20.1に正式登録しました: {}", name);
                    }
                } else {
                    LOGGER.warn("[Bridge] キューにItem以外のオブジェクトが含まれていました: {}", obj.getClass().getName());
                }
            }
        }

        // ブロックの登録
        if (event.getRegistryKey().equals(ForgeRegistries.Keys.BLOCKS)) {
            LOGGER.info("[Bridge] 1.20.1のブロック登録イベントを受信。キューから流し込みます... (個数: {})", VirtualRegistryQueue.QUEUED_BLOCKS.size());

            // ⭐ Object として受け取り、instanceof で Block にキャスト
            for (Object obj : VirtualRegistryQueue.QUEUED_BLOCKS) {
                if (obj instanceof Block block) {
                    ResourceLocation name = getRegistryNameReflection(block);
                    if (name != null) {
                        event.register(ForgeRegistries.Keys.BLOCKS, name, () -> block);
                        LOGGER.info("[Bridge] 古いブロックを1.20.1に正式登録しました: {}", name);
                    }
                } else {
                    LOGGER.warn("[Bridge] キューにBlock以外のオブジェクトが含まれていました: {}", obj.getClass().getName());
                }
            }
        }

        // BlockEntity の登録
        if (event.getRegistryKey().equals(ForgeRegistries.Keys.BLOCK_ENTITY_TYPES)) {
            LOGGER.info("[Bridge] 1.20.1のBlockEntity登録イベントを受信。個数: {}", VirtualRegistryQueue.QUEUED_TILE_ENTITIES.size());

            // ⭐ こちらも同様に Object から Block にキャストして配列化
            net.minecraft.world.level.block.Block[] validBlocks = VirtualRegistryQueue.QUEUED_BLOCKS.stream()
                    .filter(obj -> obj instanceof Block)
                    .map(obj -> (Block) obj)
                    .toArray(net.minecraft.world.level.block.Block[]::new);

            for (VirtualRegistryQueue.TileEntityEntry entry : VirtualRegistryQueue.QUEUED_TILE_ENTITIES) {
                try {
                    net.minecraft.world.level.block.entity.BlockEntityType<?> type =
                            net.minecraft.world.level.block.entity.BlockEntityType.Builder.of(
                                    (pos, state) -> {
                                        try {
                                            return (net.minecraft.world.level.block.entity.BlockEntity) entry.tileEntityClass().getDeclaredConstructor().newInstance();
                                        } catch (Exception e) {
                                            throw new RuntimeException("[Bridge] TileEntityのインスタンス化に失敗しました: " + entry.tileEntityClass(), e);
                                        }
                                    },
                                    validBlocks
                            ).build(null);

                    event.register(ForgeRegistries.Keys.BLOCK_ENTITY_TYPES, entry.registryName(), () -> type);
                    LOGGER.info("[Bridge] 古いTileEntityを1.20.1のBlockEntityTypeとして正式登録しました: {}", entry.registryName());
                } catch (Exception e) {
                    LOGGER.error("[Bridge] TileEntityの動的登録中にエラーが発生しました: {}", entry.registryName(), e);
                }
            }
        }
    }

    private ResourceLocation getRegistryNameReflection(Object obj) {
        try {
            Method method = obj.getClass().getMethod("getRegistryName");
            return (ResourceLocation) method.invoke(obj);
        } catch (Exception e) {
            LOGGER.error("[Bridge] オブジェクトからのレジストリ名取得に失敗しました: {}", obj.getClass().getName(), e);
            return null;
        }
    }

    private void forceInitOldMod() {
        try {
            Class<?> oldModMainClass = Class.forName("net.blay09.mods.waystones.Waystones");

            // 1. クラスのインスタンス化[cite: 1]
            Object modInstance = oldModMainClass.getDeclaredConstructor().newInstance();

            // ⭕ 2. メソッド実行前に、インスタンスへ Proxy を強制注入する
            ProxyInjector.injectSidedProxy(modInstance);

            // 3. 初期化メソッドの実行[cite: 1]
            for (Method method : oldModMainClass.getDeclaredMethods()) {
                Class<?>[] params = method.getParameterTypes();
                if (params.length == 1 && params[0] == FMLInitializationEventWrapper.class) {
                    LOGGER.info("[CrossVersionEnabler] 初期化メソッドを発見し、強制実行します: " + method.getName());
                    method.setAccessible(true);
                    method.invoke(modInstance, new FMLInitializationEventWrapper());
                }
            }
        } catch (Throwable t) {
            LOGGER.error("[CrossVersionEnabler] 🔴 古いModの強制初期化中に重大なエラーが発生しました:", t);
        }
    }

    /**
     * ⭕ 追加: SidedProxyを解析して自動注入する内部クラス
     */
    public static class ProxyInjector {
        public static void injectSidedProxy(Object modInstance) {
            Class<?> modClass = modInstance.getClass();
            for (Field field : modClass.getDeclaredFields()) {
                if (field.getName().equals("proxy")) {
                    try {
                        field.setAccessible(true);
                        if (field.get(modInstance) != null) continue;

                        String targetClassName = "";
                        boolean isClient = net.minecraftforge.fml.loading.FMLEnvironment.dist.isClient();

                        if (isClient) {
                            targetClassName = "net.blay09.mods.waystones.client.ClientProxy";
                        } else {
                            targetClassName = "net.blay09.mods.waystones.CommonProxy";
                        }

                        Class<?> proxyClass = Class.forName(targetClassName);
                        Object proxyInstance = proxyClass.getDeclaredConstructor().newInstance();
                        field.set(modInstance, proxyInstance);

                        LogUtils.getLogger().info("[Bridge] SidedProxy を動的に注入しました: " + targetClassName);
                    } catch (Exception e) {
                        LogUtils.getLogger().error("[Bridge] Proxyの注入に失敗しました", e);
                    }
                }
            }
        }
    }
}