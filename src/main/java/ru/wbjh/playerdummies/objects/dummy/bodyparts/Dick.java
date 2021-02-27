package ru.wbjh.playerdummies.objects.dummy.bodyparts;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import ru.wbjh.library.nms.PacketArmorStand;
import ru.wbjh.playerdummies.funcs.MathShit;

public class Dick {

	PacketArmorStand entity;
	Location location;
	EulerAngle eulerAngle;

	public Dick (Location loc) {
		construct(loc, new EulerAngle(0, 0, 0));
	}

	public Dick (Location loc, EulerAngle angle) {
		construct(loc, angle);
	}

	void construct(Location loc, EulerAngle angle) {
		angle = angle.add(Math.toRadians(90), 0, 0);
		location = loc;
		eulerAngle = angle;
		EulerAngle head_angle = new EulerAngle(angle.getX()+Math.toRadians(-60), angle.getY(), angle.getZ());

		Location spawn_pos = loc.clone().add(MathShit.polarRotate3D(0, (-6.88+3)/32f, 4.72/32f, angle)).add(0, -0.703125, 0);
		//Location spawn_pos = PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0f, (-6.88+3)/32f, 4.72/32f), angle).add(loc).add(0, -0.703125, 0);

		entity = new PacketArmorStand(spawn_pos);
		entity.stand.setSmall(true);
		entity.setItem("HEAD", new ItemStack(Material.END_ROD));
		entity.setHeadPose(head_angle);
	}

	public void move(Location loc, EulerAngle angle) {
		angle = angle.add(Math.toRadians(90), 0, 0);
		location = loc;
		eulerAngle = angle;

		Location spawnLoc = loc.clone().add(MathShit.polarRotate3D(0, (-6.88+3)/32f, 4.72/32f, angle)).add(0, -0.703125, 0);
		//Location spawnLoc = PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0f, (-6.88+3)/32f, 4.72/32f), angle).add(loc).add(0, -0.703125, 0);
		EulerAngle head_angle = new EulerAngle(angle.getX()+Math.toRadians(-60), angle.getY(), angle.getZ());

		entity.setHeadPose(head_angle);
		entity.teleport(spawnLoc);
	}

	public void remove() {
		entity.remove();
	}
}
