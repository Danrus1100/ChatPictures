package com.danrus.chpic.api.event;

import com.danrus.chpic.api.Picture;
import com.danrus.chpic.api.platform.entity.Player;

public class PictureSendEvent<P extends Player> extends AbstractPictureEvent {
    private final P sender;
    private final P target;

    public PictureSendEvent(Picture picture, P sender, P target) {
        super(picture, true);
        this.sender = sender;
        this.target = target;
    }

    public Object getSender() { return sender; }
    public Object getTarget() { return target; }
}
