package ru.melonhell.playerdummies.animations;

import com.xxmicloxx.NoteBlockAPI.model.Song;
import com.xxmicloxx.NoteBlockAPI.songplayer.PositionSongPlayer;
import com.xxmicloxx.NoteBlockAPI.utils.NBSDecoder;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import ru.melonhell.playerdummies.init.PlayerDummies;
import ru.melonhell.playerdummies.legacy.wbjhlib.ConfigManager;
import ru.melonhell.playerdummies.models.player.Dummy;
import ru.spliterash.springspigot.schedule.ScheduleService;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Animation {

    private final ConfigManager configManager;
    private final ScheduleService scheduleService;
    FileConfiguration fc;
    String path;

    List<AnimationLoader> animationLoaders = new ArrayList<>();
    int frames;
    boolean cycle;
    int duration;
    Location location;
    double yaw;
    @Setter
    Runnable callback = () -> {
    };
    Object positionSongPlayerObject;

    @Setter
    boolean isPlaying = false;

    public Animation(String animName, Dummy[] dummies, Location location, double yaw, ConfigManager configManager, ScheduleService scheduleService) {
        this.configManager = configManager;
        this.scheduleService = scheduleService;
        load(animName, dummies, location, yaw);
    }

    void load(String animName, Dummy[] dummies, Location location, double yaw) {
        path = "animations" + File.separator + animName;
        fc = configManager.get(path, "anim");

        this.location = location;
        this.yaw = yaw;
        frames = fc.getInt("frames");
        cycle = fc.getBoolean("cycle");
        duration = fc.getInt("duration");

        int charsCount = fc.getInt("charsCount");
        for (int i = 0; i < charsCount; i++) {
            if (i < dummies.length) {
                String animFcName = fc.getString("animations." + i);
                FileConfiguration animFc = configManager.get(path, animFcName);
                animationLoaders.add(new AnimationLoader(dummies[i], animFc, location, yaw, scheduleService));
            }
        }
    }

    boolean hasNBS() {
        return PlayerDummies.getPlugin(PlayerDummies.class).getServer().getPluginManager().getPlugin("NoteBlockAPI") != null;
    }

    void playAudio() {
        String soundType = fc.getString("sound.type");
        if (soundType == null) return;
        if (soundType.equalsIgnoreCase("nbs")) {
            if (!hasNBS()) return;
            PositionSongPlayer positionSongPlayer = (PositionSongPlayer) positionSongPlayerObject;
            if (positionSongPlayer != null) positionSongPlayer.setPlaying(false);
            String songFileName = fc.getString("sound.file");
            Song song = NBSDecoder.parse(new File(PlayerDummies.getPlugin(PlayerDummies.class).getDataFolder() + File.separator + path + File.separator + songFileName));
            positionSongPlayer = new PositionSongPlayer(song);
            positionSongPlayerObject = positionSongPlayer;
            positionSongPlayer.setTargetLocation(location);
            positionSongPlayer.setDistance(16);
            Bukkit.getOnlinePlayers().forEach(positionSongPlayer::addPlayer);
            positionSongPlayer.setAutoDestroy(true);
            if (fc.get("sound.start") != null) positionSongPlayer.setTick((short) fc.getInt("sound.start"));
            positionSongPlayer.setPlaying(true);
        } else if (soundType.equalsIgnoreCase("sex")) {
            int inFrame = fc.getInt("sound.in_frame");
            int outFrame = fc.getInt("sound.out_frame");

            for (int i = 0; i < duration; i++) {
                int finalI = i % frames;
                if (finalI == inFrame)
                    scheduleService.runSyncTask(() -> location.getWorld().playSound(location, Sound.valueOf("ENTITY_SALMON_HURT"), 0.2f, 0.8f), i);
                if (finalI == outFrame)
                    scheduleService.runSyncTask(() -> location.getWorld().playSound(location, Sound.valueOf("ENTITY_SLIME_HURT_SMALL"), 0.2f, 0.8f), i);
            }
        }
    }

    void stopAudio() {
        if (positionSongPlayerObject != null) {
            if (!hasNBS()) return;
            PositionSongPlayer positionSongPlayer = (PositionSongPlayer) positionSongPlayerObject;
            positionSongPlayer.setPlaying(false);
            positionSongPlayerObject = null;
        }
    }

    public void play() {
        setPlaying(true);
        if (isPlaying()) {
            playAudio();
            for (AnimationLoader animationLoader : animationLoaders) {
                if (cycle) animationLoader.playCycle(duration, frames, 1);
                else animationLoader.play(duration, 1);
            }
        }
        scheduleService.runSyncTask(() -> {
            if (isPlaying()) {
                setPlaying(false);
                stopAudio();
                callback.run();
            }
        }, duration);
    }

    public void stop() {
        setPlaying(false);
        for (AnimationLoader animationLoader : animationLoaders) {
            animationLoader.stop();
        }
        stopAudio();
        callback.run();
    }
}
