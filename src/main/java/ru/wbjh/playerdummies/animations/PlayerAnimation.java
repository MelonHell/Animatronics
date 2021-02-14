package ru.wbjh.playerdummies.animations;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ru.wbjh.playerdummies.camera.Camera;
import ru.wbjh.playerdummies.objects.dummy.Dummy;
import ru.wbjh.playerdummies.skingenerator.SkinLoader;

import java.util.ArrayList;
import java.util.List;

public class PlayerAnimation {

	List<Player> players = new ArrayList<>();
	String animName;

	public PlayerAnimation(String animName, Player player) {
		this.animName = animName;
		addPlayer(player);
	}

	void addPlayer(Player player) {
		players.add(player);
	}

	public void play() {
		Location location = players.get(0).getLocation();
		List<Dummy> dummies = new ArrayList<>();
		for (Player player : players) {
			Dummy dummy = new Dummy(location);
			SkinLoader.loadSkin(dummy, player);
			dummies.add(dummy);
			Camera.lockCamera(player, location.clone().add(0, 1.5, 0));
		}
		Dummy[] dummiesArr = dummies.toArray(new Dummy[0]);
		Animation animation = new Animation(animName, dummiesArr, location, Math.toRadians(location.getYaw()));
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
