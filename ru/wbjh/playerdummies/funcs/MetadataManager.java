package ru.wbjh.playerdummies.funcs;

import java.util.List;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.Metadatable;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public class MetadataManager {
  private static JavaPlugin plugin = null;
  
  public static void setPlugin(JavaPlugin plugin) {
    MetadataManager.plugin = plugin;
  }
  
  public static <T> void set(Metadatable target, String key, T value) {
    target.setMetadata(key, (MetadataValue)new FixedMetadataValue((Plugin)plugin, value));
  }
  
  public static <T> T get(Metadatable target, String key) {
    List<MetadataValue> list = target.getMetadata(key);
    for (MetadataValue value : list) {
      if (value.getOwningPlugin() == plugin)
        return (T)value.value(); 
    } 
    return null;
  }
  
  public static boolean has(Metadatable target, String key) {
    return (get(target, key) != null);
  }
  
  public static void remove(Metadatable target, String key) {
    target.removeMetadata(key, (Plugin)plugin);
  }
}
