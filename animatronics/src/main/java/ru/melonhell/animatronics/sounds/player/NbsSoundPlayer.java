package ru.melonhell.animatronics.sounds.player;

import com.xxmicloxx.NoteBlockAPI.model.Song;
import com.xxmicloxx.NoteBlockAPI.songplayer.PositionSongPlayer;
import com.xxmicloxx.NoteBlockAPI.utils.NBSDecoder;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.Location;

import java.io.File;

@RequiredArgsConstructor
public class NbsSoundPlayer implements ISoundPlayer {
    private final short start;
    private final File file;

    private PositionSongPlayer positionSongPlayer;
    @Override
    public void play(Location location) {
        stop();
        Song song = NBSDecoder.parse(file);
        positionSongPlayer = new PositionSongPlayer(song);
        positionSongPlayer.setTargetLocation(location);
        positionSongPlayer.setDistance(16);
        Bukkit.getOnlinePlayers().forEach(positionSongPlayer::addPlayer);
        positionSongPlayer.setAutoDestroy(true);
        positionSongPlayer.setTick(start);
        positionSongPlayer.setPlaying(true);
    }

    @Override
    public void stop() {
        if (positionSongPlayer != null) positionSongPlayer.setPlaying(false);
        positionSongPlayer = null;
    }
}
