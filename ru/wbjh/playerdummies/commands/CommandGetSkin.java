package ru.wbjh.playerdummies.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.wbjh.library.nms.NMS;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.skingenerator.DataConverter;

public class CommandGetSkin implements CommandExecutor {
  private Main plugin;
  
  public CommandGetSkin(Main plugin) {
    this.plugin = plugin;
  }
  
  public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
    Player p;
    if (strings.length == 0) {
      p = (Player)commandSender;
    } else {
      p = Bukkit.getPlayer(strings[0]);
    } 
    commandSender.sendMessage(DataConverter.TextureToUrl(NMS.getSkin(p)));
    return true;
  }
}
