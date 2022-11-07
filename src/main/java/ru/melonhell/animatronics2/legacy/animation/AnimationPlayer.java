package ru.melonhell.animatronics2.legacy.animation;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.animatronics2.legacy.animation.reader.AnimReaderFactory;
import ru.melonhell.animatronics2.legacy.animation.reader.IAnimReader;
import ru.melonhell.animatronics2.legacy.data.config.animation.IAnimationData;
import ru.melonhell.animatronics2.legacy.data.config.animation.types.AnimationData;
import ru.melonhell.animatronics2.legacy.data.config.animation.types.SoundData;
import ru.melonhell.animatronics2.legacy.events.AnimationPlayEvent;
import ru.melonhell.animatronics2.legacy.events.AnimationStopEvent;
import ru.melonhell.animatronics2.legacy.models.Model;
import ru.melonhell.animatronics2.legacy.sounds.ISoundPlayer;
import ru.melonhell.animatronics2.legacy.sounds.SoundPlayerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Getter
public class AnimationPlayer {
    private final JavaPlugin javaPlugin;
    private final IAnimationData animationData;

    private final List<AnimPlayer> animPlayers = new ArrayList<>();
    private final List<ISoundPlayer> soundPlayers = new ArrayList<>();
    private final Location location;

    @Setter
    private boolean callEvents = true;
    @Setter
    private Integer customDuration = null;

    @Setter
    private Runnable callback = () -> {
    };

    private boolean isPlaying = false;


    public AnimationPlayer(IAnimationData animationData, List<Model> models, Location location, JavaPlugin javaPlugin, AnimReaderFactory animReaderFactory, SoundPlayerFactory soundPlayerFactory) {
        this.javaPlugin = javaPlugin;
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

        animPlayers.forEach(animPlayer -> animPlayer.play(duration));
        soundPlayers.forEach(soundPlayer -> soundPlayer.play(location, duration));

        if (callEvents)
            Bukkit.getScheduler().runTask(javaPlugin, () -> Bukkit.getPluginManager().callEvent(new AnimationPlayEvent(this)));

        Bukkit.getScheduler().runTaskLaterAsynchronously(javaPlugin, this::stop, duration);
    }

    public void stop() {
        if (!isPlaying) return;

        if (callEvents)
            Bukkit.getScheduler().runTask(javaPlugin, () -> Bukkit.getPluginManager().callEvent(new AnimationStopEvent(this)));

        isPlaying = false;
        animPlayers.forEach(AnimPlayer::stop);
        soundPlayers.forEach(ISoundPlayer::stop);
        Bukkit.getScheduler().runTaskLater(javaPlugin, callback, 1);
    }
}
