package com.danrus.chpic.api;

import java.util.Objects;
import java.util.UUID;

public class Picture {
    private final UUID id;
    private final byte[] pixels;
    private final int width;
    private final int height;

    public Picture(UUID id, byte[] pixels, int width, int height) {
        this.id = Objects.requireNonNull(id, "Picture ID cannot be null");
        this.pixels = Objects.requireNonNull(pixels, "Pixels cannot be null");

        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be positive");
        }

        if (pixels.length != width * height * 3) {
            throw new IllegalArgumentException(
                    String.format("Invalid pixel array size. Expected %d, got %d",
                            width * height * 3, pixels.length)
            );
        }

        this.width = width;
        this.height = height;
    }

    public Picture(byte[] pixels, int width, int height) {
        this(UUID.randomUUID(), pixels, width, height);
    }

    public Picture(byte[] pixels) {
        this(UUID.randomUUID(), pixels, calculateWidth(pixels), calculateHeight(pixels));
    }

    private static int calculateWidth(byte[] pixels) {
        return (int) Math.sqrt((double) pixels.length / 3);
    }

    private static int calculateHeight(byte[] pixels) {
        int width = calculateWidth(pixels);
        return pixels.length / 3 / width;
    }

    public UUID getId() {
        return id;
    }

    public byte[] getPixels() {
        return pixels.clone(); // Defensive copy
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getPixelCount() {
        return width * height;
    }

    public int getSizeInBytes() {
        return pixels.length;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Picture)) return false;
        Picture picture = (Picture) o;
        return id.equals(picture.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
