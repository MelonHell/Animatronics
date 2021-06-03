package ru.wbjh.playerdummies.armorstand.versions;

import net.minecraft.server.v1_12_R1.*;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_12_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.armorstand.ArmorStand;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class v1_12_R1 implements ArmorStand {

	public EntityArmorStand stand;

	PacketPlayOutSpawnEntityLiving packetSpawn;
	PacketPlayOutEntityDestroy packetDestroy;
	Map<EnumItemSlot, PacketPlayOutEntityEquipment> equipmentMap = new HashMap<>();

	private void sendPacket(Packet packet) {
		Bukkit.getOnlinePlayers().forEach(player -> ((CraftPlayer) player).getHandle().playerConnection.sendPacket(packet));
	}

	private void sendPacket(Packet packet, Location location) {

		Bukkit.getOnlinePlayers().forEach(player -> {
			if (player.getLocation().getWorld().equals(location.getWorld()) && player.getLocation().distance(location) < 32) {
				((CraftPlayer) player).getHandle().playerConnection.sendPacket(packet);
			}
		});
	}

	private EntityArmorStand create(Location loc) {
		EntityArmorStand newStand = new EntityArmorStand(((CraftWorld) loc.getWorld()).getHandle());
		newStand.setLocation(loc.getX(), loc.getY(), loc.getZ(), loc.getYaw(), loc.getPitch());
		newStand.setArms(true);
		newStand.setSilent(true);
		newStand.setNoGravity(true);
		newStand.setInvisible(true);
		newStand.setMarker(true);
		try {
			Field field = EntityArmorStand.class.getDeclaredField("bB");
			field.setAccessible(true);
			field.set(newStand, 2039583);
		} catch (IllegalAccessException | NoSuchFieldException e) {
			e.printStackTrace();
		}
		return newStand;
	}

	public v1_12_R1(Location loc) {
		stand = create(loc);

		packetSpawn = new PacketPlayOutSpawnEntityLiving(stand);
		packetDestroy = new PacketPlayOutEntityDestroy(stand.getId());

		sendPacket(packetSpawn, loc);
	}

	@Override
	public void setArmPose(EulerAngle angle) {
		stand.setRightArmPose(new Vector3f((float) Math.toDegrees(angle.getX()), (float) Math.toDegrees(angle.getY()), (float) Math.toDegrees(angle.getZ())));
	}

	@Override
	public void setHeadPose(EulerAngle angle) {
		stand.setHeadPose(new Vector3f((float) Math.toDegrees(angle.getX()), (float) Math.toDegrees(angle.getY()), (float) Math.toDegrees(angle.getZ())));
	}

	@Override
	public void setArmItem(org.bukkit.inventory.ItemStack item) {
		setItem("MAINHAND", item);
	}

	@Override
	public void setHeadItem(org.bukkit.inventory.ItemStack item) {
		setItem("HEAD", item);
	}

	public void setItem(String slot, org.bukkit.inventory.ItemStack itemStack) {
		EnumItemSlot eSlot = EnumItemSlot.valueOf(slot);
		PacketPlayOutEntityEquipment packetEquipment = new PacketPlayOutEntityEquipment(stand.getId(), eSlot, CraftItemStack.asNMSCopy(itemStack));
		equipmentMap.put(eSlot, packetEquipment);
		sendPacket(packetEquipment, stand.getBukkitEntity().getLocation());
	}

	@Override
	public void teleport(Location loc) {
		stand.setLocation(loc.getX(), loc.getY(), loc.getZ(), loc.getYaw(), loc.getPitch());
		sendPacket(new PacketPlayOutEntityTeleport(stand), loc);
	}

	@Override
	public void remove() {
		sendPacket(packetDestroy);
	}

	@Override
	public void setSmall(boolean small) {
		stand.setSmall(small);
	}

	@Override
	public void addPassenger(Entity entity) {
		net.minecraft.server.v1_12_R1.Entity nms_entity = ((CraftEntity) entity).getHandle();
		if (!stand.passengers.contains(nms_entity)) stand.passengers.add(nms_entity);
		PacketPlayOutMount packet = new PacketPlayOutMount(stand);
		sendPacket(packet, stand.getBukkitEntity().getLocation());
	}

	@Override
	public void setHidden(Location location, boolean isHidden) {
		if (isHidden) {
			stand.setLocation(location.getX(), location.getY(), location.getZ(), location.getYaw(), location.getPitch());
			packetSpawn = new PacketPlayOutSpawnEntityLiving(stand);
			sendPacket(packetSpawn, location);
		} else {
			equipmentMap.forEach((enumItemSlot, packetPlayOutEntityEquipment) -> sendPacket(packetPlayOutEntityEquipment, location));
		}
	}
}
