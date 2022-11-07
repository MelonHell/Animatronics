package ru.melonhell.animatronics2.legacy.legacy;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.Metadatable;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;

@Deprecated
@RequiredArgsConstructor
@Component
public class CooldownUtils {
    private final JavaPlugin javaPlugin;
    @Getter
    @Setter
    private Function<Integer, String> message = (num) -> String.format("Повторное использование команды возможно через %d сек.", num);

    public void set(Player player, String name, int seconds) {
        setMetadata(player, "cooldown." + name, System.currentTimeMillis() + seconds * 1000L);
    }

    public int getSeconds(Player player, String name) {
        Long lastUse = getMetadata(player, "cooldown." + name);
        if (lastUse == null) return 0;
        if (lastUse <= System.currentTimeMillis()) {
            return 0;
        } else {
            return (int) ((lastUse - System.currentTimeMillis()) / 1000);
        }
    }

    public boolean has(Player player, String name) {
        if (hasMetadata(player, "cooldown." + name)) {
            Long lastUse = getMetadata(player, "cooldown." + name);
            if (lastUse == null) return false;
            return lastUse >= System.currentTimeMillis();
        }
        return false;
    }

    public void sendMessage(Player player, String name) {
        if (message != null) {
            player.sendMessage(message.apply(getSeconds(player, name)));
        }
    }

    public boolean cooldown(Player player, String name, int seconds) {
        if (player.hasPermission("op")) return false;
        if (has(player, name)) {
            sendMessage(player, name);
            return true;
        } else {
            set(player, name, seconds);
            return false;
        }
    }

    public <T> void setMetadata(Metadatable target, String key, T value) {
        target.setMetadata(key, new FixedMetadataValue(javaPlugin, value));
    }

    public <T> T getMetadata(Metadatable target, String key) {
        List<MetadataValue> list = target.getMetadata(key);
        for (MetadataValue value : list) {
            if (Objects.equals(value.getOwningPlugin(), javaPlugin)) {
                return (T) value.value();
            }
        }
        return null;
    }

    public boolean hasMetadata(Metadatable target, String key) {
        return (getMetadata(target, key) != null);
    }
}
