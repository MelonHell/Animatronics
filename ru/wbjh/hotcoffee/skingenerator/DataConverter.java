package ru.wbjh.hotcoffee.skingenerator;

import java.util.Base64;
import org.mineskin.data.Skin;

public class DataConverter {
  public static String skinToData(Skin skin) {
    return skin.data.texture.url.replace("http://textures.minecraft.net/texture/", "");
  }
  
  public static String dataToUrl(String short_url) {
    return "http://textures.minecraft.net/texture/" + short_url;
  }
  
  public static String dataToTexture(String short_url) {
    String texture = "{\"textures\" : {\"SKIN\" : {\"url\" : \"http://textures.minecraft.net/texture/" + short_url + "\"}}}";
    String encoded = Base64.getEncoder().encodeToString(texture.getBytes());
    return encoded;
  }
  
  public static String nameToUrl(String name) {
    return "https://minotar.net/skin/" + name;
  }
}
