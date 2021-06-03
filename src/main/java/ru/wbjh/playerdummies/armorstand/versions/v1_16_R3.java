package ru.wbjh.playerdummies.armorstand.versions;

import com.mojang.datafixers.util.Pair;
import net.minecraft.server.v1_16_R3.*;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_16_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.armorstand.ArmorStand;

import java.util.ArrayList;
import java.util.List;

public class v1_16_R3 implements ArmorStand {

	public EntityArmorStand stand;

	PacketPlayOutSpawnEntityLiving packetSpawn;
	PacketPlayOutEntityMetadata packetData;
	PacketPlayOutEntityDestroy packetDestroy;
	PacketPlayOutEntityEquipment packetEquipment;
	final List<Pair<EnumItemSlot, ItemStack>> equipmentList = new ArrayList<>();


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
		EntityArmorStand newStand = new EntityArmorStand(EntityTypes.ARMOR_STAND, ((CraftWorld) loc.getWorld()).getHandle());
		newStand.setLocation(loc.getX(), loc.getY(), loc.getZ(), loc.getYaw(), loc.getPitch());
		newStand.setArms(true);
		newStand.setSilent(true);
		newStand.setNoGravity(true);
		newStand.setInvisible(true);
		newStand.setMarker(true);
		newStand.disabledSlots = 2039583;
		return newStand;
	}

	public v1_16_R3(Location loc) {
		stand = create(loc);

		packetSpawn = new PacketPlayOutSpawnEntityLiving(stand);
		packetData = new PacketPlayOutEntityMetadata(stand.getId(), stand.getDataWatcher(), false);
		packetDestroy = new PacketPlayOutEntityDestroy(stand.getId());

		sendPacket(packetSpawn, loc);
		sendPacket(packetData, loc);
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
		equipmentList.add(new Pair<>(eSlot, CraftItemStack.asNMSCopy(itemStack)));

		packetEquipment = new PacketPlayOutEntityEquipment(stand.getId(), equipmentList);
		sendPacket(packetEquipment, stand.getBukkitEntity().getLocation());
	}

	@Override
	public void teleport(Location loc) {
		stand.setLocation(loc.getX(), loc.getY(), loc.getZ(), loc.getYaw(), loc.getPitch());
		sendPacket(new PacketPlayOutEntityTeleport(stand), loc);
		packetData = new PacketPlayOutEntityMetadata(stand.getId(), stand.getDataWatcher(), true);
		sendPacket(packetData, loc);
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
		net.minecraft.server.v1_16_R3.Entity nms_entity = ((CraftEntity) entity).getHandle();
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
			packetData = new PacketPlayOutEntityMetadata(stand.getId(), stand.getDataWatcher(), true);
			sendPacket(packetData, location);
		} else {
			sendPacket(packetEquipment, location);
		}
	}
}
