package ru.wbjh.playerdummies.objects.dummy.bodyparts;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.util.EulerAngle;
import ru.wbjh.library.nms.DoublePacketArmorStand;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.UUID;

public class Head {

	DoublePacketArmorStand entity;
	Location location;
	EulerAngle eulerAngle;

	public Head (Location loc) {
		construct(loc, new EulerAngle(0, 0, 0));
	}

	public Head (Location loc, EulerAngle angle) {
		construct(loc, angle);
	}

	void construct(Location loc, EulerAngle angle) {
		location = loc;
		eulerAngle = angle;

		Location spawn_pos = new Location(loc.getWorld(), 0, -1.5, 0).add(loc);

		entity = new DoublePacketArmorStand(spawn_pos);
		entity.setHeadPose(angle);
	}

	public void move(Location loc, EulerAngle angle) {
		location = loc;
		eulerAngle = angle;

		Location spawnLoc = new Location(loc.getWorld(), 0, -1.435, 0, (float) Math.toDegrees(angle.getY()), 0).add(loc);

		entity.setHeadPose(angle.setY(0));
		entity.teleport(spawnLoc);
	}

	public void remove() {
		entity.remove();
	}

	private ItemStack getCustomSkull(String url) {

		ItemStack head = new ItemStack(Material.PLAYER_HEAD);
		if (url.isEmpty()) return head;

		SkullMeta skullMeta = (SkullMeta) head.getItemMeta();
		GameProfile profile = new GameProfile(UUID.randomUUID(), null);

		profile.getProperties().put("textures", new Property("textures", url));

		try {
			Method mtd = skullMeta.getClass().getDeclaredMethod("setProfile", GameProfile.class);
			mtd.setAccessible(true);
			mtd.invoke(skullMeta, profile);
		} catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException ex) {
			ex.printStackTrace();
		}

		head.setItemMeta(skullMeta);

		return head;
	}

	public void setTexture(String texture) {
		entity.setItem("HEAD", getCustomSkull(texture));
	}
}
