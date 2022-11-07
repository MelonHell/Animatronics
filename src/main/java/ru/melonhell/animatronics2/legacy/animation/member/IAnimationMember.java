package ru.melonhell.animatronics2.legacy.animation.member;

import org.bukkit.Location;

public interface IAnimationMember {
    default boolean canStart() {
        return true;
    }

    default void onStart(Location location) {
    }

    default void onStop() {
    }

    String getName();
}
