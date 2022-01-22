package ru.melonhell.playerdummies.legacy.wbjhlib;

import com.google.common.collect.ForwardingMultimap;
import org.bukkit.entity.Player;

import java.util.Collection;

@Deprecated
public class SkinUtils {
	public static String getSkin(Player player) {
		try {
			Object profile = player.getClass().getMethod("getProfile").invoke(player);
			//noinspection unchecked
			ForwardingMultimap<String, ?> properties = (ForwardingMultimap<String, ?>) profile.getClass().getMethod("getProperties").invoke(profile);
			Collection<?> textures = properties.get("textures");
			for (Object o : textures) {
				return o.getClass().getMethod("getValue").invoke(o).toString();
			}
		} catch (Exception ignored) {}
		return null;
	}
}
