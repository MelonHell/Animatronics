package ru.wbjh.hotcoffee.commands.test;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.wbjh.hotcoffee.Main;

public class CommandFixSpeed implements CommandExecutor {
  private Main plugin;
  
  public CommandFixSpeed(Main plugin) {
    this.plugin = plugin;
  }
  
  public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
    Player p = (Player)commandSender;
    p.setWalkSpeed(0.2F);
    return true;
  }
}
