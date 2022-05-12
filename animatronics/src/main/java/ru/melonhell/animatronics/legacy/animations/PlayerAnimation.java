package ru.melonhell.animatronics.legacy.animations;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.animation.reader.AnimationReaderFactory;
import ru.melonhell.animatronics.camera.Camera;
import ru.melonhell.animatronics.camera.CameraManager;
import ru.melonhell.animatronics.legacy.wbjhlib.ConfigManager;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.skins.SkinLoader;
import ru.melonhell.animatronics.utils.RayTrace;
import ru.spliterash.splib.packetStand.domain.PacketStandGroup;
import ru.spliterash.splib.packetStand.domain.PacketStandService;
import ru.spliterash.splib.packetStand.domain.whoSee.AllWhoSee;
import ru.spliterash.springspigot.schedule.ScheduleService;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Deprecated
public class PlayerAnimation {

    private final String animName;
    private final SkinLoader skinLoader;
    private final CameraManager cameraManager;
    private final ConfigManager configManager;
    private final ScheduleService scheduleService;
    private final Location location;
    private final AnimationReaderFactory animationReaderFactory;
    private final JavaPlugin javaPlugin;
    private final PacketStandService packetStandService;
    List<AnimationMember> members = new ArrayList<>();
    Animation animation;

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
        PacketStandGroup group = packetStandService.createGroup(location, new AllWhoSee());
        Location newLocation = location.clone();
        if (!members.get(0).isOnGround()) {
            Double radius = RayTrace.worldRayTraceBlocks(location, new Vector(0, -1, 0), 32);
            if (radius != null) {
                newLocation = RayTrace.getPosition(location, new Vector(0, -1, 0), radius);
                newLocation.setYaw(location.getYaw());
                newLocation.setPitch(location.getPitch());
            }
        }
        List<PlayerModel> dummies = new ArrayList<>();
        for (AnimationMember member : members) {
            PlayerModel playerModel = new PlayerModel(group, newLocation);
            dummies.add(playerModel);
            if (member.isPlayer()) {
                skinLoader.loadSkin(playerModel, member.getPlayer());
                Camera camera = cameraManager.lock(member.getPlayer(), newLocation.clone().add(0, 1.5, 0));
                camera.setStopOnShift(true);
                camera.setRunOnShift(this::stop);
            } else {
                skinLoader.loadSkin(playerModel, member.getBotSkinName());
            }
        }
        PlayerModel[] dummiesArr = dummies.toArray(new PlayerModel[0]);
        animation = new Animation(animName, dummiesArr, newLocation, Math.toRadians(newLocation.getYaw()), configManager, scheduleService, animationReaderFactory, javaPlugin);
        animation.setCallback(() -> {
            for (AnimationMember member : members) {
                if (member.isPlayer()) cameraManager.unlock(member.getPlayer());
            }
            for (PlayerModel playerModel : dummiesArr) {
                playerModel.remove();
            }
        });
        animation.play();
        return animation;
    }
}
