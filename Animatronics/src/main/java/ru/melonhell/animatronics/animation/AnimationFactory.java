package ru.melonhell.animatronics.animation;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.animation.reader.AnimReaderFactory;
import ru.melonhell.animatronics.animation.reader.IAnimReader;
import ru.melonhell.animatronics.data.config.animation.IAnimationData;
import ru.melonhell.animatronics.data.folder.AnimationDataGetter;
import ru.melonhell.animatronics.models.Model;
import ru.melonhell.animatronics.models.stand.factory.ModelStandFactory;
import ru.melonhell.animatronics.skins.SkinLoader;
import ru.melonhell.animatronics.sounds.SoundPlayerFactory;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AnimationFactory {
    private final AnimReaderFactory animReaderFactory;
    private final JavaPlugin javaPlugin;
    private final SkinLoader skinLoader;
    private final ModelStandFactory modelStandFactory;
    private final SoundPlayerFactory soundPlayerFactory;
    private final AnimationDataGetter animationDataGetter;

    public AnimPlayer newAnimPlayer(Model model, Location location, IAnimReader animationReader) {
        return new AnimPlayer(model, location, animationReader, javaPlugin);
    }

    public AnimationPlayer newAnimationPlayer(IAnimationData animationData, List<Model> models, Location location) {
        return new AnimationPlayer(animationData, models, location, javaPlugin, animReaderFactory, soundPlayerFactory);
    }

    public AnimationBuilder newAnimationBuilder(String animName) {
        IAnimationData animationData = animationDataGetter.getAnimationData(animName);
        AnimationBuilder animationBuilder = new AnimationBuilder(skinLoader, modelStandFactory, this);
        animationBuilder.setAnimationData(animationData);
        return animationBuilder;
    }
}
