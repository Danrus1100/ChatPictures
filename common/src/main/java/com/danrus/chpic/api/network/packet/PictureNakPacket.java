package com.danrus.chpic.api.network.packet;

import com.danrus.chpic.api.network.NetworkPacket;
import com.danrus.chpic.api.network.PacketType;

import java.nio.ByteBuffer;
import java.util.UUID;

class PictureNakPacket extends NetworkPacket {

    UUID transferId;
    ErrorCode errorCode;
    String errorMessage;

    protected PictureNakPacket() {
        super(PacketType.PICTURE_NAK);
    }

    @Override
    public void encode(ByteBuffer buffer) {
        buffer.putLong(transferId.getMostSignificantBits());
        buffer.putLong(transferId.getLeastSignificantBits());
        buffer.putInt(errorCode.ordinal());
        byte[] messageBytes = errorMessage.getBytes();
        buffer.putInt(messageBytes.length);
        buffer.put(messageBytes);
    }

    @Override
    public void decode(ByteBuffer buffer) {
        long mostSig = buffer.getLong();
        long leastSig = buffer.getLong();
        this.transferId = new UUID(mostSig, leastSig);
        int errorCodeOrdinal = buffer.getInt();
        this.errorCode = ErrorCode.values()[errorCodeOrdinal];
        int length = buffer.getInt();
        byte[] messageBytes = new byte[length];
        buffer.get(messageBytes);
        this.errorMessage = new String(messageBytes);
    }
}

enum ErrorCode {
    CHECKSUM_FAILED,
    PICTURE_TOO_LARGE,
    UNSUPPORTED_FORMAT,
    OUT_OF_MEMORY,
    TRANSFER_TIMEOUT
}

