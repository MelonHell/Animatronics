package ru.wbjh.playerdummies.camera;

import net.minecraft.server.v1_16_R3.PacketPlayOutPlayerInfo;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import ru.wbjh.playerdummies.Main;

public class Hider {

	static Main plugin = Main.getPlugin(Main.class);

	public static void hide(Player player) {
		for (Player other : Bukkit.getServer().getOnlinePlayers()) {
			if (!other.getName().equalsIgnoreCase(player.getName())) {
				other.hidePlayer(plugin, player);
				showTab(other, player);
			}
		}
	}

	public static void show(Player player) {
		for (Player other : Bukkit.getServer().getOnlinePlayers()) {
			try {
				other.showPlayer(plugin, player);
			} catch (IllegalStateException e) {}
		}
	}

	public static void showTab(Player player, Player hidden) {
		((CraftPlayer) player).getHandle().playerConnection.sendPacket(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER, ((CraftPlayer) hidden).getHandle()));
	}
}
