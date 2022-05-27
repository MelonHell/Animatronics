package ru.wbjh.striptizersha;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import ru.melonhell.animatronics.animation.AnimationFactory;
import ru.melonhell.animatronics.animation.AnimPlayer;
import ru.melonhell.animatronics.animation.reader.AnimReaderFactory;
import ru.melonhell.animatronics.animation.reader.IAnimReader;
import ru.melonhell.animatronics.api.AnimatronicsAPI;
import ru.melonhell.animatronics.data.config.animation.IAnimationData;
import ru.melonhell.animatronics.data.folder.AnimationDataGetter;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.models.player.PlayerModelFactory;
import ru.melonhell.animatronics.skins.SkinLoader;


public class StriptizershaNew {

    private final PlayerModel dummy;
    private final AnimPlayer animPlayer;

    StriptizershaNew() {
        PlayerModelFactory playerModelFactory = AnimatronicsAPI.getService(PlayerModelFactory.class);
        AnimationFactory animationFactory = AnimatronicsAPI.getService(AnimationFactory.class);
        AnimationDataGetter animationDataGetter = AnimatronicsAPI.getService(AnimationDataGetter.class);
        AnimReaderFactory animReaderFactory = AnimatronicsAPI.getService(AnimReaderFactory.class);

        Location location = new Location(Bukkit.getWorld("world_spawn"), 9.5, 82, 2.5);
        this.dummy = playerModelFactory.newPlayerModel(location);
        SkinLoader skinLoader = AnimatronicsAPI.getService(SkinLoader.class);
        skinLoader.loadSkin(dummy, "striptizersha");
        IAnimationData strip_test = animationDataGetter.getAnimationData("strip_test");
        IAnimReader animationReader = animReaderFactory.newAnimationReader(strip_test.getAnimations().get("main"), strip_test.getDirectory());
        this.animPlayer = animationFactory.newAnimPlayer(dummy, location, animationReader);

        animPlayer.play(-1);
    }

    public void remove() {
        animPlayer.stop();
        dummy.remove();
    }
}
