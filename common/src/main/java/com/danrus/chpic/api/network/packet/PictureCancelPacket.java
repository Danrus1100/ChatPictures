package com.danrus.chpic.api.network.packet;

import com.danrus.chpic.api.network.NetworkPacket;
import com.danrus.chpic.api.network.PacketType;

import java.nio.ByteBuffer;
import java.util.UUID;

public class PictureCancelPacket extends NetworkPacket {
    UUID transferId;
    CancelReason reason;

    protected PictureCancelPacket() {
        super(PacketType.PICTURE_CANCEL);
    }


    @Override
    public void encode(ByteBuffer buffer) {
        buffer.putLong(transferId.getMostSignificantBits());
        buffer.putLong(transferId.getLeastSignificantBits());
        buffer.putInt(reason.ordinal());
    }

    @Override
    public void decode(ByteBuffer buffer) {
        long mostSig = buffer.getLong();
        long leastSig = buffer.getLong();
        this.transferId = new UUID(mostSig, leastSig);
        int reasonOrdinal = buffer.getInt();
        this.reason = CancelReason.values()[reasonOrdinal];
    }
}

enum CancelReason {
    USER_CANCELLED,
    TIMEOUT,
    ERROR
}
