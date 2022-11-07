package ru.melonhell.animatronics2.legacy.sounds;

import org.bukkit.Location;

public interface ISoundPlayer {
    void play(Location location, int maxDuration);

    void stop();

    boolean isPlaying();
}
