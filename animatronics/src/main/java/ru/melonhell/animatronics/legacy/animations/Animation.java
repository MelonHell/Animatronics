package ru.melonhell.animatronics.legacy.animations;

import com.xxmicloxx.NoteBlockAPI.model.Song;
import com.xxmicloxx.NoteBlockAPI.songplayer.PositionSongPlayer;
import com.xxmicloxx.NoteBlockAPI.utils.NBSDecoder;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.animatronics.animation.AnimationPlayer;
import ru.melonhell.animatronics.animation.config.yaml.YamlAnimationInfo;
import ru.melonhell.animatronics.animation.config.yaml.types.AnimationData;
import ru.melonhell.animatronics.animation.config.yaml.types.SoundData;
import ru.melonhell.animatronics.animation.reader.AnimationReaderFactory;
import ru.melonhell.animatronics.animation.reader.IAnimationReader;
import ru.melonhell.animatronics.legacy.wbjhlib.ConfigManager;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.sounds.player.ISoundPlayer;
import ru.melonhell.animatronics.sounds.player.SoundPlayerFactory;
import ru.spliterash.springspigot.schedule.ScheduleService;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Getter
@Deprecated
public class Animation {

    private final ConfigManager configManager;
    private final ScheduleService scheduleService;
    private final String path;
    private final AnimationReaderFactory animationReaderFactory;
    private final SoundPlayerFactory soundPlayerFactory;
    private final JavaPlugin javaPlugin;
    private final YamlAnimationInfo yamlAnimationInfo;

    private final List<AnimationPlayer> animationPlayers = new ArrayList<>();
    private final List<ISoundPlayer> soundPlayers = new ArrayList<>();
    private final Location location;
    double yaw;
    @Setter
    private Runnable callback = () -> {
    };

    @Setter
    boolean isPlaying = false;

    public Animation(String animName, PlayerModel[] dummies, Location location, ConfigManager configManager, ScheduleService scheduleService, AnimationReaderFactory animationReaderFactory, SoundPlayerFactory soundPlayerFactory, JavaPlugin javaPlugin) {
        this.configManager = configManager;
        this.scheduleService = scheduleService;
        this.javaPlugin = javaPlugin;
        this.animationReaderFactory = animationReaderFactory;
        this.soundPlayerFactory = soundPlayerFactory;
        this.location = location;
        this.path = "animations" + File.separator + animName;

        this.yamlAnimationInfo = new YamlAnimationInfo(javaPlugin, animName);
        yamlAnimationInfo.load();

        List<AnimationData> animationDataList = new ArrayList<>();
        for (Map.Entry<String, AnimationData> stringAnimationDataEntry : yamlAnimationInfo.getAnimations().entrySet()) {
            animationDataList.add(stringAnimationDataEntry.getValue());
        }

        for (int i = 0; i < Math.min(animationDataList.size(), dummies.length); i++) {
            IAnimationReader animationReader = animationReaderFactory.newAnimationReader(animationDataList.get(i), new File(javaPlugin.getDataFolder(), path));
            animationPlayers.add(new AnimationPlayer(dummies[i], location, animationReader, scheduleService));
        }

        for (Map.Entry<String, SoundData> stringSoundDataEntry : yamlAnimationInfo.getSounds().entrySet()) {
            soundPlayers.add(soundPlayerFactory.newSoundPlayer(stringSoundDataEntry.getValue(), new File(javaPlugin.getDataFolder(), path)));
        }
    }

    private boolean hasNBS() {
        return javaPlugin.getServer().getPluginManager().getPlugin("NoteBlockAPI") != null;
    }

    private void playAudio() {
        for (ISoundPlayer soundPlayer : soundPlayers) {
            soundPlayer.play(location);
        }
    }

    private void stopAudio() {
        for (ISoundPlayer soundPlayer : soundPlayers) {
            soundPlayer.stop();
        }
    }

    public void play() {
        setPlaying(true);
        int duration = yamlAnimationInfo.getDuration();

        for (AnimationPlayer animationPlayer : animationPlayers) {
            animationPlayer.play(duration);
        }
        playAudio();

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
        for (AnimationPlayer animationPlayer : animationPlayers) {
            animationPlayer.stop();
        }
        stopAudio();
        callback.run();
    }
}
