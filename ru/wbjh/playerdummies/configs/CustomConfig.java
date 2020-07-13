package ru.wbjh.playerdummies.configs;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

public class CustomConfig {
  private static Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("WBJH-PlayerDummies");
  
  private static File dataFolder = plugin.getDataFolder();
  
  private static Logger logger = Logger.getLogger("WBJH-PlayerDummies");
  
  public static FileConfiguration get(String folder, String name) {
    File file;
    name = name.toLowerCase();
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
  
  public static ArrayList<FileConfiguration> getList(String folder) {
    File path = new File(dataFolder + File.separator + folder);
    String[] fileNames = path.list();
    ArrayList<FileConfiguration> fc_list = new ArrayList<>();
    for (String fileName : fileNames) {
      if (fileName.endsWith(".yml")) {
        FileConfiguration fc = get(folder, fileName.substring(0, fileName.lastIndexOf('.')));
        fc_list.add(fc);
      } 
    } 
    return fc_list;
  }
  
  public static void save(String folder, String name, FileConfiguration fileConfiguration) {
    File file;
    name = name.toLowerCase();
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
    name = name.toLowerCase();
    if (folder == null || folder == "") {
      file = new File(dataFolder, name + ".yml");
    } else {
      file = new File(dataFolder + File.separator + folder, name + ".yml");
    } 
    file.delete();
  }
  
  public static boolean has(String folder, String name) {
    File file;
    name = name.toLowerCase();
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
