package ru.melonhell.animatronics2.legacy.sounds;

import com.xxmicloxx.NoteBlockAPI.model.Song;
import com.xxmicloxx.NoteBlockAPI.songplayer.PositionSongPlayer;
import com.xxmicloxx.NoteBlockAPI.utils.NBSDecoder;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import ru.spliterash.springspigot.schedule.ScheduleService;

import java.io.File;

@RequiredArgsConstructor
public class NbsSoundPlayer implements ISoundPlayer {
    private final short start;
    private final File file;
    private final ScheduleService scheduleService;

    private PositionSongPlayer positionSongPlayer;
    @Override
    public void play(Location location, int maxDuration) {
        stop();
        Song song = NBSDecoder.parse(file);
        positionSongPlayer = new PositionSongPlayer(song);
        positionSongPlayer.setTargetLocation(location);
        positionSongPlayer.setDistance(16);
        Bukkit.getOnlinePlayers().forEach(positionSongPlayer::addPlayer);
        positionSongPlayer.setAutoDestroy(true);
        positionSongPlayer.setTick(start);
        positionSongPlayer.setPlaying(true);
        if (maxDuration != 0) scheduleService.runSyncTask(this::stop, maxDuration);

    }

    @Override
    public void stop() {
        if (positionSongPlayer != null) positionSongPlayer.setPlaying(false);
        positionSongPlayer = null;
    }

    @Override
    public boolean isPlaying() {
        return positionSongPlayer != null;
    }
}
