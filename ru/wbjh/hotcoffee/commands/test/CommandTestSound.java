package ru.wbjh.hotcoffee.commands.test;

import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.wbjh.hotcoffee.Main;

public class CommandTestSound implements CommandExecutor {
  private Main plugin;
  
  public CommandTestSound(Main plugin) {
    this.plugin = plugin;
  }
  
  public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
    Player player = (Player)commandSender;
    try {
      for (int i = 0; i < 5; i++) {
        player.playSound(player.getLocation(), Sound.ENTITY_SLIME_HURT_SMALL, 1.0F, 0.8F);
        Thread.sleep(150L);
        player.playSound(player.getLocation(), Sound.ENTITY_PANDA_HURT, 1.0F, 0.7F);
        Thread.sleep(250L);
        player.playSound(player.getLocation(), Sound.ENTITY_SALMON_HURT, 1.0F, 0.8F);
        Thread.sleep(400L);
      } 
    } catch (InterruptedException e) {
      e.printStackTrace();
    } 
    return true;
  }
}
