package ru.wbjh.playerdummies.skingenerator;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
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
  
  public static String TextureToUrl(String texture) {
    if (texture == null)
      return null; 
    byte[] decodedValue = Base64.getDecoder().decode(texture);
    String decoded = null;
    try {
      decoded = new String(decodedValue, StandardCharsets.UTF_8.toString());
    } catch (UnsupportedEncodingException e) {
      e.printStackTrace();
    } 
    JsonParser parser = new JsonParser();
    JsonObject rootObj = parser.parse(decoded).getAsJsonObject();
    String url = rootObj.getAsJsonObject("textures").getAsJsonObject("SKIN").get("url").getAsString();
    return url;
  }
}
