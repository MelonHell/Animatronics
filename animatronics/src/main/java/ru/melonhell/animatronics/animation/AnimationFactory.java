package ru.melonhell.animatronics.animation;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.animation.reader.AnimationReaderFactory;
import ru.melonhell.animatronics.animation.reader.IAnimationReader;
import ru.melonhell.animatronics.camera.CameraManager;
import ru.melonhell.animatronics.data.config.animation.IAnimationData;
import ru.melonhell.animatronics.data.folder.AnimationDataGetter;
import ru.melonhell.animatronics.legacy.ConfigManager;
import ru.melonhell.animatronics.models.Model;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.skins.SkinLoader;
import ru.melonhell.animatronics.sounds.player.SoundPlayerFactory;
import ru.spliterash.splib.packetStand.domain.PacketStandService;
import ru.spliterash.springspigot.schedule.ScheduleService;

@Component
@RequiredArgsConstructor
public class AnimationFactory {
    private final ScheduleService scheduleService;
    private final AnimationReaderFactory animationReaderFactory;
    private final JavaPlugin javaPlugin;
    private final SkinLoader skinLoader;
    private final PacketStandService packetStandService;
    private final SoundPlayerFactory soundPlayerFactory;

    public AnimationPlayer newAnimationPlayer(Model model, Location location, IAnimationReader animationReader) {
        return new AnimationPlayer(model, location, animationReader, javaPlugin);
    }

    public Animation newAnimation(IAnimationData animationData, PlayerModel[] dummies, Location location) {
        return new Animation(animationData, dummies, location, scheduleService, animationReaderFactory, soundPlayerFactory, javaPlugin);
    }

    public MemberAnimationCreator newMemberAnimationCreator(IAnimationData animationData) {
        return new MemberAnimationCreator(animationData, skinLoader, packetStandService, this);
    }
}
