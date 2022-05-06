package ru.melonhell.animatronics.legacy.utils;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@RequiredArgsConstructor
@Deprecated
public class CooldownUtils {
    private final MetadataUtils metadataUtils;
    @Getter
    @Setter
    private Function<Integer, String> message = (num) -> String.format("Повторное использование команды возможно через %d %s", num, RussianUtils.declineNumerals(num, "секунда", "секнуды", "секунд"));

    public CooldownUtils(Plugin plugin, Function<Integer, String> message) {
        this.metadataUtils = new MetadataUtils(plugin);
        this.message = message;
    }

    public CooldownUtils(Plugin plugin) {
        this.metadataUtils = new MetadataUtils(plugin);
    }

    public void set(Player player, String name, int seconds) {
        metadataUtils.set(player, "cooldown." + name, System.currentTimeMillis() + seconds * 1000L);
    }

    public int getSeconds(Player player, String name) {
        Long lastUse = metadataUtils.get(player, "cooldown." + name);
        if (lastUse == null) return 0;
        if (lastUse <= System.currentTimeMillis()) {
            return 0;
        } else {
            return (int) ((lastUse - System.currentTimeMillis()) / 1000);
        }
    }

    public boolean has(Player player, String name) {
        if (metadataUtils.has(player, "cooldown." + name)) {
            Long lastUse = metadataUtils.get(player, "cooldown." + name);
            if (lastUse == null) return false;
            return lastUse >= System.currentTimeMillis();
        }
        return false;
    }

    public boolean cooldown(Player player, String name, int seconds) {
        if (player.hasPermission("op")) return false;
        if (has(player, name)) {
            if (message != null) {
                player.sendMessage(message.apply(getSeconds(player, name)));
            }
            return true;
        } else {
            set(player, name, seconds);
            return false;
        }
    }

}
