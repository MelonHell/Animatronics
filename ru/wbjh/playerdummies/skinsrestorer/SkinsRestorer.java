package ru.wbjh.playerdummies.skinsrestorer;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

public class SkinsRestorer {
  private static Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("SkinsRestorer");
  
  private static File dataFolder = plugin.getDataFolder();
  
  private static String getPlayerFileData(String name) {
    name = name.toLowerCase();
    File playerFile = new File(dataFolder + File.separator + "Players" + File.separator + name + ".player");
    try {
      if (!playerFile.exists())
        return null; 
      BufferedReader buf = new BufferedReader(new FileReader(playerFile));
      String skin = null;
      String line;
      if ((line = buf.readLine()) != null)
        skin = line; 
      buf.close();
      return skin;
    } catch (IOException var6) {
      var6.printStackTrace();
      return null;
    } 
  }
  
  public static String getPlayerSkinName(String name) {
    name = name.toLowerCase();
    String skin = getPlayerFileData(name);
    if (skin == null)
      return null; 
    skin = skin.toLowerCase();
    String skin2 = getPlayerFileData(skin);
    if (skin2 != null)
      skin = skin2.toLowerCase(); 
    File skinFile = new File(dataFolder + File.separator + "Skins" + File.separator + skin + ".skin");
    if (skinFile.exists())
      return skin; 
    skin = " " + skin;
    skinFile = new File(dataFolder + File.separator + "Skins" + File.separator + skin + ".skin");
    if (skinFile.exists())
      return skin; 
    return null;
  }
  
  public static String getSkinTexture(String skin) {
    skin = skin.toLowerCase();
    File skinFile = new File(dataFolder + File.separator + "Skins" + File.separator + skin + ".skin");
    try {
      if (!skinFile.exists())
        return null; 
      BufferedReader buf = new BufferedReader(new FileReader(skinFile));
      String value = null;
      String line;
      if ((line = buf.readLine()) != null)
        value = line; 
      buf.close();
      return value;
    } catch (Exception var10) {
      return null;
    } 
  }
}
