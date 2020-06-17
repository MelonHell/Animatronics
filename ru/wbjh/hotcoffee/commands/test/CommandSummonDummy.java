package ru.wbjh.hotcoffee.commands.test;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.util.EulerAngle;
import ru.wbjh.hotcoffee.Main;
import ru.wbjh.hotcoffee.objects.dummy.Dummy;

public class CommandSummonDummy implements CommandExecutor {
  private Main plugin;
  
  public CommandSummonDummy(Main plugin) {
    this.plugin = plugin;
  }
  
  public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
    if (commandSender.hasPermission("MiniSkullChars.summondummy")) {
      World world = Bukkit.getWorld("worlds/main");
      Location loc = new Location(world, Double.parseDouble(strings[0]), Double.parseDouble(strings[1]), Double.parseDouble(strings[2]));
      EulerAngle angle = new EulerAngle(Math.toRadians(Double.parseDouble(strings[3])), Math.toRadians(Double.parseDouble(strings[4])), Math.toRadians(Double.parseDouble(strings[5])));
      Dummy dummy = new Dummy(loc, angle, true);
      return true;
    } 
    return false;
  }
}
