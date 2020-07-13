package ru.wbjh.playerdummies.configs;

import org.bukkit.configuration.file.FileConfiguration;

public class MessagesConfig {
  public static String get(String key, String r0, String r1, String r2, String r3, String r4) {
    return get(key, r0, r1, r2, r3).replace("{4}", r4);
  }
  
  public static String get(String key, String r0, String r1, String r2, String r3) {
    return get(key, r0, r1, r2).replace("{3}", r3);
  }
  
  public static String get(String key, String r0, String r1, String r2) {
    return get(key, r0, r1).replace("{2}", r2);
  }
  
  public static String get(String key, String r0, String r1) {
    return get(key, r0).replace("{1}", r1);
  }
  
  public static String get(String key, String r0) {
    return get(key).replace("{0}", r0);
  }
  
  public static String get(String key) {
    FileConfiguration fc = CustomConfig.get(null, "messages");
    return fc.getString(key);
  }
}
