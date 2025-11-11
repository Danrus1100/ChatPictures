package com.danrus.chpic.api.config;

public class ChPicConfig {
    private int networkPort = 24455;
    private String bindAddress = "0.0.0.0";
    private int maxPictureSize = 1024 * 1024 * 5; // 5MB
    private int maxWidth = 2048;
    private int maxHeight = 2048;
    private boolean compressionEnabled = true;
    private CompressionType compressionType = CompressionType.PNG;
    private int transferTimeout = 30000; // 30 seconds

    public static class Builder {
        private ChPicConfig config = new ChPicConfig();

        public Builder port(int port) {
            config.networkPort = port;
            return this;
        }

        public Builder bindAddress(String address) {
            config.bindAddress = address;
            return this;
        }

        public Builder maxPictureSize(int size) {
            config.maxPictureSize = size;
            return this;
        }

        public Builder maxDimensions(int width, int height) {
            config.maxWidth = width;
            config.maxHeight = height;
            return this;
        }

        public Builder compression(boolean enabled, CompressionType type) {
            config.compressionEnabled = enabled;
            config.compressionType = type;
            return this;
        }

        public ChPicConfig build() {
            return config;
        }
    }

    public enum CompressionType {
        NONE, PNG, JPEG
    }
}