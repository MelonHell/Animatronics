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
import ru.melonhell.playerdummies.PlayerDummies;
import ru.melonhell.playerdummies.dummy.Dummy;
import ru.melonhell.playerdummies.funcs.Scheduler;
import ru.wbjh.library.objects.ConfigManager;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Animation {

    private final ConfigManager configManager;
    private final Scheduler scheduler;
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
    PositionSongPlayer psp;

    @Setter
    boolean isPlaying = false;

    public Animation(String animName, Dummy[] dummies, Location location, double yaw, ConfigManager configManager, Scheduler scheduler) {
        this.configManager = configManager;
        this.scheduler = scheduler;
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
                animationLoaders.add(new AnimationLoader(dummies[i], animFc, location, yaw, scheduler));
            }
        }
    }

    void playAudio() {
        String soundType = fc.getString("sound.type");
        if (soundType == null) return;
        if (soundType.equalsIgnoreCase("nbs")) {
            if (psp != null) psp.setPlaying(false);
            String songFileName = fc.getString("sound.file");
            Song song = NBSDecoder.parse(new File(PlayerDummies.getPlugin(PlayerDummies.class).getDataFolder() + File.separator + path + File.separator + songFileName));
            psp = new PositionSongPlayer(song);
            psp.setTargetLocation(location);
            psp.setDistance(16);
            Bukkit.getOnlinePlayers().forEach(psp::addPlayer);
            psp.setAutoDestroy(true);
            if (fc.get("sound.start") != null) psp.setTick((short) fc.getInt("sound.start"));
            psp.setPlaying(true);
        }
        if (soundType.equalsIgnoreCase("sex")) {
            int inFrame = fc.getInt("sound.in_frame");
            int outFrame = fc.getInt("sound.out_frame");

            for (int i = 0; i < duration; i++) {
                int finalI = i % frames;
                if (finalI == inFrame)
                    scheduler.delayed(() -> location.getWorld().playSound(location, Sound.valueOf("ENTITY_SALMON_HURT"), 0.2f, 0.8f), i);
                if (finalI == outFrame)
                    scheduler.delayed(() -> location.getWorld().playSound(location, Sound.valueOf("ENTITY_SLIME_HURT_SMALL"), 0.2f, 0.8f), i);
            }
        }
    }

    void stopAudio() {
        if (psp != null) psp.setPlaying(false);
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
        scheduler.delayed(() -> {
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
