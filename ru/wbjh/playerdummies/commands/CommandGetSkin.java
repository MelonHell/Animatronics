package ru.wbjh.playerdummies.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.skinsrestorer.GetSkinV2;

public class CommandGetSkin implements CommandExecutor {
  private Main plugin;
  
  public CommandGetSkin(Main plugin) {
    this.plugin = plugin;
  }
  
  public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
    Player p = (Player)commandSender;
    p.sendMessage(GetSkinV2.getSkin(p));
    return true;
  }
}
