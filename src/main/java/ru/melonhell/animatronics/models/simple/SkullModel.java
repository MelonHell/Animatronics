package ru.melonhell.animatronics.models.simple;

import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.utils.HeadUtils;
import ru.melonhell.packetstandlib.armorstands.IPacketStand;
import ru.melonhell.packetstandlib.armorstands.MultiArmorStand;
import ru.melonhell.packetstandlib.model.Model;

public class SkullModel implements ISkullModel {

	private final IPacketStand entity;
	@Getter
	private String texture;

	public SkullModel(Model model, Location location, EulerAngle eulerAngle) {
		StandPos standPos = generatePos(eulerAngle);
		entity = new MultiArmorStand(model, standPos.getNewLocation(location));
		entity.getMetadata().setInvisible(true);
		entity.getMetadata().setHeadPose(standPos.getRotation());
		entity.getMetadata().setMarker(true);
		entity.getMetadata().setBasePlate(false);
		entity.getEquipment().setItemWithoutPacket(EquipmentSlot.HEAD, new ItemStack(Material.PLAYER_HEAD));
		entity.spawn();
	}

	public StandPos generatePos(EulerAngle eulerAngle) {
		float yaw = (float) Math.toDegrees(eulerAngle.getY());
		Vector position = new Vector(0, -1.435, 0);
		return new StandPos(position, eulerAngle.setY(0), yaw);
	}

	@Override
	public void teleport(Location location, EulerAngle eulerAngle) {
		StandPos standPos = generatePos(eulerAngle);
		entity.getMetadata().setHeadPose(standPos.getRotation());
		entity.setMetadata();
		entity.teleport(standPos.getNewLocation(location));
	}

	@Override
	public void setTexture(String texture) {
		this.texture = texture;
		entity.getEquipment().setItemWithoutPacket(EquipmentSlot.HEAD, HeadUtils.getHead(texture, null, null, null));
		entity.setEquipment();
	}

	@Override
	public void remove() {

	}
}
