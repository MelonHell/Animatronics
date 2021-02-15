package ru.wbjh.playerdummies.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.wbjh.library.nms.NMS;
import ru.wbjh.playerdummies.skingenerator.DataConverter;

public class CommandDebug implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
		switch (strings[0]) {
			case "texture":
				commandSender.sendMessage(DataConverter.textureToUrl(NMS.getSkin((Player) commandSender)));
				break;
		}
		return true;
	}
}
