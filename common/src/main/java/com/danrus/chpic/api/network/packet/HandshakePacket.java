package com.danrus.chpic.api.network.packet;

import com.danrus.chpic.api.network.NetworkPacket;
import com.danrus.chpic.api.network.PacketType;

import java.nio.ByteBuffer;

class HandshakePacket extends NetworkPacket {
    int protocolVersion;
    int maxChunkSize;
    boolean supportsCompression;
    String clientVersion;

    protected HandshakePacket() {
        super(PacketType.HANDSHAKE);
    }

    @Override
    public void encode(ByteBuffer buffer) {
        buffer.putInt(protocolVersion);
        buffer.putInt(maxChunkSize);
        buffer.put((byte) (supportsCompression ? 1 : 0));
        byte[] versionBytes = clientVersion.getBytes();
        buffer.putInt(versionBytes.length);
        buffer.put(versionBytes);
    }

    @Override
    public void decode(ByteBuffer buffer) {
        this.protocolVersion = buffer.getInt();
        this.maxChunkSize = buffer.getInt();
        this.supportsCompression = buffer.get() != 0;
        int length = buffer.getInt();
        byte[] versionBytes = new byte[length];
        buffer.get(versionBytes);
        this.clientVersion = new String(versionBytes);
    }
}

