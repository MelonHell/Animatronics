package ru.wbjh.playerdummies.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import ru.wbjh.playerdummies.skingenerator.SkinGenerator;

public class CommandGenerateSkin implements CommandExecutor {
	@Override
	public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
		if (args.length != 2) return false;
		String skinUrl = args[1];
		SkinGenerator.generateSkinFromUrl(skinUrl, args[0], () -> {
			sender.sendMessage("skin " + args[0] + " generated");
		});
		return true;
	}
}
