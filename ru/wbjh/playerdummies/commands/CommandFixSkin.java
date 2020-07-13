package ru.wbjh.playerdummies.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.callbacks.SkinGeneratorCallback;
import ru.wbjh.playerdummies.configs.CustomConfig;
import ru.wbjh.playerdummies.skingenerator.DataConverter;
import ru.wbjh.playerdummies.skingenerator.SkinGenerator;

public class CommandFixSkin implements CommandExecutor {
  private Main plugin;
  
  public CommandFixSkin(Main plugin) {
    this.plugin = plugin;
  }
  
  public boolean onCommand(final CommandSender commandSender, Command command, String s, String[] strings) {
    if (commandSender.hasPermission("PlayerDummies.fixskin")) {
      if (strings.length <= 1) {
        commandSender.sendMessage("/fixskin <PartName>");
        return true;
      } 
      FileConfiguration fc = CustomConfig.get("skins", strings[0]);
      String skinUrl = DataConverter.dataToUrl(fc.getString("original"));
      SkinGenerator.requestExecutor.execute(() -> SkinGenerator.generatePart(strings[0], skinUrl, strings[1], true, new SkinGeneratorCallback() {
              public void done() {}
              
              public void part(String partName) {
                commandSender.sendMessage(partName + " успешно исправлен");
              }
              
              public void partError(String partName) {
                commandSender.sendMessage("Части " + partName + " не существует");
              }
            }));
    } 
    return false;
  }
}
