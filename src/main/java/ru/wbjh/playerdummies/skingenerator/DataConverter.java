package ru.wbjh.playerdummies.skingenerator;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class DataConverter {
    public static String nameToTexture(String name, String version) {
        String textureRaw = null;
        if (version.equalsIgnoreCase("legacy")) {
            textureRaw = "{\"textures\" : {\"SKIN\" : {\"url\" : \"http://textures.minecraft.net/texture/" + name + "\"}}}";
        } else if (version.equalsIgnoreCase("eduheads")) {
            textureRaw = "{\"textures\" : {\"SKIN\" : {\"url\" : \"https://education.minecraft.net/wp-content/uploads/" + name + ".png\"}}}";
        }
        if (textureRaw == null) return null;
        return Base64.getEncoder().encodeToString(textureRaw.getBytes());
    }

    public static String minecraftUrlToName(String url) {
        return url.replace("http://textures.minecraft.net/texture/", "");
    }

    public static String textureToUrl(String texture) {
		if (texture == null) return null;
		byte[] decodedValue = Base64.getDecoder().decode(texture);
		String decoded = null;
		try {
			decoded = new String(decodedValue, StandardCharsets.UTF_8.toString());
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		JsonParser parser = new JsonParser();
		JsonObject rootObj = parser.parse(decoded).getAsJsonObject();
        return rootObj.getAsJsonObject("textures").getAsJsonObject("SKIN").get("url").getAsString();
	}
}
