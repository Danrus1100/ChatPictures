package com.danrus.chpic.api.network.packet;

import com.danrus.chpic.api.network.NetworkPacket;
import com.danrus.chpic.api.network.PacketType;

import java.nio.ByteBuffer;
import java.util.UUID;

/**
 * Packet representing a chunk of picture data.
 */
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

    public UUID getTransferId() {
        return transferId;
    }

    public void setTransferId(UUID transferId) {
        this.transferId = transferId;
    }

    public int getChunkIndex() {
        return chunkIndex;
    }

    public void setChunkIndex(int chunkIndex) {
        this.chunkIndex = chunkIndex;
    }

    public int getTotalChunks() {
        return totalChunks;
    }

    public void setTotalChunks(int totalChunks) {
        this.totalChunks = totalChunks;
    }

    public byte[] getChunkData() {
        return chunkData == null ? null : chunkData.clone();
    }

    public void setChunkData(byte[] chunkData) {
        this.chunkData = chunkData == null ? null : chunkData.clone();
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}
