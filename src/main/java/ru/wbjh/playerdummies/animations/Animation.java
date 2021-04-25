package ru.wbjh.playerdummies.animations;

import com.xxmicloxx.NoteBlockAPI.model.Song;
import com.xxmicloxx.NoteBlockAPI.songplayer.PositionSongPlayer;
import com.xxmicloxx.NoteBlockAPI.utils.NBSDecoder;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.funcs.Scheduler;
import ru.wbjh.playerdummies.objects.dummy.Dummy;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Animation {
	FileConfiguration fc;
	String path;

	List<AnimationLoader> animationLoaders = new ArrayList<>();
	int frames;
	boolean cycle;
	int times;
	int duration;
	Location location;
	double yaw;
	@Setter
	Runnable callback = () -> {
	};
	PositionSongPlayer psp;

	@Setter
	boolean isPlaying = false;

	public Animation(String animName, Dummy[] dummies, Location location, double yaw) {
		load(animName, dummies, location, yaw);
	}

	void load(String animName, Dummy[] dummies, Location location, double yaw) {
		path = "animations" + File.separator + animName;
		fc = Main.configManager.get(path, "anim");

		this.location = location;
		this.yaw = yaw;
		frames = fc.getInt("frames");
		cycle = fc.getBoolean("cycle");
		times = fc.getInt("times");
		duration = fc.getInt("duration");

		int charsCount = fc.getInt("charsCount");
		for (int i = 0; i < charsCount; i++) {
			if (i < dummies.length) {
				String animFcName = fc.getString("animations." + i);
				FileConfiguration animFc = Main.configManager.get(path, animFcName);
				animationLoaders.add(new AnimationLoader(dummies[i], animFc, location, yaw));
			}
		}
	}

	void playAudio() {
		if (fc.getString("sound.type") != null && fc.getString("sound.type").equalsIgnoreCase("nbs")) {
			if (psp != null) psp.setPlaying(false);
			String songFileName = fc.getString("sound.file");
			Song song = NBSDecoder.parse(new File(Main.getPlugin(Main.class).getDataFolder() + File.separator + path + File.separator + songFileName));
			psp = new PositionSongPlayer(song);
			psp.setTargetLocation(location);
			psp.setDistance(16);
			Bukkit.getOnlinePlayers().forEach(psp::addPlayer);
			psp.setAutoDestroy(true);
			if (fc.get("sound.start") != null) psp.setTick((short) fc.getInt("sound.start"));
			psp.setPlaying(true);
		}
	}

	void stopAudio() {
		if (psp != null) psp.setPlaying(false);
	}

	public void play() {
		setPlaying(true);
		for (int i = 0; i < times; i++) {
			Scheduler.delayed(() -> {
				if (isPlaying()) {
					playAudio();
					for (AnimationLoader animationLoader : animationLoaders) {
						if (cycle) animationLoader.playCycle(duration, frames, 1);
						else animationLoader.play(duration, 1);
					}
				}
			}, i * duration);
		}
		Scheduler.delayed(() -> {
			if (isPlaying()) {
				setPlaying(false);
				stopAudio();
				callback.run();
			}
		}, duration * times);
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
