package ru.wbjh.playerdummies.funcs;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.configs.CustomConfig;

public class Cleaner {
  public static void addUUID(ArmorStand entity) {
    FileConfiguration temp_stand_uuids = CustomConfig.get(null, "temp-stand-uuids");
    List<String> list = temp_stand_uuids.getList("uuids");
    if (list == null)
      list = new ArrayList(); 
    list.add(entity.getUniqueId().toString());
    temp_stand_uuids.set("uuids", list);
    CustomConfig.save(null, "temp-stand-uuids", temp_stand_uuids);
  }
  
  public static void removeUUID(ArmorStand entity) {
    FileConfiguration temp_stand_uuids = CustomConfig.get(null, "temp-stand-uuids");
    List list = temp_stand_uuids.getList("uuids");
    if (list == null)
      list = new ArrayList(); 
    list.remove(entity.getUniqueId().toString());
    temp_stand_uuids.set("uuids", list);
    CustomConfig.save(null, "temp-stand-uuids", temp_stand_uuids);
  }
  
  public static void cleanAll() {
    Bukkit.getServer().getScheduler().runTask((Plugin)Main.getPlugin(Main.class), () -> Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), "minecraft:kill @e[type=minecraft:armor_stand,name=WBJH-DummyPart]"));
    try {
      FileConfiguration temp_stand_uuids = CustomConfig.get(null, "temp-stand-uuids");
      List<String> list = temp_stand_uuids.getList("uuids");
      if (list == null)
        return; 
      list.forEach(uuid -> {
            Entity entity = Bukkit.getEntity(UUID.fromString(uuid));
            if (entity != null)
              entity.remove(); 
          });
      CustomConfig.delete(null, "temp-stand-uuids");
    } catch (NullPointerException e) {
      e.printStackTrace();
    } 
  }
}
