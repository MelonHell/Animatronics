package ru.wbjh.playerdummies.animations;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.funcs.Scheduler;
import ru.wbjh.playerdummies.objects.dummy.Dummy;
import ru.wbjh.playerdummies.skingenerator.SkinLoader;

public class Test {
	public static Dummy testDummy;
	public static AnimationLoader anim;

	public static void test123() {
		World world = Bukkit.getWorld("world_spawn");
		Location location = new Location(world, 8.0, 74.0, 0.0);
		testDummy = new Dummy(location);
		//testDummy.setSkin("striptizersha_hd");
		SkinLoader.loadSkin(testDummy, "f91af259ab6379ae152eac7c4960e9222b70bd296e7250d1daaa683258b6ad10");
		FileConfiguration fc = Main.configManager.get(null, "testanim_mi");
		anim = new AnimationLoader(testDummy, fc, location, 0);
		testRun(150, 1, testDummy::remove);
		//anim.testRun2(1000, 2, testDummy::remove);
	}

	public static void testRun2(int frames, int speed, Runnable runnable) {
		for (int i = 0; i < frames; i+=speed) {
			Scheduler.delayed(() -> {
				FileConfiguration fc = Main.configManager.get(null, "debug");
				anim.setFc(fc);
				anim.loadFrame(0);
			}, i * speed);
		}
	}

	public static void testRun(int frames, int speed, Runnable runnable) {
		for (int i = 0; i < frames; i+=speed) {
			int finalI = i;
			Scheduler.delayed(() -> {
				anim.loadFrame(finalI);
				Bukkit.getLogger().info("frame: " + finalI);
			}, i * speed);
		}
		Scheduler.delayed(runnable, frames * speed);
	}
}
