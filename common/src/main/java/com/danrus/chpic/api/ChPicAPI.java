package com.danrus.chpic.api;

import com.danrus.chpic.api.event.PictureEvent;
import com.danrus.chpic.api.event.PictureEventListener;
import com.danrus.chpic.api.event.PictureRegisteredEvent;
import com.danrus.chpic.api.event.PictureSendEvent;
import com.danrus.chpic.api.platform.Platform;
import com.danrus.chpic.api.platform.entity.ChatComponent;
import com.danrus.chpic.api.platform.entity.Player;
import com.danrus.chpic.api.platform.entity.Server;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class ChPicAPI<P extends Player,
        C extends ChatComponent,
        S extends Server> {

    private static ChPicAPI<?, ?, ?> INSTANCE;

    private final Platform<P, C, S> platform;
    private final Map<UUID, Picture> pictureCache = new ConcurrentHashMap<>();
    private final Map<Class<?>, List<PictureEventListener<?>>> eventListeners = new ConcurrentHashMap<>();

    public static <P extends Player,
            C extends ChatComponent,
            S extends Server>
    void initialize(Platform<P, C, S> adapter) {
        if (INSTANCE == null) {
            INSTANCE = new ChPicAPI<>(adapter);
        }
    }

    @SuppressWarnings("unchecked")
    public static <P extends Player,
            C extends ChatComponent,
            S extends Server>
    ChPicAPI<P, C, S> getInstance() {
        if (INSTANCE == null) {
            throw new IllegalStateException("ChPicAPI not initialized");
        }
        return (ChPicAPI<P, C, S>) INSTANCE;
    }

    private ChPicAPI(Platform<P, C, S> adapter) {
        this.platform = adapter;
    }

    public void registerPicture(Picture picture) {
        pictureCache.put(picture.getId(), picture);
        postEvent(new PictureRegisteredEvent(picture));
    }

    public Picture getPicture(UUID id) {
        return pictureCache.get(id);
    }

    public <E extends PictureEvent> void addEventListener(
            Class<E> eventType,
            PictureEventListener<E> listener) {
        eventListeners.computeIfAbsent(eventType, k -> new CopyOnWriteArrayList<>())
                .add(listener);
    }

    public <E extends PictureEvent> void removeEventListener(
            Class<E> eventType,
            PictureEventListener<E> listener) {
        List<PictureEventListener<?>> listeners = eventListeners.get(eventType);
        if (listeners != null) {
            listeners.remove(listener);
        }
    }

    @SuppressWarnings("unchecked")
    private <E extends PictureEvent> void postEvent(E event) {
        List<PictureEventListener<?>> listeners = eventListeners.get(event.getClass());
        if (listeners != null) {
            for (PictureEventListener<?> listener : listeners) {
                ((PictureEventListener<E>) listener).onEvent(event);
            }
        }
    }

    public void sendPicture(Picture picture, P target) {
        PictureSendEvent<P> event = new PictureSendEvent<>(picture, null, target);
        postEvent(event);

        if (!event.isCancelled()) {
            platform.createNetworkHandler().sendPicture(picture, target);
        }
    }

    public Platform<P, C, S> getPlatform() {
        return platform;
    }
}
