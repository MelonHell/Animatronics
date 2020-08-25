package ru.wbjh.playerdummies.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.callbacks.SkinGeneratorCallback;
import ru.wbjh.playerdummies.skingenerator.DataConverter;
import ru.wbjh.playerdummies.skingenerator.SkinGenerator;

public class CommandGenerateSkin implements CommandExecutor {
  private Main plugin;
  
  public CommandGenerateSkin(Main plugin) {
    this.plugin = plugin;
  }
  
  public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
    if (commandSender.hasPermission("PlayerDummies.generateSkin")) {
      String skinUrl = null;
      if (strings.length == 0) {
        commandSender.sendMessage("sasi");
        return true;
      } 
      if (strings.length == 1) {
        skinUrl = DataConverter.nameToUrl(commandSender.getName());
      } else if (strings.length >= 2) {
        skinUrl = strings[1];
      } 
      SkinGenerator sg = new SkinGenerator();
      SkinGenerator.generateSkinFile(strings[0], skinUrl, new SkinGeneratorCallback() {
            public void done() {}
          });
    } 
    return false;
  }
}
