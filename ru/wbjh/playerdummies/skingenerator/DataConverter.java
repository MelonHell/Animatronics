package ru.wbjh.playerdummies.skingenerator;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.libs.org.apache.commons.io.IOUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.JSONValue;
import org.mineskin.data.Skin;
import ru.wbjh.playerdummies.skinsrestorer.SkinsRestorer;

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
  
  public static String nameToUuid(String name) {
    String url = "https://api.mojang.com/users/profiles/minecraft/" + name;
    try {
      String UUIDJson = IOUtils.toString(new URL(url));
      if (UUIDJson.isEmpty())
        return "invalid name"; 
      JSONObject UUIDObject = (JSONObject)JSONValue.parseWithException(UUIDJson);
      return UUIDObject.get("id").toString();
    } catch (IOException|org.json.simple.parser.ParseException e) {
      e.printStackTrace();
      return "error";
    } 
  }
  
  public static String uuidToTexture(String uuid) {
    String url = "https://sessionserver.mojang.com/session/minecraft/profile/" + uuid;
    try {
      String skinJson = IOUtils.toString(new URL(url));
      if (skinJson.isEmpty())
        return "invalid name"; 
      JSONObject skinObject = (JSONObject)JSONValue.parseWithException(skinJson);
      JSONArray properties = (JSONArray)skinObject.get("properties");
      JSONObject zero = (JSONObject)properties.get(0);
      return (String)zero.get("value");
    } catch (IOException|org.json.simple.parser.ParseException e) {
      e.printStackTrace();
      return "error";
    } 
  }
  
  public static String skinsRestorerUrl(String name) {
    String skinUrl;
    name = name.toLowerCase();
    String skinName = SkinsRestorer.getPlayerSkinName(name);
    if (skinName != null) {
      skinUrl = TextureToUrl(SkinsRestorer.getSkinTexture(skinName));
    } else {
      skinUrl = nameToUrl(name);
    } 
    return skinUrl;
  }
  
  public static String nameToUrl(String name) {
    String uuid = nameToUuid(name);
    Bukkit.getLogger().info(uuid);
    if (uuid.equals("error"))
      return null; 
    String texture = uuidToTexture(uuid);
    if (texture.equals("error"))
      return null; 
    return TextureToUrl(texture);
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
