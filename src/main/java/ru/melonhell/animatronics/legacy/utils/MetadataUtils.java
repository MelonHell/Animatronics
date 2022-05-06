package ru.melonhell.animatronics.legacy.utils;

import lombok.RequiredArgsConstructor;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.Metadatable;
import org.bukkit.plugin.Plugin;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Deprecated
public class MetadataUtils {
    private final Plugin plugin;

    public  <T> void set(Metadatable target, String key, T value) {
        target.setMetadata(key, new FixedMetadataValue(plugin, value));
    }

    public <T> T get(Metadatable target, String key) {
        List<MetadataValue> list = target.getMetadata(key);
        for (MetadataValue value : list) {
            if(Objects.equals(value.getOwningPlugin(), plugin)) {
                return (T) value.value();
            }
        }

        return null;
    }

    public boolean has(Metadatable target, String key) {
        return (get(target, key) != null);
    }

    public void remove(Metadatable target, String key) {
        target.removeMetadata(key, plugin);
    }
}
