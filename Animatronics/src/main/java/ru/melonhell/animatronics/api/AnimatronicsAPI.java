package ru.melonhell.animatronics.api;

import lombok.experimental.UtilityClass;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.animatronics.init.AnimatronicsPlugin;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.models.stand.factory.ModelStandFactory;

@UtilityClass
public class AnimatronicsAPI {
    public <T> T getService(Class<T> serviceClass) {
        return JavaPlugin.getPlugin(AnimatronicsPlugin.class).getService(serviceClass);
    }

    public PlayerModel newPlayerModel(Location location) {
        ModelStandFactory modelStandFactory = getService(ModelStandFactory.class);
        return new PlayerModel(modelStandFactory, location);
    }
}
