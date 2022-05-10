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
import ru.melonhell.animatronics.animation.reader.AnimationReaderFactory;
import ru.melonhell.animatronics.animation.reader.IAnimationReader;
import ru.melonhell.animatronics.init.Animatronics;
import ru.melonhell.animatronics.legacy.wbjhlib.ConfigManager;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.spliterash.springspigot.schedule.ScheduleService;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Getter
@Deprecated
public class Animation {

    private final ConfigManager configManager;
    private final ScheduleService scheduleService;
    private final FileConfiguration fc;
    private final String path;
    private final AnimationReaderFactory animationReaderFactory;
    private final JavaPlugin javaPlugin;

    List<AnimationPlayer> animationPlayers = new ArrayList<>();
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

    public Animation(String animName, PlayerModel[] dummies, Location location, double yaw, ConfigManager configManager, ScheduleService scheduleService, AnimationReaderFactory animationReaderFactory, JavaPlugin javaPlugin) {
        this.configManager = configManager;
        this.scheduleService = scheduleService;
        this.path = "animations" + File.separator + animName;
        this.fc = configManager.get(path, "animation");

        this.location = location;
        this.yaw = yaw;
        this.animationReaderFactory = animationReaderFactory;
        this.javaPlugin = javaPlugin;
        frames = fc.getInt("frames");
        cycle = fc.getBoolean("cycle");
        duration = fc.getInt("duration");

        int charsCount = fc.getInt("charsCount");

        String loaderName = fc.getString("animation.loader");
        ConfigurationSection argsSection = fc.getConfigurationSection("animation.args");

        IAnimationReader animationReader = this.animationReaderFactory.getAnimationReader(loaderName, new File(this.javaPlugin.getDataFolder() + File.separator + path), argsSection.getValues(true));
        Bukkit.broadcastMessage("anims: " + animationReader.getAnimationCount() + " dummies: " + dummies.length);
        for (int i = 0; i < Math.min(animationReader.getAnimationCount(), dummies.length); i++) {
            animationPlayers.add(new AnimationPlayer(dummies[i], location, yaw, scheduleService, animationReader, i));
        }


//		String mineimatorFile = fc.getString("mineimator_file");
//		if (mineimatorFile != null) {
//			try {
//				MineImatorAnimationReader mineImatorAnimationReader = new MineImatorAnimationReader(Animatronics.getPlugin(Animatronics.class).getDataFolder().getAbsolutePath() + "/" + path + "/" + mineimatorFile);
//				for (int i = 0; i < charsCount; i++) {
//					animationPlayers.add(new AnimationPlayer(dummies[i], location, yaw, scheduleService, mineImatorAnimationReader, i));
//				}
//			} catch (IOException e) {
//				e.printStackTrace();
//			}
//		} else {
//			List<FileConfiguration> fcList = new ArrayList<>();
//			for (int i = 0; i < charsCount; i++) {
//				String animFcName = fc.getString("animations." + i);
//				FileConfiguration animFc = configManager.get(path, animFcName);
//				fcList.add(animFc);
//			}
//			PlayerDummiesAnimationReader playerDummiesAnimationReader = new PlayerDummiesAnimationReader(fcList);
//			for (int i = 0; i < charsCount; i++) {
//				animationPlayers.add(new AnimationPlayer(dummies[i], location, yaw, scheduleService, playerDummiesAnimationReader, i));
//			}
//		}
    }

    boolean hasNBS() {
        return Animatronics.getPlugin(Animatronics.class).getServer().getPluginManager().getPlugin("NoteBlockAPI") != null;
    }

    void playAudio() {
        String soundType = fc.getString("sound.type");
        if (soundType == null) return;
        if (soundType.equalsIgnoreCase("nbs")) {
            if (!hasNBS()) return;
            PositionSongPlayer positionSongPlayer = (PositionSongPlayer) positionSongPlayerObject;
            if (positionSongPlayer != null) positionSongPlayer.setPlaying(false);
            String songFileName = fc.getString("sound.file");
            Song song = NBSDecoder.parse(new File(Animatronics.getPlugin(Animatronics.class).getDataFolder() + File.separator + path + File.separator + songFileName));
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
            for (AnimationPlayer animationPlayer : animationPlayers) {
                if (cycle) animationPlayer.playCycle(duration, frames, 1);
                else animationPlayer.play(duration, 1);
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
