package com.danrus.chpic.api.platform.entity;

import java.util.UUID;

public interface Player {
    UUID getUUID();
    String getName();
    boolean isServer();
}
