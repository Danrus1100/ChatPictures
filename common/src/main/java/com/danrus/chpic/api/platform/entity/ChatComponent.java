package com.danrus.chpic.api.platform.entity;

import com.danrus.chpic.api.Picture;

public interface ChatComponent {
    // getters
    String getTranslationKey();
    String getText();
    Picture getPicture();
    Player getSender();

    //setters
    void setText(String text);
    void setTranslationKey(String key);
    void setPicture(Picture picture);
    void setSender(Player sender);
}
