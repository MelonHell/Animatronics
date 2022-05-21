package ru.melonhell.animatronics.legacy.animations;

import com.xxmicloxx.NoteBlockAPI.model.Song;
import com.xxmicloxx.NoteBlockAPI.songplayer.PositionSongPlayer;
import com.xxmicloxx.NoteBlockAPI.utils.NBSDecoder;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.animatronics.animation.AnimationPlayer;
import ru.melonhell.animatronics.animation.config.yaml.YamlAnimationInfo;
import ru.melonhell.animatronics.animation.config.yaml.types.AnimationData;
import ru.melonhell.animatronics.animation.config.yaml.types.SoundData;
import ru.melonhell.animatronics.animation.reader.AnimationReaderFactory;
import ru.melonhell.animatronics.animation.reader.IAnimationReader;
import ru.melonhell.animatronics.legacy.wbjhlib.ConfigManager;
import ru.melonhell.animatronics.models.player.PlayerModel;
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
    private final JavaPlugin javaPlugin;
    private final YamlAnimationInfo yamlAnimationInfo;

    private final List<AnimationPlayer> animationPlayers = new ArrayList<>();
    private final Location location;
    double yaw;
    @Setter
    private Runnable callback = () -> {
    };
    private Object positionSongPlayerObject;

    @Setter
    boolean isPlaying = false;

    public Animation(String animName, PlayerModel[] dummies, Location location, ConfigManager configManager, ScheduleService scheduleService, AnimationReaderFactory animationReaderFactory, JavaPlugin javaPlugin) {
        this.configManager = configManager;
        this.scheduleService = scheduleService;
        this.javaPlugin = javaPlugin;
        this.animationReaderFactory = animationReaderFactory;
        this.location = location;
        this.path = "animations" + File.separator + animName;

        this.yamlAnimationInfo = new YamlAnimationInfo(javaPlugin, animName);
        yamlAnimationInfo.load();

        List<AnimationData> animationDataList = new ArrayList<>();
        for (Map.Entry<String, AnimationData> stringAnimationDataEntry : yamlAnimationInfo.getAnimations().entrySet()) {
            animationDataList.add(stringAnimationDataEntry.getValue());
        }

        for (int i = 0; i < Math.min(animationDataList.size(), dummies.length); i++) {
            IAnimationReader animationReader = animationReaderFactory.getAnimationReader(animationDataList.get(i), new File(javaPlugin.getDataFolder(), path));
            animationPlayers.add(new AnimationPlayer(dummies[i], location, animationReader, scheduleService));
        }
    }

    private boolean hasNBS() {
        return javaPlugin.getServer().getPluginManager().getPlugin("NoteBlockAPI") != null;
    }

    private void playAudio() {
        SoundData soundData = yamlAnimationInfo.getSounds().get("main");
        String soundType = soundData.getType();
        if (soundType == null) return;
        if (soundType.equalsIgnoreCase("nbs")) {
            if (!hasNBS()) return;
            PositionSongPlayer positionSongPlayer = (PositionSongPlayer) positionSongPlayerObject;
            if (positionSongPlayer != null) positionSongPlayer.setPlaying(false);
            String songFileName = (String) soundData.getArgs().get("file");
            Song song = NBSDecoder.parse(new File(javaPlugin.getDataFolder() + File.separator + path + File.separator + songFileName));
            positionSongPlayer = new PositionSongPlayer(song);
            positionSongPlayerObject = positionSongPlayer;
            positionSongPlayer.setTargetLocation(location);
            positionSongPlayer.setDistance(16);
            Bukkit.getOnlinePlayers().forEach(positionSongPlayer::addPlayer);
            positionSongPlayer.setAutoDestroy(true);
            if (soundData.getArgs().get("start") != null) positionSongPlayer.setTick((short) (int) soundData.getArgs().get("start"));
            positionSongPlayer.setPlaying(true);
        } else if (soundType.equalsIgnoreCase("sex")) {
            int inFrame = (int) soundData.getArgs().get("in_frame");
            int outFrame = (int) soundData.getArgs().get("out_frame");
            int frames = (int) soundData.getArgs().get("frames");

            for (int i = 0; i < yamlAnimationInfo.getDuration(); i++) {
                int finalI = i % frames;
                if (finalI == inFrame)
                    scheduleService.runSyncTask(() -> location.getWorld().playSound(location, Sound.valueOf("ENTITY_SALMON_HURT"), 0.2f, 0.8f), i);
                if (finalI == outFrame)
                    scheduleService.runSyncTask(() -> location.getWorld().playSound(location, Sound.valueOf("ENTITY_SLIME_HURT_SMALL"), 0.2f, 0.8f), i);
            }
        }
    }

    private void stopAudio() {
        if (positionSongPlayerObject != null) {
            if (!hasNBS()) return;
            PositionSongPlayer positionSongPlayer = (PositionSongPlayer) positionSongPlayerObject;
            positionSongPlayer.setPlaying(false);
            positionSongPlayerObject = null;
        }
    }

    public void play() {
        setPlaying(true);
        int duration = yamlAnimationInfo.getDuration();
        if (isPlaying()) {
            playAudio();
            for (AnimationPlayer animationPlayer : animationPlayers) {
                animationPlayer.play(duration);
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
        for (AnimationPlayer animationPlayer : animationPlayers) {
            animationPlayer.stop();
        }
        stopAudio();
        callback.run();
    }
}
