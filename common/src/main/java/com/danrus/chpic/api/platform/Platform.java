package com.danrus.chpic.api.platform;

import com.danrus.chpic.api.network.NetworkHandler;
import com.danrus.chpic.api.platform.entity.ChatComponent;
import com.danrus.chpic.api.platform.entity.Player;
import com.danrus.chpic.api.platform.entity.Server;

import java.util.UUID;

public interface Platform<P extends Player,
        C extends ChatComponent,
        S extends Server> {

    NetworkHandler<P> createNetworkHandler();

    void sendChatMessage(P player, C component);

    P wrapPlayer(Object nativePlayer);

    C createPictureComponent(Object component);

    P getPlayerByUUID(UUID uuid);

    S getServer();

    boolean isClient();

    PlatformType getPlatformType();
}

