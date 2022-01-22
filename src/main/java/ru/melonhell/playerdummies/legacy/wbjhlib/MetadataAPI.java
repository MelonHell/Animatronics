package ru.melonhell.playerdummies.legacy.wbjhlib;

import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.Metadatable;
import ru.melonhell.playerdummies.PlayerDummies;

import java.util.List;

@Deprecated
public class MetadataAPI {

    public static <T> void set(Metadatable target, String key, T value) {
        target.setMetadata(key, new FixedMetadataValue(PlayerDummies.getPlugin(PlayerDummies.class), value));
    }

    public static <T> T get(Metadatable target, String key) {

        List<MetadataValue> list = target.getMetadata(key);

        for (MetadataValue value : list) {
            if(value.getOwningPlugin() == PlayerDummies.getPlugin(PlayerDummies.class)) return (T) value.value();
        }

        return null;
    }

    public static boolean has(Metadatable target, String key) {
        return (get(target, key) != null);
    }

    public static void remove(Metadatable target, String key) {
        target.removeMetadata(key, PlayerDummies.getPlugin(PlayerDummies.class));
    }


}
