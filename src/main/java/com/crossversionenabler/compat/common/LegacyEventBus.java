package com.crossversionenabler.compat.common;

import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.GenericEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.IEventBusInvokeDispatcher;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

import java.util.function.Consumer;

/**
 * 1.12.2の EventBus をエミュレート
 * → 1.20.1の IEventBus へ完全に橋渡し
 */
public class LegacyEventBus implements IEventBus {
    private static final Logger LOGGER = LogUtils.getLogger();

    private final IEventBus delegate;

    public LegacyEventBus(IEventBus delegate) {
        this.delegate = delegate;
    }

    @Override
    public void register(Object target) {
        LOGGER.debug("[LegacyEventBus] register called for {}", target.getClass().getSimpleName());
        delegate.register(target);
    }

    @Override
    public void unregister(Object object) {
        LOGGER.debug("[LegacyEventBus] unregister called for {}", object.getClass().getSimpleName());
        delegate.unregister(object);
    }

    // ⭐ 実際のIEventBusに合わせて Consumer<T> に修正
    @Override
    public <T extends Event> void addListener(Consumer<T> consumer) {
        delegate.addListener(consumer);
    }

    @Override
    public <T extends Event> void addListener(EventPriority priority, Consumer<T> consumer) {
        delegate.addListener(priority, consumer);
    }

    @Override
    public <T extends Event> void addListener(EventPriority priority, boolean receiveCanceled, Consumer<T> consumer) {
        delegate.addListener(priority, receiveCanceled, consumer);
    }

    @Override
    public <T extends Event> void addListener(EventPriority priority, boolean receiveCanceled, Class<T> eventType, Consumer<T> consumer) {
        delegate.addListener(priority, receiveCanceled, eventType, consumer);
    }

    // ⭐ 不足していた addGenericListener を追加
    @Override
    public <T extends GenericEvent<? extends F>, F> void addGenericListener(Class<F> eventType, Consumer<T> consumer) {
        delegate.addGenericListener(eventType, consumer);
    }

    @Override
    public <T extends GenericEvent<? extends F>, F> void addGenericListener(Class<F> eventType, EventPriority priority, Consumer<T> consumer) {
        delegate.addGenericListener(eventType, priority, consumer);
    }

    @Override
    public <T extends GenericEvent<? extends F>, F> void addGenericListener(Class<F> eventType, EventPriority priority, boolean receiveCanceled, Consumer<T> consumer) {
        delegate.addGenericListener(eventType, priority, receiveCanceled, consumer);
    }

    @Override
    public <T extends GenericEvent<? extends F>, F> void addGenericListener(Class<F> eventType, EventPriority priority, boolean receiveCanceled, Class<T> eventClassType, Consumer<T> consumer) {
        delegate.addGenericListener(eventType, priority, receiveCanceled, eventClassType, consumer);
    }

    @Override
    public boolean post(Event event) {
        return delegate.post(event);
    }

    // ⭐ 不足していた post(Event, IEventBusInvokeDispatcher) を追加
    @Override
    public boolean post(Event event, IEventBusInvokeDispatcher wrapper) {
        return delegate.post(event, wrapper);
    }

    @Override
    public void shutdown() {
        LOGGER.debug("[LegacyEventBus] shutdown called");
        delegate.shutdown();
    }

    // ⭐ 不足していた start() を追加
    @Override
    public void start() {
        LOGGER.debug("[LegacyEventBus] start called");
        delegate.start();
    }
}