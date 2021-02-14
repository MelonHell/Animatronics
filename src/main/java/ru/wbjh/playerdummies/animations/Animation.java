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
	Location location;
	double yaw;
	@Setter
	Runnable callback = () -> {};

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
		if (fc.getString("soundType") != null && fc.getString("soundType").equalsIgnoreCase("nbs")) {
			String songFileName = fc.getString("sound");
			Song song = NBSDecoder.parse(new File(Main.getPlugin(Main.class).getDataFolder() + File.separator + path + File.separator + songFileName));
			PositionSongPlayer psp = new PositionSongPlayer(song);
			psp.setTargetLocation(location);
			psp.setDistance(16);
			Bukkit.getOnlinePlayers().forEach(psp::addPlayer);
			psp.setAutoDestroy(true);
			psp.setPlaying(true);
		}
	}

	public void play() {
		try {
			playAudio();
		} catch (Exception e) {
			e.printStackTrace();
		}
		for (AnimationLoader animationLoader : animationLoaders) {
			animationLoader.play(frames, 1, callback);
		}
	}

}
