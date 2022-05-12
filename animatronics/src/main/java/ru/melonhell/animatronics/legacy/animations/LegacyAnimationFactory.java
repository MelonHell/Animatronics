package ru.melonhell.animatronics.legacy.animations;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.animation.reader.AnimationReaderFactory;
import ru.melonhell.animatronics.camera.CameraManager;
import ru.melonhell.animatronics.legacy.wbjhlib.ConfigManager;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.skins.SkinLoader;
import ru.spliterash.splib.packetStand.domain.PacketStandService;
import ru.spliterash.springspigot.schedule.ScheduleService;

@Deprecated
@Component
@RequiredArgsConstructor
public class LegacyAnimationFactory {
    private final ConfigManager configManager;
    private final ScheduleService scheduleService;
    private final AnimationReaderFactory animationReaderFactory;
    private final JavaPlugin javaPlugin;
    private final SkinLoader skinLoader;
    private final CameraManager cameraManager;
    private final PacketStandService packetStandService;


    public Animation newAnimation(String animName, PlayerModel[] dummies, Location location, double yaw) {
        return new Animation(animName, dummies, location, yaw, configManager, scheduleService, animationReaderFactory, javaPlugin);
    }

    public PlayerAnimation newPlayerAnimation(String animName, Location location) {
        return new PlayerAnimation(animName, skinLoader, cameraManager, configManager, scheduleService, location, animationReaderFactory, javaPlugin, packetStandService);
    }
}
