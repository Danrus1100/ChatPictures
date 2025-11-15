package com.danrus.chpic.api.network.packet;

import com.danrus.chpic.api.network.NetworkPacket;
import com.danrus.chpic.api.network.PacketType;

import java.nio.ByteBuffer;
import java.util.UUID;

public class PictureRequestPacket extends NetworkPacket {
    UUID transferId;
    int[] missingChunks;

    protected PictureRequestPacket() {
        super(PacketType.PICTURE_REQUEST);
    }

    @Override
    public void encode(ByteBuffer buffer) {
        buffer.putLong(transferId.getMostSignificantBits());
        buffer.putLong(transferId.getLeastSignificantBits());
        buffer.putInt(missingChunks.length);
        for (int chunkIndex : missingChunks) {
            buffer.putInt(chunkIndex);
        }
    }

    @Override
    public void decode(ByteBuffer buffer) {

    }
}
