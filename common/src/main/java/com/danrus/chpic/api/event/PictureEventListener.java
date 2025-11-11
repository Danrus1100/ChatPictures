package com.danrus.chpic.api.event;

@FunctionalInterface
public interface PictureEventListener<E extends PictureEvent> {
    public void onEvent(E event);
}
