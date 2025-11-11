package com.danrus.chpic.client.utils;

import com.danrus.chpic.api.Picture;
import net.minecraft.resources.ResourceLocation;

import java.util.UUID;

public class Id {
    public static ResourceLocation v(String path) {
        return ResourceLocation.withDefaultNamespace(path);
    }

    public static ResourceLocation cp(String path) {
        return ResourceLocation.fromNamespaceAndPath("assets/chpic", path);
    }

    public static ResourceLocation pic(Picture picture) {
        return pic(picture.getId());
    }

    public static ResourceLocation pic(UUID id) {
        return cp("pictures/" + id.toString());
    }
}
