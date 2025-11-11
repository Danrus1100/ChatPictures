package com.danrus.chpic.api.util;

import com.danrus.chpic.api.ChPicAPI;
import com.danrus.chpic.api.Picture;
import com.danrus.chpic.api.platform.entity.Player;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class PictureMessageBuilder<P extends Player> {
    private Picture picture;
    private final List<P> recipients = new ArrayList<>();
    private String text;

    public PictureMessageBuilder<P> picture(Picture picture) {
        this.picture = picture;
        return this;
    }

    public PictureMessageBuilder<P> to(P player) {
        recipients.add(player);
        return this;
    }

    public PictureMessageBuilder<P> toAll(Collection<P> players) {
        recipients.addAll(players);
        return this;
    }

    public PictureMessageBuilder<P> withText(String text) {
        this.text = text;
        return this;
    }

    public void send() {
        ChPicAPI<P, ?, ?> api = ChPicAPI.getInstance();
        recipients.forEach(player -> api.sendPicture(picture, player));
    }
}
