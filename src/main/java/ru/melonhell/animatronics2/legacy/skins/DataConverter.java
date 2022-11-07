package ru.melonhell.animatronics2.legacy.skins;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.springframework.stereotype.Component;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Component
public class DataConverter {
    public String nameToTexture(String name) {
        String textureRaw = "{\"textures\" : {\"SKIN\" : {\"url\" : \"http://textures.minecraft.net/texture/" + name + "\"}}}";
        return Base64.getEncoder().encodeToString(textureRaw.getBytes());
    }

    public String minecraftUrlToName(String url) {
        return url.replace("http://textures.minecraft.net/texture/", "");
    }

    public String textureToUrl(String texture) {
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
