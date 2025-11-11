package com.danrus.chpic.client.core;

import com.danrus.chpic.api.ChPicAPI;
import com.danrus.chpic.api.Picture;
import com.danrus.chpic.api.network.PictureTransfer;
import com.danrus.chpic.client.impl.ClientPicture;
import com.danrus.chpic.client.utils.Id;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ClientPictureManager {
    private static ClientPictureManager INSTANCE = new ClientPictureManager();

    private final Map<UUID, ResourceLocation> registeredTextures = new ConcurrentHashMap<>();
    private final Map<UUID, PictureTransfer> activeTransfers = new ConcurrentHashMap<>();

    public static ClientPictureManager getInstance() {
        return INSTANCE;
    }

    private ClientPictureManager() {}

    public ResourceLocation registerPicture(ClientPicture picture) {
        if (registeredTextures.containsKey(picture.getId())) {
            return registeredTextures.get(picture.getId());
        }

        NativeImage image = picture.toNativeImage();
        ResourceLocation id = Id.pic(picture);

        TextureManager textureManager = Minecraft.getInstance().getTextureManager();
        textureManager.register(id, new DynamicTexture(() -> "ChPic_" + picture.getId().toString(), image));

        registeredTextures.put(picture.getId(), id);
        ChPicAPI.getInstance().registerPicture(picture);

        return id;
    }

    public void unregisterPicture(UUID pictureId) {
        ResourceLocation location = registeredTextures.remove(pictureId);
        if (location != null) {
            Minecraft.getInstance().getTextureManager().release(location);
        }
    }

    public void startTransfer(PictureTransfer transfer) {
        activeTransfers.put(transfer.getTransferId(), transfer);
    }

    public void handleChunk(UUID transferId, int chunkIndex, byte[] data) {
        PictureTransfer transfer = activeTransfers.get(transferId);
        if (transfer != null) {
            transfer.addChunk(chunkIndex, data);
            if (transfer.isComplete()) {
                Picture picture = transfer.assemblePicture();
                registerPicture(new ClientPicture(
                        picture.getId(),
                        picture.getPixels(),
                        picture.getWidth(),
                        picture.getHeight()
                ));
                activeTransfers.remove(transferId);
            }
        }
    }

    public boolean hasTexture(UUID pictureId) {
        return registeredTextures.containsKey(pictureId);
    }

    public ResourceLocation getTexture(UUID pictureId) {
        return registeredTextures.get(pictureId);
    }
}
