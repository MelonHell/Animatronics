package ru.wbjh.playerdummies.configs;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class PlayerData {
  public static FileConfiguration get(Player player) {
    String uuid = player.getUniqueId().toString();
    return CustomConfig.get("players", uuid);
  }
  
  public static void save(Player player, FileConfiguration fc) {
    String uuid = player.getUniqueId().toString();
    CustomConfig.save("players", uuid, fc);
  }
  
  public static boolean has(Player player) {
    return true;
  }
  
  public static String getSkin(Player player) {
    if (!has(player)) {
      FileConfiguration config = CustomConfig.get(null, "config");
      return config.getString("default_skin");
    } 
    FileConfiguration fc = get(player);
    String skin = fc.getString("skin");
    if (skin == null) {
      FileConfiguration config = CustomConfig.get(null, "config");
      return config.getString("default_skin");
    } 
    return skin;
  }
}
