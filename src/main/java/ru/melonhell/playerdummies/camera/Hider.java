package ru.melonhell.playerdummies.camera;

import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.melonhell.playerdummies.init.PlayerDummies;

@RequiredArgsConstructor
@Component
public class Hider {

    private final PlayerDummies plugin;

    public void hide(Player player) {
        for (Player other : Bukkit.getServer().getOnlinePlayers()) {
            if (!other.getName().equalsIgnoreCase(player.getName())) {
                other.hidePlayer(plugin, player);
//				NmsUtils.getInstance().showTab(other, player);
            }
        }
    }

    public void show(Player player) {
        for (Player other : Bukkit.getServer().getOnlinePlayers()) {
            try {
                other.showPlayer(plugin, player);
            } catch (IllegalStateException ignored) {
            }
        }
    }
}
