package com.danrus.chpic.api.network.packet;

import com.danrus.chpic.api.config.ChPicConfig;
import com.danrus.chpic.api.network.NetworkPacket;
import com.danrus.chpic.api.network.PacketType;

import java.nio.ByteBuffer;
import java.util.UUID;

public class PictureMetadataPacket extends NetworkPacket {
    UUID pictureId;
    int width, height;
    int totalSize;        // in bytes
    ChPicConfig.CompressionType compression;
    String mimeType;      // "image/png", "image/jpeg"

    protected PictureMetadataPacket() {
        super(PacketType.PICTURE_METADATA);
    }

    @Override
    public void encode(ByteBuffer buffer) {
        buffer.putLong(pictureId.getMostSignificantBits());
        buffer.putLong(pictureId.getLeastSignificantBits());
        buffer.putInt(width);
        buffer.putInt(height);
        buffer.putInt(totalSize);
        buffer.putInt(compression.ordinal());
        byte[] mimeBytes = mimeType.getBytes();
        buffer.putInt(mimeBytes.length);
        buffer.put(mimeBytes);
    }

    @Override
    public void decode(ByteBuffer buffer) {
        long mostSig = buffer.getLong();
        long leastSig = buffer.getLong();
        this.pictureId = new UUID(mostSig, leastSig);
        this.width = buffer.getInt();
        this.height = buffer.getInt();
        this.totalSize = buffer.getInt();
        int compressionOrdinal = buffer.getInt();
        this.compression = ChPicConfig.CompressionType.values()[compressionOrdinal];
        int length = buffer.getInt();
        byte[] mimeBytes = new byte[length];
        buffer.get(mimeBytes);
        this.mimeType = new String(mimeBytes);
    }
}
