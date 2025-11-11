package com.danrus.chpic.api.network.packet;

import com.danrus.chpic.api.network.NetworkPacket;
import com.danrus.chpic.api.network.PacketType;

import java.nio.ByteBuffer;
import java.util.UUID;


//TODO: Lombok
public class PictureChunkPacket extends NetworkPacket {
    private UUID transferId;
    private int chunkIndex;
    private int totalChunks;
    private byte[] chunkData;
    private int width;
    private int height;

    public PictureChunkPacket() {
        super(PacketType.PICTURE_CHUNK);
    }

    @Override
    public void encode(ByteBuffer buffer) {
        buffer.putLong(transferId.getMostSignificantBits());
        buffer.putLong(transferId.getLeastSignificantBits());
        buffer.putInt(chunkIndex);
        buffer.putInt(totalChunks);
        buffer.putInt(width);
        buffer.putInt(height);
        buffer.putInt(chunkData.length);
        buffer.put(chunkData);
    }

    @Override
    public void decode(ByteBuffer buffer) {
        long mostSig = buffer.getLong();
        long leastSig = buffer.getLong();
        this.transferId = new UUID(mostSig, leastSig);
        this.chunkIndex = buffer.getInt();
        this.totalChunks = buffer.getInt();
        this.width = buffer.getInt();
        this.height = buffer.getInt();
        int length = buffer.getInt();
        this.chunkData = new byte[length];
        buffer.get(chunkData);
    }
}
