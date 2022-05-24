package ru.melonhell.animatronics.sounds.player;

import org.bukkit.Location;

public interface ISoundPlayer {
    void play(Location location, int maxDuration);

    void stop();

    boolean isPlaying();
}
