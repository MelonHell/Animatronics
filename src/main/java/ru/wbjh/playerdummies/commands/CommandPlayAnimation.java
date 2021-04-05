package ru.wbjh.playerdummies.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.wbjh.library.api.CooldownAPI;
import ru.wbjh.playerdummies.animations.PlayerAnimation;
import ru.wbjh.playerdummies.camera.Camera;

public class CommandPlayAnimation implements CommandExecutor {
	@Override
	public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
		Player player = Bukkit.getPlayer(args[0]);
		if (player == null) return false;
		String animName = args[1];
		if (Camera.isLocked(player)) return true;
		if (CooldownAPI.cooldown(player, "dance", 30)) return true;
		PlayerAnimation pa = new PlayerAnimation(animName, player);
		pa.play();
		return true;
	}
}
