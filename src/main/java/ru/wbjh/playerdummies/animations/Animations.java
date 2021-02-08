package ru.wbjh.playerdummies.animations;

import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.objects.dummy.Dummy;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@Deprecated
public class Animations {

	Executor requestExecutor;

	public Animations() {
		this.requestExecutor = Executors.newSingleThreadExecutor();
	}
	static Main plugin = Main.getPlugin(Main.class);


	public void runAnimation(FileConfiguration fileConfiguration, int id, Dummy dummy, double rot, int repeats, Runnable callback) {

		requestExecutor.execute(() -> {
			try {
				Location location = dummy.getLocation();
				List <Integer> poseIdsList = fileConfiguration.getIntegerList("animations." + id + ".poses");
				List <Integer> delaysList =  fileConfiguration.getIntegerList("animations." + id + ".delays");
				int posesCount = poseIdsList.size();
				Pose[] pose = new Pose[posesCount+1];
				for (int i = 0; i < posesCount; i++) {
					pose[i] = new Pose(fileConfiguration, poseIdsList.get(i));
				}
				pose[posesCount] = new Pose(fileConfiguration, poseIdsList.get(0));
				Thread.sleep(1000);
				int fps = 10;
				for (int i = 0; i < repeats; i++) {
					for (int j = 0; j < posesCount; j++) {
						int delay = delaysList.get(j);
						int frames = (int)Math.round(fps*delay/1000.0);
						for (int k = 0; k < frames; k++) {
							for (Player p : plugin.getServer().getOnlinePlayers()) {
								if (j == 0 & k == 2) p.playSound(location, Sound.ENTITY_SLIME_HURT_SMALL, 0.2f, 0.8f);
								if (j == 1 & k == 2) p.playSound(location, Sound.ENTITY_SALMON_HURT, 0.2f, 0.8f);
							}
							dummy.loadPose(new Pose(pose[j], pose[j+1], (k / (double)frames)), location, rot);
							Thread.sleep(delay / frames);
						}
					}
				}
				callback.run();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		});
	}
}
