package ru.wbjh.playerdummies.skinsrestorer;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;
import ru.wbjh.playerdummies.skingenerator.DataConverter;

public class GetSkinV2 {
  public static String getSkin(Player player) {
    CraftPlayer craftPlayer = (CraftPlayer)player;
    GameProfile profile = craftPlayer.getProfile();
    Property property = profile.getProperties().get("textures").iterator().next();
    String value = property.getValue();
    String url = DataConverter.TextureToUrl(value);
    return url;
  }
}
