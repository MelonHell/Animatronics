package ru.wbjh.hotcoffee.configs;

import java.io.File;
import java.io.IOException;
import java.util.Random;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

public class CustomConfig {
  private static Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("HotCoffee");
  
  private static File dataFolder = plugin.getDataFolder();
  
  private static Logger logger = Logger.getLogger("HotCoffee");
  
  public static FileConfiguration get(String folder, String name) {
    File file;
    if (folder == null || folder == "") {
      file = new File(dataFolder, name + ".yml");
    } else {
      file = new File(dataFolder + File.separator + folder, name + ".yml");
    } 
    if (!file.exists())
      try {
        file.createNewFile();
      } catch (IOException e) {
        logger.info("save new file error");
      }  
    return (FileConfiguration)YamlConfiguration.loadConfiguration(file);
  }
  
  public static String getRandName(String folder) {
    File path = new File(dataFolder + File.separator + folder);
    String[] contents = path.list();
    int rnd = (new Random()).nextInt(contents.length);
    String fileName = contents[rnd];
    return fileName.substring(0, fileName.lastIndexOf('.'));
  }
  
  public static void save(String folder, String name, FileConfiguration fileConfiguration) {
    File file;
    if (folder == null || folder == "") {
      file = new File(dataFolder, name + ".yml");
    } else {
      file = new File(dataFolder + File.separator + folder, name + ".yml");
    } 
    if (!file.exists())
      try {
        file.createNewFile();
      } catch (IOException e) {
        logger.info("save new file error");
      }  
    try {
      fileConfiguration.save(file);
    } catch (IOException e) {
      e.printStackTrace();
    } 
  }
  
  public static void delete(String folder, String name) {
    File file;
    if (folder == null || folder == "") {
      file = new File(dataFolder, name + ".yml");
    } else {
      file = new File(dataFolder + File.separator + folder, name + ".yml");
    } 
    file.delete();
  }
  
  public static boolean has(String folder, String name) {
    File file;
    if (folder == null || folder == "") {
      file = new File(dataFolder, name + ".yml");
    } else {
      file = new File(dataFolder + File.separator + folder, name + ".yml");
    } 
    if (file.exists())
      return true; 
    return false;
  }
}
