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
	List<AnimationMember> members = new ArrayList<>();
	Animation animation;

	public PlayerAnimation(String animName, SkinLoader skinLoader, CameraManager cameraManager, ConfigManager configManager, Scheduler scheduler) {
		this.animName = animName;
		this.skinLoader = skinLoader;
		this.cameraManager = cameraManager;
		this.configManager = configManager;
		this.scheduler = scheduler;
	}

	public void addPlayer(Player player) {
		members.add(new AnimationMember(player));
	}
	public void addBot(String skin, Location location) {
		members.add(new AnimationMember(skin, location));
	}

	public void stop() {
		animation.stop();
	}

	public void play() {
		Location location = members.get(0).getLocation();
		if (!members.get(0).isOnGround()) {
			Double radius = RayTrace.worldRayTraceBlocks(members.get(0).getLocation(), new Vector(0, -1, 0), 32);
			if (radius != null) {
				location = RayTrace.getPosition(members.get(0).getLocation(), new Vector(0, -1, 0), radius);
				location.setYaw(members.get(0).getLocation().getYaw());
				location.setPitch(members.get(0).getLocation().getPitch());
			}
		}
		List<Dummy> dummies = new ArrayList<>();
		for (AnimationMember member : members) {
			Dummy dummy = new Dummy(location);
			dummies.add(dummy);
			if (member.isPlayer()) {
				skinLoader.loadSkin(dummy, member.getPlayer());
				Camera camera = cameraManager.lock(member.getPlayer(), location.clone().add(0, 1.5, 0));
				camera.setStopOnShift(true);
				camera.setRunOnShift(this::stop);
			} else {
				skinLoader.loadSkin(dummy, member.getBotSkinName());
			}
		}
		Dummy[] dummiesArr = dummies.toArray(new Dummy[0]);
		animation = new Animation(animName, dummiesArr, location, Math.toRadians(location.getYaw()), configManager, scheduler);
		animation.setCallback(() -> {
			for (AnimationMember member : members) {
				if (member.isPlayer()) cameraManager.unlock(member.getPlayer());
			}
			for (Dummy dummy : dummiesArr) {
				dummy.remove();
			}
		});
		animation.play();
	}
}
