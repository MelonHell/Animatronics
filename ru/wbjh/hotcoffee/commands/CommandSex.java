package ru.wbjh.hotcoffee.commands;

import java.io.File;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import ru.wbjh.hotcoffee.Main;
import ru.wbjh.hotcoffee.callbacks.GenderCallback;
import ru.wbjh.hotcoffee.callbacks.SkinGeneratorCallback;
import ru.wbjh.hotcoffee.configs.CustomConfig;
import ru.wbjh.hotcoffee.configs.MessagesConfig;
import ru.wbjh.hotcoffee.configs.PlayerData;
import ru.wbjh.hotcoffee.funcs.Cooldown;
import ru.wbjh.hotcoffee.sex.SexRequest;
import ru.wbjh.hotcoffee.skingenerator.DataConverter;
import ru.wbjh.hotcoffee.skingenerator.SkinGenerator;

public class CommandSex implements CommandExecutor {
  private Main plugin;
  
  public CommandSex(Main plugin) {
    this.plugin = plugin;
  }
  
  private void showHelp(Player p) {
    File path = new File(this.plugin.getDataFolder() + File.separator + "animations");
    String[] contents = path.list();
    String poses = "";
    for (int i = 0; i < contents.length; i++) {
      if (i != 0)
        poses = poses + ","; 
      poses = poses + contents[i].substring(0, contents[i].lastIndexOf('.'));
    } 
    String help = MessagesConfig.get("help.sex", poses);
    p.sendMessage(help);
  }
  
  public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
    final Player player_from = (Player)commandSender;
    if (strings.length >= 1) {
      if (strings[0].equals("skin")) {
        if (strings.length == 2) {
          FileConfiguration pd = PlayerData.get(player_from);
          if (CustomConfig.has("skins", strings[1])) {
            pd.set("skin", strings[1]);
          } else {
            if (Cooldown.cooldown(player_from, "skin", 3600))
              return true; 
            SkinGeneratorCallback callback = new SkinGeneratorCallback() {
                public void done() {
                  player_from.sendMessage(MessagesConfig.get("skin_generator.done"));
                }
                
                public void part(String partName, int n, int max) {
                  player_from.sendMessage(MessagesConfig.get("skin_generator.part", n + "", max + ""));
                }
              };
            player_from.sendMessage(MessagesConfig.get("skin_generator.msg"));
            if (strings[1].startsWith("https://") || strings[1].startsWith("http://")) {
              SkinGenerator.generateSkinFile(player_from.getName(), strings[1], callback);
              pd.set("skin", player_from.getName());
            } else {
              SkinGenerator.generateSkinFile(strings[1], DataConverter.nameToUrl(strings[1]), callback);
              pd.set("skin", strings[1]);
            } 
          } 
          PlayerData.save(player_from, pd);
        } else {
          showHelp(player_from);
        } 
      } else if (strings[0].equals("gender")) {
        GenderCallback callback = (p, gender) -> {
          
          };
        SexRequest.setGender(player_from, callback);
      } else {
        if (Cooldown.cooldown(player_from, "sex", 5))
          return true; 
        if (strings.length <= 2) {
          String pose;
          if (strings.length == 2) {
            pose = strings[1];
          } else {
            pose = CustomConfig.getRandName("animations");
          } 
          Player player_to = Bukkit.getPlayer(strings[0]);
          if (!Bukkit.getOnlinePlayers().contains(player_to)) {
            player_from.sendMessage(MessagesConfig.get("error.offline"));
            return true;
          } 
          if (player_from == player_to) {
            player_from.sendMessage(MessagesConfig.get("error.myself"));
            return true;
          } 
          if (!CustomConfig.has("animations", pose)) {
            player_from.sendMessage(MessagesConfig.get("error.no_pose"));
            return true;
          } 
          if (player_from.getLocation().distance(player_to.getLocation()) > 5.0D) {
            player_from.sendMessage(MessagesConfig.get("error.too_far"));
            return true;
          } 
          SexRequest.send(player_from, player_to, pose);
        } else {
          showHelp(player_from);
        } 
      } 
    } else {
      showHelp(player_from);
    } 
    return true;
  }
}
