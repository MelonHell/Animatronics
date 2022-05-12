package ru.wbjh.hotcoffee.commands;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import ru.wbjh.hotcoffee.sex.SexRequest;
import ru.wbjh.library.api.CooldownAPI;

import static ru.wbjh.hotcoffee.HotCoffee.messageSender;

public class CommandSexLogic {

	public static void sex(Player player_from, Player player_to, String poseName, boolean force) {

		if (force && !player_from.hasPermission("wbjh.admin")) return;

		if (poseName == null) poseName = "sex_doggy";

		if (!Bukkit.getOnlinePlayers().contains(player_to)) {
			messageSender.send(player_from, "error.offline");
			return;
		} else if (player_from == player_to) {
			messageSender.send(player_from, "error.myself");
			return;
		} else if (player_from.getWorld() != player_to.getWorld() || player_from.getLocation().distance(player_to.getLocation()) > 5) {
			messageSender.send(player_from, "error.too_far");
			return;
		}

		if (force) {
			SexRequest.sexGender(player_from, "male", player_to, "male", poseName);
		} else {
			if (CooldownAPI.cooldown(player_from, "sex", 30)) return;
			SexRequest.send(player_from, player_to, poseName);
		}
	}
}
