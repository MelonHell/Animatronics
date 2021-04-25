package ru.wbjh.playerdummies.armorstand;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.armorstand.versions.v1_12_R1;
import ru.wbjh.playerdummies.armorstand.versions.v1_16_R3;

public interface ArmorStand {
	void setArmPose(EulerAngle angle);

	void setHeadPose(EulerAngle angle);

	void setArmItem(ItemStack item);

	void setHeadItem(ItemStack item);

	void teleport(Location location);

	void remove();

	void setSmall(boolean small);

	void addPassenger(Entity entity);

	void setHidden(Location location, boolean isHidden);

	static ArmorStand create(Location location) {
		final String PATH = Bukkit.getServer().getClass().getPackage().getName();
		final String VERSION = PATH.substring(PATH.lastIndexOf(".") + 1);
		if (VERSION.equals("v1_12_R1")) {
			return new v1_12_R1(location);
		} else if (VERSION.equals("v1_16_R3")) {
			return new v1_16_R3(location);
		}
		return null;
	}
}
