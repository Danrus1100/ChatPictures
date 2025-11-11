package com.danrus.chpic.api.event;

import com.danrus.chpic.api.Picture;
import com.danrus.chpic.api.platform.entity.Player;

public class PictureReceiveEvent<P extends Player> extends AbstractPictureEvent{

    private final P receiver;

    public PictureReceiveEvent(Picture picture, P receiver) {
        super(picture, true);
        this.receiver = receiver;
    }

    public P getReceiver() {
        return receiver;
    }

}
