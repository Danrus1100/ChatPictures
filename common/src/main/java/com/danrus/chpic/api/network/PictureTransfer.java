package com.danrus.chpic.api.network;

import com.danrus.chpic.api.Picture;

import java.util.*;

public class PictureTransfer {
    private static final int CHUNK_SIZE = 32768; // 32KB chunks

    private final UUID transferId;
    private final UUID pictureId;
    private final List<byte[]> chunks;
    private final int totalChunks;
    private final Set<Integer> receivedChunks;

    public PictureTransfer(Picture picture) {
        this.transferId = UUID.randomUUID();
        this.pictureId = picture.getId();
        this.chunks = splitIntoChunks(picture.getPixels());
        this.totalChunks = chunks.size();
        this.receivedChunks = new HashSet<>();
    }

    private List<byte[]> splitIntoChunks(byte[] data) {
        List<byte[]> result = new ArrayList<>();
        for (int i = 0; i < data.length; i += CHUNK_SIZE) {
            int length = Math.min(CHUNK_SIZE, data.length - i);
            byte[] chunk = new byte[length];
            System.arraycopy(data, i, chunk, 0, length);
            result.add(chunk);
        }
        return result;
    }

    public byte[] getChunk(int index) {
        return chunks.get(index);
    }

    public boolean isComplete() {
        return receivedChunks.size() == totalChunks;
    }

    public void markReceived(int chunkIndex) {
        receivedChunks.add(chunkIndex);
    }

    public UUID getTransferId() {
        return transferId;
    }

    public void addChunk(int chunkIndex, byte[] data) {
        if (chunkIndex >= 0 && chunkIndex < totalChunks) {
            chunks.set(chunkIndex, data);
            markReceived(chunkIndex);
        }
    }

    public Picture assemblePicture() {
        int totalSize = chunks.stream().mapToInt(chunk -> chunk.length).sum();
        byte[] pixels = new byte[totalSize];
        int offset = 0;
        for (byte[] chunk : chunks) {
            System.arraycopy(chunk, 0, pixels, offset, chunk.length);
            offset += chunk.length;
        }
        return new Picture(pictureId, pixels, 0, 0);
    }
}
