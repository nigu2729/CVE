package com.crossversionenabler.compat.util;

import net.minecraft.util.thread.BlockableEventLoop;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import java.util.concurrent.CompletableFuture;

/**
 * 1.12.2 の net.minecraft.util.IThreadListener を本物としてエミュレートするインターフェース
 */
public interface IThreadListenerWrapper {
    Logger LOGGER = LogUtils.getLogger();

    /**
     * 1.12.2 の IThreadListener.addScheduledTask を完全再現
     * 1.20.1 のメインスレッドランナーへタスクを安全に委譲します。
     */
    default CompletableFuture<Void> addScheduledTask(Runnable runnableToSchedule) {
        try {
            // LogicalSidedProviderのパッケージ迷子を避けるため、ForgeのServerLifecycleHooksまたはMinecraftクラスから直接安全に取得
            BlockableEventLoop<?> executor = null;

            if (Thread.currentThread().getName().contains("server")) {
                // サーバーサイドのメインスレッドイベントループを取得
                executor = net.minecraftforge.server.ServerLifecycleHooks.getCurrentServer();
            } else {
                // クライアントサイドのメインスレッドイベントループを取得
                // (クライアント環境でのみロードされるようにリフレクションまたは完全修飾パスで安全にアクセス)
                executor = net.minecraft.client.Minecraft.getInstance();
            }

            if (executor != null) {
                // ⭕ 修正: tell ではなく execute を使用することで、Runnable を直接メインスレッドに投入
                executor.execute(runnableToSchedule);
                return CompletableFuture.completedFuture(null);
            }
        } catch (Throwable t) {
            LOGGER.error("[Bridge] スレッドタスクの委譲中にエラーが発生しました", t);
        }

        // フォールバック: ループが取れなかった場合はその場で実行（安全ではないがクラッシュ防止）
        runnableToSchedule.run();
        return CompletableFuture.completedFuture(null);
    }

    /**
     * 1.12.2 の IThreadListener.isCallingFromMinecraftThread() の模倣
     */
    default boolean isCallingFromMinecraftThread() {
        try {
            BlockableEventLoop<?> executor = null;
            if (Thread.currentThread().getName().contains("server")) {
                executor = net.minecraftforge.server.ServerLifecycleHooks.getCurrentServer();
            } else {
                executor = net.minecraft.client.Minecraft.getInstance();
            }
            return executor != null && executor.isSameThread();
        } catch (Throwable t) {
            return false;
        }
    }
}