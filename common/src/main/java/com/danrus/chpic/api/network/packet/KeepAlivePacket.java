package com.danrus.chpic.api.network.packet;

import com.danrus.chpic.api.network.NetworkPacket;
import com.danrus.chpic.api.network.PacketType;

import java.nio.ByteBuffer;

public class KeepAlivePacket extends NetworkPacket {
    long timestamp;

    protected KeepAlivePacket() {
        super(PacketType.KEEPALIVE);
    }

    @Override
    public void encode(ByteBuffer buffer) {
        buffer.putLong(timestamp);
    }

    @Override
    public void decode(ByteBuffer buffer) {
        this.timestamp = buffer.getLong();
    }
}