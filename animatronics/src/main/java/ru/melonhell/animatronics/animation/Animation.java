package ru.melonhell.animatronics.animation;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.animatronics.animation.config.yaml.YamlAnimationInfo;
import ru.melonhell.animatronics.animation.config.yaml.types.AnimationData;
import ru.melonhell.animatronics.animation.config.yaml.types.SoundData;
import ru.melonhell.animatronics.animation.reader.AnimationReaderFactory;
import ru.melonhell.animatronics.animation.reader.IAnimationReader;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.sounds.player.ISoundPlayer;
import ru.melonhell.animatronics.sounds.player.SoundPlayerFactory;
import ru.spliterash.springspigot.schedule.ScheduleService;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Getter
public class Animation {
    private final ScheduleService scheduleService;
    private final YamlAnimationInfo yamlAnimationInfo;

    private final List<AnimationPlayer> animationPlayers = new ArrayList<>();
    private final List<ISoundPlayer> soundPlayers = new ArrayList<>();
    private final Location location;
    @Setter
    private Runnable callback = () -> {
    };

    @Setter
    boolean isPlaying = false;

    public Animation(String animName, PlayerModel[] dummies, Location location, ScheduleService scheduleService, AnimationReaderFactory animationReaderFactory, SoundPlayerFactory soundPlayerFactory, JavaPlugin javaPlugin) {
        this.scheduleService = scheduleService;
        this.location = location;
        this.yamlAnimationInfo = new YamlAnimationInfo(javaPlugin, animName);
        yamlAnimationInfo.load();

        List<AnimationData> animationDataList = new ArrayList<>();
        for (Map.Entry<String, AnimationData> stringAnimationDataEntry : yamlAnimationInfo.getAnimations().entrySet()) {
            animationDataList.add(stringAnimationDataEntry.getValue());
        }

        for (int i = 0; i < Math.min(animationDataList.size(), dummies.length); i++) {
            IAnimationReader animationReader = animationReaderFactory.newAnimationReader(animationDataList.get(i), new File(javaPlugin.getDataFolder(), "animations/" + animName));
            animationPlayers.add(new AnimationPlayer(dummies[i], location, animationReader, scheduleService));
        }

        for (Map.Entry<String, SoundData> stringSoundDataEntry : yamlAnimationInfo.getSounds().entrySet()) {
            soundPlayers.add(soundPlayerFactory.newSoundPlayer(stringSoundDataEntry.getValue(), new File(javaPlugin.getDataFolder(), "animations/" + animName)));
        }
    }

    public void play() {
        setPlaying(true);
        int duration = yamlAnimationInfo.getDuration();

        for (AnimationPlayer animationPlayer : animationPlayers) {
            animationPlayer.play(duration);
        }
        for (ISoundPlayer soundPlayer : soundPlayers) {
            soundPlayer.play(location, duration);
        }

        scheduleService.runSyncTask(() -> {
            if (isPlaying()) {
                setPlaying(false);
                callback.run();
            }
        }, duration);
    }

    public void stop() {
        setPlaying(false);
        for (AnimationPlayer animationPlayer : animationPlayers) {
            animationPlayer.stop();
        }
        for (ISoundPlayer soundPlayer : soundPlayers) {
            soundPlayer.stop();
        }
        callback.run();
    }
}
