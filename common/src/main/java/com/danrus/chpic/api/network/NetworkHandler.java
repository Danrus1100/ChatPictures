package com.danrus.chpic.api.network;

import com.danrus.chpic.api.Picture;
import com.danrus.chpic.api.platform.entity.Player;

public interface NetworkHandler<P extends Player> {
    void sendPicture(Picture picture, P target);
    void sendPictureToAll(Picture picture);
    void registerPacketListener(PacketListener listener);
    void start(int port);
    void stop();
    boolean isConnected();
}
