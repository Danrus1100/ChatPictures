package com.danrus.chpic.api.event;

import com.danrus.chpic.api.Picture;

public class PictureRegisteredEvent extends AbstractPictureEvent {
    public PictureRegisteredEvent(Picture picture) {
        super(picture, false);
    }
}