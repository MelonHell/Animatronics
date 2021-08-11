package ru.wbjh.playerdummies.camera;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import ru.wbjh.library.nms.NmsUtils;
import ru.wbjh.playerdummies.PlayerDummies;

public class Hider {

	static PlayerDummies plugin = PlayerDummies.getPlugin(PlayerDummies.class);

	public static void hide(Player player) {
		for (Player other : Bukkit.getServer().getOnlinePlayers()) {
			if (!other.getName().equalsIgnoreCase(player.getName())) {
				other.hidePlayer(plugin, player);
				NmsUtils.getInstance().showTab(other, player);
			}
		}
	}

	public static void show(Player player) {
		for (Player other : Bukkit.getServer().getOnlinePlayers()) {
			try {
				other.showPlayer(plugin, player);
			} catch (IllegalStateException ignored) {
			}
		}
	}
}
