package ru.melonhell.animatronics.utils;

import com.google.common.collect.ForwardingMultimap;
import lombok.experimental.UtilityClass;
import org.bukkit.entity.Player;

import java.util.Collection;

@UtilityClass
public class SkinUtils {
    public String getSkin(Player player) {
        try {
            Object profile = player.getClass().getMethod("getProfile").invoke(player);
            @SuppressWarnings("unchecked")
            ForwardingMultimap<String, ?> properties = (ForwardingMultimap<String, ?>) profile.getClass().getMethod("getProperties").invoke(profile);
            Collection<?> textures = properties.get("textures");
            for (Object o : textures) {
                return o.getClass().getMethod("getValue").invoke(o).toString();
            }
        } catch (Exception ignored) {
        }
        return null;
    }
}
