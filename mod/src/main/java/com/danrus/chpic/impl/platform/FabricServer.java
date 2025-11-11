package com.danrus.chpic.impl.platform;

import com.danrus.chpic.api.platform.entity.Player;
import com.danrus.chpic.api.platform.entity.Server;
import net.minecraft.server.MinecraftServer;

import java.util.Collection;
import java.util.UUID;

public class FabricServer implements Server {

    private final MinecraftServer mcServer;

    public FabricServer(MinecraftServer mcServer) {
        this.mcServer = mcServer;
    }

    @Override
    public Player getPlayer(UUID uuid) {
        return new FabricPlayer(mcServer.getPlayerList().getPlayer(uuid));
    }

    @Override
    public Collection<? extends Player> getOnlinePlayers() {
        return mcServer.getPlayerList().getPlayers().stream()
                .map(FabricPlayer::new)
                .toList();
    }
}
