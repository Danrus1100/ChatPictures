package com.danrus.chpic.api.platform.entity;

import java.util.Collection;
import java.util.UUID;

public interface Server {
    Player getPlayer(UUID uuid);
    Collection<? extends Player> getOnlinePlayers();
}
