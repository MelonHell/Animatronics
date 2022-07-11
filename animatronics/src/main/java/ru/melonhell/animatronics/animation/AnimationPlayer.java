package ru.melonhell.animatronics.animation;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.animatronics.animation.reader.AnimReaderFactory;
import ru.melonhell.animatronics.animation.reader.IAnimReader;
import ru.melonhell.animatronics.data.config.animation.IAnimationData;
import ru.melonhell.animatronics.data.config.animation.types.AnimationData;
import ru.melonhell.animatronics.data.config.animation.types.SoundData;
import ru.melonhell.animatronics.models.Model;
import ru.melonhell.animatronics.sounds.ISoundPlayer;
import ru.melonhell.animatronics.sounds.SoundPlayerFactory;
import ru.spliterash.springspigot.schedule.ScheduleService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Getter
public class AnimationPlayer {
    private final ScheduleService scheduleService;
    private final IAnimationData animationData;

    private final List<AnimPlayer> animPlayers = new ArrayList<>();
    private final List<ISoundPlayer> soundPlayers = new ArrayList<>();
    private final Location location;

    @Setter
    private Integer customDuration = null;

    @Setter
    private Runnable callback = () -> {
    };

    private boolean isPlaying = false;

    public AnimationPlayer(IAnimationData animationData, List<Model> models, Location location, ScheduleService scheduleService, AnimReaderFactory animReaderFactory, SoundPlayerFactory soundPlayerFactory, JavaPlugin javaPlugin) {
        this.scheduleService = scheduleService;
        this.location = location;
        this.animationData = animationData;

        List<AnimationData> animationDataList = new ArrayList<>();
        for (Map.Entry<String, AnimationData> stringAnimationDataEntry : animationData.getAnimations().entrySet()) {
            animationDataList.add(stringAnimationDataEntry.getValue());
        }

        for (int i = 0; i < Math.min(animationDataList.size(), models.size()); i++) {
            IAnimReader animationReader = animReaderFactory.newAnimationReader(animationDataList.get(i), animationData.getDirectory());
            animPlayers.add(new AnimPlayer(models.get(i), location, animationReader, javaPlugin));
        }

        for (Map.Entry<String, SoundData> stringSoundDataEntry : animationData.getSounds().entrySet()) {
            soundPlayers.add(soundPlayerFactory.newSoundPlayer(stringSoundDataEntry.getValue(), animationData.getDirectory()));
        }
    }

    public void play() {
        int duration = customDuration != null ? customDuration : animationData.getDuration();
        isPlaying = true;

        for (AnimPlayer animPlayer : animPlayers) {
            animPlayer.play(duration);
        }
        for (ISoundPlayer soundPlayer : soundPlayers) {
            soundPlayer.play(location, duration);
        }

        scheduleService.runSyncTask(() -> {
            if (isPlaying()) {
                isPlaying = false;
                callback.run();
            }
        }, duration + 1);
    }

    public void stop() {
        isPlaying = false;
        for (AnimPlayer animPlayer : animPlayers) {
            animPlayer.stop();
        }
        for (ISoundPlayer soundPlayer : soundPlayers) {
            soundPlayer.stop();
        }
        callback.run();
    }
}
