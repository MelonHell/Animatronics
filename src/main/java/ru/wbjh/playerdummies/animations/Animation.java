package ru.wbjh.playerdummies.animations;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.objects.dummy.Dummy;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Animation {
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
		String path = "animations" + File.separator + animName;
		FileConfiguration fc = Main.configManager.get(path, "anim");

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

	public void play() {
		for (AnimationLoader animationLoader : animationLoaders) {
			animationLoader.play(frames, 1, callback);
		}
	}

}
