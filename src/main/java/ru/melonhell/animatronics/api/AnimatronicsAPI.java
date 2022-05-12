package ru.melonhell.animatronics.api;

import lombok.experimental.UtilityClass;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.animatronics.init.AnimatronicsPlugin;

@UtilityClass
public class AnimatronicsAPI {
    public static <T> T getService(Class<T> serviceClass) {
        return JavaPlugin.getPlugin(AnimatronicsPlugin.class).getService(serviceClass);
    }
}
