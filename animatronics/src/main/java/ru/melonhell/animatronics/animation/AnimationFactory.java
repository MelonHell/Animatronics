package ru.melonhell.animatronics.animation;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.animation.reader.AnimReaderFactory;
import ru.melonhell.animatronics.animation.reader.IAnimReader;
import ru.melonhell.animatronics.data.config.animation.IAnimationData;
import ru.melonhell.animatronics.models.Model;
import ru.melonhell.animatronics.skins.SkinLoader;
import ru.melonhell.animatronics.sounds.SoundPlayerFactory;
import ru.spliterash.splib.packetStand.domain.PacketEntityService;
import ru.spliterash.springspigot.schedule.ScheduleService;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AnimationFactory {
    private final ScheduleService scheduleService;
    private final AnimReaderFactory animReaderFactory;
    private final JavaPlugin javaPlugin;
    private final SkinLoader skinLoader;
    private final PacketEntityService packetEntityService;
    private final SoundPlayerFactory soundPlayerFactory;

    public AnimPlayer newAnimPlayer(Model model, Location location, IAnimReader animationReader) {
        return new AnimPlayer(model, location, animationReader, javaPlugin);
    }

    public AnimationPlayer newAnimationPlayer(IAnimationData animationData, List<Model> models, Location location) {
        return new AnimationPlayer(animationData, models, location, scheduleService, animReaderFactory, soundPlayerFactory, javaPlugin);
    }

    public AnimationBuilder newAnimationBuilder() {
        return new AnimationBuilder(skinLoader, packetEntityService, this);
    }
}
