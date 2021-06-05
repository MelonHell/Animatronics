package ru.wbjh.playerdummies.objects.dummy.bodyparts;

import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import ru.wbjh.library.utils.HeadUtils;
import ru.wbjh.packetarmorstandapi.armorstands.PentaArmorStand;
import ru.wbjh.packetarmorstandapi.armorstands.SimpleArmorStand;
import ru.wbjh.packetarmorstandapi.data.ArmorStandEquipment;
import ru.wbjh.packetarmorstandapi.data.ArmorStandMetadata;

public class Head {

	SimpleArmorStand entity;
	Location location;
	EulerAngle eulerAngle;

	public Head(Location loc) {
		construct(loc, new EulerAngle(0, 0, 0));
	}

	public Head(Location loc, EulerAngle angle) {
		construct(loc, angle);
	}

	void construct(Location loc, EulerAngle angle) {
		location = loc;
		eulerAngle = angle;

		Location spawn_pos = new Location(loc.getWorld(), 0, -1.5, 0).add(loc);

		ArmorStandMetadata meta = new ArmorStandMetadata();
		meta.setInvisible(true);
		meta.setHeadPose(angle);

		entity = new PentaArmorStand(spawn_pos, meta);
	}

	public void move(Location loc, EulerAngle angle) {
		location = loc;
		eulerAngle = angle;

		Location spawnLoc = new Location(loc.getWorld(), 0, -1.435, 0, (float) Math.toDegrees(angle.getY()), 0).add(loc);

//		entity.setHeadPose(angle.setY(0));
		ArmorStandMetadata meta = entity.getMetadata();
		meta.setHeadPose(angle.setY(0));
		entity.setMetadata(meta);
		entity.teleport(spawnLoc);
	}

	public void remove() {
		entity.remove();
	}

	public void setTexture(String texture) {
		ArmorStandEquipment equipment = entity.getEquipment();
		equipment.setHelmetItem(HeadUtils.getHead(texture));
		entity.setEquipment(equipment);
	}
}
