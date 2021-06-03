package ru.wbjh.playerdummies.armorstand;

import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;

public class DoubleArmorStand implements ArmorStand {

	boolean isFirst = true;
	ArmorStand armorStand1;
	ArmorStand armorStand2;

	public DoubleArmorStand(Location location) {
		armorStand1 = ArmorStand.create(location);
		armorStand2 = ArmorStand.create(location);
	}

	public void setArmPose(EulerAngle angle) {
		armorStand1.setArmPose(angle);
		armorStand2.setArmPose(angle);
	}

	public void setHeadPose(EulerAngle angle) {
		armorStand1.setHeadPose(angle);
		armorStand2.setHeadPose(angle);
	}

	public void setArmItem(ItemStack item) {
		armorStand1.setArmItem(item);
		armorStand2.setArmItem(item);
	}

	public void setHeadItem(ItemStack item) {
		armorStand1.setHeadItem(item);
		armorStand2.setHeadItem(item);
	}

	public void teleport(Location location) {
		armorStand1.setHidden(location, !isFirst);
		armorStand2.setHidden(location, isFirst);
		isFirst = !isFirst;
	}

	public void remove() {
		armorStand1.remove();
		armorStand2.remove();
	}

	public void setSmall(boolean small) {
		armorStand1.setSmall(small);
		armorStand2.setSmall(small);
	}

	@Override
	public void addPassenger(Entity entity) {
		// НЕ ЮЗАЕТСЯ
	}

	@Override
	public void setHidden(Location location, boolean isHidden) {
		// НЕ ЮЗАЕТСЯ
	}
}
