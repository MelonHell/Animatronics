package ru.melonhell.playerdummies.api;

import lombok.experimental.UtilityClass;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.playerdummies.init.PlayerDummies;

@UtilityClass
public class PlayerDummiesAPI {
    public static <T> T getService(Class<T> serviceClass) {
        return JavaPlugin.getPlugin(PlayerDummies.class).getService(serviceClass);
    }
}
