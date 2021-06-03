package ru.wbjh.playerdummies.armorstand;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.funcs.Scheduler;

public class FiveTpArmorStand implements ArmorStand {

	int n = 5;
	ArmorStand[] armorStands = new ArmorStand[n];
	int index = 0;
	ItemStack armItem = new ItemStack(Material.AIR);
	ItemStack headItem = new ItemStack(Material.AIR);

	public FiveTpArmorStand(Location location) {
		for (int i = 0; i < armorStands.length; i++) {
			armorStands[i] = ArmorStand.create(location);
//			armorStands[i].setHidden(location, true);
		}
	}

	public void setArmPose(EulerAngle angle) {
		for (ArmorStand armorStand : armorStands) {
			armorStand.setArmPose(angle);
		}
	}

	public void setHeadPose(EulerAngle angle) {
		for (ArmorStand armorStand : armorStands) {
			armorStand.setHeadPose(angle);
		}
	}

	public void setArmItem(ItemStack item) {
		armItem = item;
		for (ArmorStand armorStand : armorStands) {
//			armorStand.setArmItem(item);
		}
	}

	public void setHeadItem(ItemStack item) {
		headItem = item;
		for (ArmorStand armorStand : armorStands) {
//			armorStand.setHeadItem(item);
		}
	}

	public void teleport(Location location) {
		index++;
		if (index == n) index = 0;
		armorStands[index].teleport(location);
		int indexFinal = index;
		Scheduler.delayed(()-> {
			armorStands[indexFinal].setArmItem(armItem);
			armorStands[indexFinal].setHeadItem(headItem);
//			armorStands[indexFinal].updateEquipment();
		}, 3);
		Scheduler.delayed(()-> {
			armorStands[indexFinal].setArmItem(new ItemStack(Material.AIR));
			armorStands[indexFinal].setHeadItem(new ItemStack(Material.AIR));
//			armorStands[indexFinal].updateEquipment();
		}, 5);
	}

	public void remove() {
		for (ArmorStand armorStand : armorStands) {
			armorStand.remove();
		}
	}

	public void setSmall(boolean small) {
		for (ArmorStand armorStand : armorStands) {
			armorStand.setSmall(small);
		}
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
