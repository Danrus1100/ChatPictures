package com.danrus.chpic.api.network.packet;

import com.danrus.chpic.api.network.NetworkPacket;
import com.danrus.chpic.api.network.PacketType;

import java.nio.ByteBuffer;
import java.util.UUID;

/*
 * Acknowledgment packet for picture data transmission.
 */
public class PictureAckPacket extends NetworkPacket {
    UUID transferId;
    int[] acknowledgedChunks; // какие чанки получены
    boolean complete;

    protected PictureAckPacket() {
        super(PacketType.PICTURE_ACK);
    }

    @Override
    public void encode(ByteBuffer buffer) {
        buffer.putLong(transferId.getMostSignificantBits());
        buffer.putLong(transferId.getLeastSignificantBits());
        buffer.putInt(acknowledgedChunks.length);
        for (int chunkIndex : acknowledgedChunks) {
            buffer.putInt(chunkIndex);
        }
        buffer.put((byte) (complete ? 1 : 0));
    }

    @Override
    public void decode(ByteBuffer buffer) {
        long mostSig = buffer.getLong();
        long leastSig = buffer.getLong();
        this.transferId = new UUID(mostSig, leastSig);
        int length = buffer.getInt();
        this.acknowledgedChunks = new int[length];
        for (int i = 0; i < length; i++) {
            this.acknowledgedChunks[i] = buffer.getInt();
        }
        this.complete = buffer.get() != 0;
    }
}
