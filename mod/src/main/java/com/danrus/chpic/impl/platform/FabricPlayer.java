package com.danrus.chpic.impl.platform;

import com.danrus.chpic.api.platform.entity.Player;
import net.minecraft.server.level.ServerPlayer;

import java.util.UUID;

public class FabricPlayer implements Player {

    private final ServerPlayer mcPlayer;

    public FabricPlayer(ServerPlayer  mcPlayer) {
        this.mcPlayer = mcPlayer;
    }

    @Override
    public UUID getUUID() {
        return mcPlayer.getUUID();
    }

    @Override
    public String getName() {
        return mcPlayer.getName().getString();
    }

    @Override
    public boolean isServer() {
        return !mcPlayer.isLocalPlayer();
    }

    public ServerPlayer getHandle() {
        return mcPlayer;
    }
}
