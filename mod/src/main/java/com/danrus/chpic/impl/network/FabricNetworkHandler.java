package com.danrus.chpic.impl.network;

import com.danrus.chpic.api.Picture;
import com.danrus.chpic.api.network.NetworkHandler;
import com.danrus.chpic.api.network.PacketListener;
import com.danrus.chpic.api.network.PictureTransfer;
import com.danrus.chpic.impl.platform.FabricPlayer;

import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

//TODO: Implement FabricNetworkHandler
public class FabricNetworkHandler implements NetworkHandler<FabricPlayer> {

    private final Map<UUID, SocketChannel> connections;
    private ServerSocketChannel serverChannel;

    public FabricNetworkHandler() {
        connections = new ConcurrentHashMap<>();
    }

    @Override
    public void sendPicture(Picture picture, FabricPlayer target) {
        SocketChannel channel = connections.get(target.getHandle().getUUID());
        if (channel != null && channel.isConnected()) {
            PictureTransfer transfer = new PictureTransfer(picture);
            sendTransfer(channel, transfer);
        }
    }

    @Override
    public void sendPictureToAll(Picture picture) {
        PictureTransfer transfer = new PictureTransfer(picture);
        connections.values().forEach(channel -> sendTransfer(channel, transfer));
    }

    @Override
    public void registerPacketListener(PacketListener listener) {

    }

    @Override
    public void start(int port) {

    }

    @Override
    public void stop() {

    }

    @Override
    public boolean isConnected() {
        return false;
    }

    private void sendTransfer(SocketChannel channel, PictureTransfer transfer) {

    }
}
