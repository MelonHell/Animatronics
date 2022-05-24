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
import ru.melonhell.animatronics.sounds.player.SoundPlayerFactory;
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
    private final SoundPlayerFactory soundPlayerFactory;


    public Animation newAnimation(String animName, PlayerModel[] dummies, Location location) {
        return new Animation(animName, dummies, location, configManager, scheduleService, animationReaderFactory, soundPlayerFactory, javaPlugin);
    }

    public PlayerAnimation newPlayerAnimation(String animName, Location location) {
        return new PlayerAnimation(animName, skinLoader, cameraManager, location, packetStandService, this);
    }
}
