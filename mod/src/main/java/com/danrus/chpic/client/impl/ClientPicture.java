package com.danrus.chpic.client.impl;

import com.danrus.chpic.api.Picture;
import com.danrus.chpic.client.core.ClientPictureManager;
import com.danrus.chpic.client.utils.Id;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.resources.ResourceLocation;

import java.util.UUID;

public class ClientPicture extends Picture {
    public ClientPicture(UUID id, byte[] pixels, int width, int height) {
        super(id, pixels, width, height);
    }

    public ClientPicture(byte[] pixels, int width, int height) {
        super(pixels, width, height);
    }

    public ClientPicture(byte[] pixels) {
        super(pixels);
    }

    public ClientPicture(NativeImage image) {
        super(convertPixels(image.getPixels()), image.getWidth(), image.getHeight());
    }

    public NativeImage toNativeImage() {
        NativeImage image = new NativeImage(getWidth(), getHeight(), false);
        int[] pixels = new int[getWidth() * getHeight()];
        byte[] bytes = getPixels();
        for (int i = 0; i < pixels.length; i++) {
            int r = bytes[i * 3] & 0xFF;
            int g = bytes[i * 3 + 1] & 0xFF;
            int b = bytes[i * 3 + 2] & 0xFF;
            pixels[i] = (0xFF << 24) | (r << 16) | (g << 8) | b; // ARGB
        }
        for (int y = 0; y < getHeight(); y++) {
            for (int x = 0; x < getWidth(); x++) {
                image.setPixelABGR(x, y, pixels[y * getWidth() + x]);
            }
        }
        return image;
    }

    public ResourceLocation register() {
        return ClientPictureManager.getInstance().registerPicture(this);
    }

    private static byte[] convertPixels(int[] pixels) {
        byte[] bytes = new byte[pixels.length * 3];
        for (int i = 0; i < pixels.length; i++) {
            int argb = pixels[i];
            bytes[i * 3] = (byte) ((argb >> 16) & 0xFF);     // R
            bytes[i * 3 + 1] = (byte) ((argb >> 8) & 0xFF);  // G
            bytes[i * 3 + 2] = (byte) (argb & 0xFF);         // B
        }
        return bytes;
    }

}
