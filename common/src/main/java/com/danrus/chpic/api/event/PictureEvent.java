package com.danrus.chpic.api.event;

import com.danrus.chpic.api.Picture;

public interface PictureEvent {
    Picture getPicture();
    boolean isCancellable();
    boolean isCancelled();
    void setCancelled(boolean cancelled);
}
