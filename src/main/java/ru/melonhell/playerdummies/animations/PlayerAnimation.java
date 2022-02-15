package ru.melonhell.playerdummies.animations;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import ru.melonhell.playerdummies.camera.Camera;
import ru.melonhell.playerdummies.camera.CameraManager;
import ru.melonhell.playerdummies.dummy.Dummy;
import ru.melonhell.playerdummies.funcs.RayTrace;
import ru.melonhell.playerdummies.legacy.wbjhlib.ConfigManager;
import ru.melonhell.playerdummies.skins.SkinLoader;
import ru.spliterash.springspigot.schedule.ScheduleService;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public class PlayerAnimation {

    private final String animName;
    private final SkinLoader skinLoader;
    private final CameraManager cameraManager;
    private final ConfigManager configManager;
    private final ScheduleService scheduleService;
    private final Location location;
    List<AnimationMember> members = new ArrayList<>();
    Animation animation;

//	public PlayerAnimation(String animName, SkinLoader skinLoader, CameraManager cameraManager, ConfigManager configManager, Scheduler scheduler) {
//		this.animName = animName;
//		this.skinLoader = skinLoader;
//		this.cameraManager = cameraManager;
//		this.configManager = configManager;
//		this.scheduler = scheduler;
//	}

    public void addPlayer(Player player) {
        members.add(new AnimationMember(player));
    }

    public void addBot(String skin) {
        members.add(new AnimationMember(skin));
    }

    public void stop() {
        animation.stop();
    }

    public Animation play() {
        Location newLocation = location.clone();
        if (!members.get(0).isOnGround()) {
            Double radius = RayTrace.worldRayTraceBlocks(location, new Vector(0, -1, 0), 32);
            if (radius != null) {
                newLocation = RayTrace.getPosition(location, new Vector(0, -1, 0), radius);
                newLocation.setYaw(location.getYaw());
                newLocation.setPitch(location.getPitch());
            }
        }
        List<Dummy> dummies = new ArrayList<>();
        for (AnimationMember member : members) {
            Dummy dummy = new Dummy(newLocation);
            dummies.add(dummy);
            if (member.isPlayer()) {
                skinLoader.loadSkin(dummy, member.getPlayer());
                Camera camera = cameraManager.lock(member.getPlayer(), newLocation.clone().add(0, 1.5, 0));
                camera.setStopOnShift(true);
                camera.setRunOnShift(this::stop);
            } else {
                skinLoader.loadSkin(dummy, member.getBotSkinName());
            }
        }
        Dummy[] dummiesArr = dummies.toArray(new Dummy[0]);
        animation = new Animation(animName, dummiesArr, newLocation, Math.toRadians(newLocation.getYaw()), configManager, scheduleService);
        animation.setCallback(() -> {
            for (AnimationMember member : members) {
                if (member.isPlayer()) cameraManager.unlock(member.getPlayer());
            }
            for (Dummy dummy : dummiesArr) {
                dummy.remove();
            }
        });
        animation.play();
        return animation;
    }
}
