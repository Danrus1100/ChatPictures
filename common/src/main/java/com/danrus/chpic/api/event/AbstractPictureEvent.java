package com.danrus.chpic.api.event;

import com.danrus.chpic.api.Picture;

public abstract class AbstractPictureEvent implements PictureEvent {
    protected final Picture picture;
    protected boolean cancelled = false;
    private final boolean cancellable;

    public AbstractPictureEvent(Picture picture, boolean cancellable) {
        this.picture = picture;
        this.cancellable = cancellable;
    }

    @Override
    public Picture getPicture() {
        return picture;
    }

    @Override
    public boolean isCancellable() {
        return cancellable;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        if (!cancellable) {
            throw new UnsupportedOperationException("Event is not cancellable");
        }
        this.cancelled = cancelled;
    }
}
