package ru.melonhell.playerdummies.animations;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import ru.melonhell.playerdummies.dummy.Dummy;
import ru.melonhell.playerdummies.funcs.RayTrace;
import ru.melonhell.playerdummies.funcs.Scheduler;
import ru.melonhell.playerdummies.skins.SkinLoader;
import ru.wbjh.library.objects.ConfigManager;
import ru.melonhell.playerdummies.camera.Camera;
import ru.melonhell.playerdummies.camera.CameraManager;

import java.util.ArrayList;
import java.util.List;

public class PlayerAnimation {

	private final String animName;
	private final SkinLoader skinLoader;
	private final CameraManager cameraManager;
	private final ConfigManager configManager;
	private final Scheduler scheduler;
	List<Player> players = new ArrayList<>();
	Animation animation;

	public PlayerAnimation(String animName, Player player, SkinLoader skinLoader, CameraManager cameraManager, ConfigManager configManager, Scheduler scheduler) {
		this.animName = animName;
		this.skinLoader = skinLoader;
		this.cameraManager = cameraManager;
		this.configManager = configManager;
		this.scheduler = scheduler;
		addPlayer(player);
	}

	public void addPlayer(Player player) {
		players.add(player);
	}

	public void stop() {
		animation.stop();
	}

	public void play() {
		Location location = players.get(0).getLocation();
		if (!players.get(0).isOnGround()) {
			Double radius = RayTrace.worldRayTraceBlocks(players.get(0).getLocation(), new Vector(0, -1, 0), 32);
			if (radius != null) {
				location = RayTrace.getPosition(players.get(0).getLocation(), new Vector(0, -1, 0), radius);
				location.setYaw(players.get(0).getLocation().getYaw());
				location.setPitch(players.get(0).getLocation().getPitch());
			}
		}
		List<Dummy> dummies = new ArrayList<>();
		for (Player player : players) {
			Dummy dummy = new Dummy(location);
			skinLoader.loadSkin(dummy, player);
			dummies.add(dummy);
			Camera camera = cameraManager.lock(player, location.clone().add(0, 1.5, 0));
			camera.setStopOnShift(true);
			camera.setRunOnShift(this::stop);
		}
		Dummy[] dummiesArr = dummies.toArray(new Dummy[0]);
		animation = new Animation(animName, dummiesArr, location, Math.toRadians(location.getYaw()), configManager, scheduler);
		animation.setCallback(() -> {
			for (Player player : players) {
				cameraManager.unlock(player);
			}
			for (Dummy dummy : dummiesArr) {
				dummy.remove();
			}
		});
		animation.play();
	}
}
