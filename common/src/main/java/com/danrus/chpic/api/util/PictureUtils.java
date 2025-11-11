package com.danrus.chpic.api.util;

import com.danrus.chpic.api.Picture;
import com.danrus.chpic.api.platform.entity.Player;

import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PictureUtils {

    // Generic метод для конвертации между платформами
    public static <P extends Player> List<P> filterOnlinePlayers(
            Collection<P> players,
            Predicate<P> filter) {
        return players.stream()
                .filter(filter)
                .collect(Collectors.toList());
    }

    // Bounded type parameter для обработки картинок
    public static <T extends Picture> T resize(T picture, int width, int height) {
        // Реализация ресайза с сохранением типа
        return picture;
    }

    // Generic builder pattern
    public static <P extends Player> PictureMessageBuilder<P> message() {
        return new PictureMessageBuilder<>();
    }
}
