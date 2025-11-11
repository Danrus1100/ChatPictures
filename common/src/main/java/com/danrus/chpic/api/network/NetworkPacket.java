package com.danrus.chpic.api.network;

import java.nio.ByteBuffer;

public abstract class NetworkPacket {
    private final PacketType type;

    protected NetworkPacket(PacketType type) {
        this.type = type;
    }

    public abstract void encode(ByteBuffer buffer);
    public abstract void decode(ByteBuffer buffer);

    public PacketType getType() {
        return type;
    }
}

