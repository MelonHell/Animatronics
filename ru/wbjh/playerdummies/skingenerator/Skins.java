package ru.wbjh.playerdummies.skingenerator;

import ru.wbjh.playerdummies.callbacks.SkinGeneratorCallback;
import ru.wbjh.playerdummies.configs.CustomConfig;

public class Skins {
  public static boolean has(String name) {
    return CustomConfig.has("skins", name.toLowerCase());
  }
  
  public static void setByName(String name, SkinGeneratorCallback callback) {
    name = name.toLowerCase();
    if (!has(name)) {
      SkinGenerator.generateSkinFile(name, DataConverter.nameToUrl(name), callback);
    } else {
      callback.done();
    } 
  }
}
