package com.danrus.chpic.impl.platform;

import com.danrus.chpic.api.network.NetworkHandler;
import com.danrus.chpic.api.platform.Platform;
import com.danrus.chpic.api.platform.PlatformType;
import com.danrus.chpic.impl.network.FabricNetworkHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.UUID;

public class FabricPlatform implements Platform<FabricPlayer, FabricChatComponent, FabricServer> {
    @Override
    public NetworkHandler<FabricPlayer> createNetworkHandler() {
        return new FabricNetworkHandler();
    }

    @Override
    public void sendChatMessage(FabricPlayer player, FabricChatComponent component) {

    }

    @Override
    public FabricPlayer wrapPlayer(Object nativePlayer) {
        if (nativePlayer instanceof ServerPlayer) {
            return new FabricPlayer((ServerPlayer) nativePlayer);
        }
        throw new IllegalArgumentException("Invalid native player type: " + nativePlayer.getClass().getName() + ", must be ServerPlayer");
    }

    @Override
    public FabricChatComponent createPictureComponent(Object component) {
        if (component instanceof Component) {
            return new FabricChatComponent((Component) component);
        }
        throw new IllegalArgumentException("Invalid component type: " + component.getClass().getName());
    }

    @Override
    public FabricPlayer getPlayerByUUID(UUID uuid) {
        return null;
    }

    @Override
    public FabricServer getServer() {
        return null;
    }

    @Override
    public boolean isClient() {
        return Minecraft.getInstance().isLocalServer();
    }

    @Override
    public PlatformType getPlatformType() {
        return null;
    }
}
