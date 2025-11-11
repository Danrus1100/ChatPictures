package com.danrus.chpic.impl.platform;

import com.danrus.chpic.api.Picture;
import com.danrus.chpic.api.platform.entity.ChatComponent;
import com.danrus.chpic.api.platform.entity.Player;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;


//TODO: Implement ChatComponent for Fabric
public class FabricChatComponent implements ChatComponent {

    //TODO: net.minecraft.network.chat.Component is not exactly what contains Picture data
    private final Component mcComponent;

    public FabricChatComponent(Component component) {
        this.mcComponent = component;
    }

    @Override
    public String getTranslationKey() {
        if (mcComponent instanceof MutableComponent mutableComponent) {
            return mutableComponent.toString();
        }
        return mcComponent.getString();
    }

    @Override
    public String getText() {
        return mcComponent.getString();
    }

    @Override
    public Picture getPicture() {
        return null;
    }

    @Override
    public Player getSender() {
        return null;
    }

    @Override
    public void setText(String text) {

    }

    @Override
    public void setTranslationKey(String key) {

    }

    @Override
    public void setPicture(Picture picture) {

    }

    @Override
    public void setSender(Player sender) {

    }
}
