package ru.wbjh.hotcoffee.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import ru.wbjh.hotcoffee.Main;
import ru.wbjh.hotcoffee.configs.CustomConfig;
import ru.wbjh.hotcoffee.skingenerator.DataConverter;
import ru.wbjh.hotcoffee.skingenerator.SkinGenerator;

public class CommandFixSkin implements CommandExecutor {
  private Main plugin;
  
  public CommandFixSkin(Main plugin) {
    this.plugin = plugin;
  }
  
  public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
    if (commandSender.hasPermission("HotCoffee.generateSkin")) {
      if (strings.length <= 1) {
        commandSender.sendMessage("sasi");
        return true;
      } 
      FileConfiguration fc = CustomConfig.get("skins", strings[0]);
      String skinUrl = DataConverter.dataToUrl(fc.getString("original"));
      SkinGenerator sg = new SkinGenerator();
      SkinGenerator.generatePart(strings[0], skinUrl, strings[1], true);
    } 
    return false;
  }
}
