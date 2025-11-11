package com.danrus.chpic.api.network;

@FunctionalInterface
public interface PacketListener {
    void onPacketReceived(NetworkPacket packet);
}