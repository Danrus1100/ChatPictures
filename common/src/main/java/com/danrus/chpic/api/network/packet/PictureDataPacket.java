package com.danrus.chpic.api.network.packet;

import com.danrus.chpic.api.network.NetworkPacket;
import com.danrus.chpic.api.network.PacketType;

import java.nio.ByteBuffer;
import java.util.UUID;

/**
 * Packet representing complete picture data.
 */
public class PictureDataPacket extends NetworkPacket {

    UUID pictureId;
    int width, height;
    byte[] pixels;

    protected PictureDataPacket() {
        super(PacketType.PICTURE_DATA);
    }

    @Override
    public void encode(ByteBuffer buffer) {
        buffer.putLong(pictureId.getMostSignificantBits());
        buffer.putLong(pictureId.getLeastSignificantBits());
        buffer.putInt(width);
        buffer.putInt(height);
        buffer.put(pixels);
    }

    @Override
    public void decode(ByteBuffer buffer) {
        long mostSig = buffer.getLong();
        long leastSig = buffer.getLong();
        this.pictureId = new UUID(mostSig, leastSig);
        this.width = buffer.getInt();
        this.height = buffer.getInt();
        this.pixels = new byte[buffer.remaining()];
        buffer.get(pixels);
    }
}
