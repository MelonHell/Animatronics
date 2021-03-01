package ru.wbjh.playerdummies.animations;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;
import ru.wbjh.playerdummies.camera.Camera;
import ru.wbjh.playerdummies.objects.dummy.Dummy;
import ru.wbjh.playerdummies.skingenerator.SkinLoader;

import java.util.ArrayList;
import java.util.List;

public class PlayerAnimation {

	List<Player> players = new ArrayList<>();
	String animName;
	Animation animation;

	public PlayerAnimation(String animName, Player player) {
		this.animName = animName;
		addPlayer(player);
	}

	void addPlayer(Player player) {
		players.add(player);
	}

	public void stop() {
		animation.stop();
	}

	public void play() {
		Location location = players.get(0).getLocation();
		if (!players.get(0).isOnGround()) {
			World world = players.get(0).getWorld();
			RayTraceResult rtr = world.rayTraceBlocks(players.get(0).getLocation(), new Vector(0, -1, 0), 32);
			if (rtr != null) {
				location = rtr.getHitPosition().toLocation(world);
				location.setYaw(players.get(0).getLocation().getYaw());
				location.setPitch(players.get(0).getLocation().getPitch());
			}
		}
		List<Dummy> dummies = new ArrayList<>();
		for (Player player : players) {
			Dummy dummy = new Dummy(location);
			SkinLoader.loadSkin(dummy, player);
			dummies.add(dummy);
			Camera.CameraData cameraData = Camera.lockCamera(player, location.clone().add(0, 1.5, 0));
			cameraData.setStopOnShift(true);
			cameraData.setRunOnShift(this::stop);
		}
		Dummy[] dummiesArr = dummies.toArray(new Dummy[0]);
		animation = new Animation(animName, dummiesArr, location, Math.toRadians(location.getYaw()));
		animation.setCallback(() -> {
			for (Player player : players) {
				Camera.unlockCamera(player);
			}
			for (Dummy dummy : dummiesArr) {
				dummy.remove();
			}
		});
		animation.play();
	}
}
