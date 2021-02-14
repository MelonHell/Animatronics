package ru.wbjh.playerdummies.camera;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.RayTraceResult;
import ru.wbjh.library.nms.PacketArmorStand;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.funcs.MathShit;

import java.util.HashMap;
import java.util.Map;

public class Camera implements Listener {

	static class CameraData {
		public Location centerLocation;
		public PacketArmorStand chairEntity;
		public int task;
		public CameraData(Location centerLocation, PacketArmorStand chairEntity, int task) {
			this.centerLocation = centerLocation;
			this.chairEntity = chairEntity;
			this.task = task;
		}
		public void stopTask() {
			Bukkit.getScheduler().cancelTask(task);
		}
	}
	static Map<Player, CameraData> cameraDataMap = new HashMap<>();

	static Main plugin = Main.getPlugin(Main.class);

	static boolean isLocked(Player player) {
		CameraData cameraData = cameraDataMap.get(player);
		return cameraData != null;
	}

	@EventHandler
	public void playerMoveEvent(PlayerMoveEvent e) {
		CameraData cameraData = cameraDataMap.get(e.getPlayer());
		if (cameraData != null) cameraData.chairEntity.addPassenger(e.getPlayer());
	}

	@EventHandler
	public void playerJoinEvent(PlayerJoinEvent e) {
		if (isLocked(e.getPlayer())) unlockCamera(e.getPlayer());
	}

	@EventHandler
	public void playerInteractEvent(PlayerInteractEvent e) {
		if (isLocked(e.getPlayer())) e.setCancelled(true);
	}

	@EventHandler
	public void playerDropItemEvent(PlayerDropItemEvent e) {
		if (isLocked(e.getPlayer())) e.setCancelled(true);
	}

	public static void addEffects(Player player) {
		player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 20, 0, false, false, false));
		player.addPotionEffect(new PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, 20, 10, false, false, false));
		player.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 20, 10, false, false, false));
		player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_DIGGING, 20, 10, false, false, false));
		player.addPotionEffect(new PotionEffect(PotionEffectType.HUNGER, 10, 0, false, false, false));
	}

	public static void lockCameraEventFunc(Player player, Location location) {
		CameraData cameraData = cameraDataMap.get(player);
		if (cameraData == null) return;
		Location center = cameraData.centerLocation.clone();
		World world = center.getWorld();
		RayTraceResult rtr = world.rayTraceBlocks(center, player.getLocation().getDirection().multiply(-1), 5);
		double radius;
		if (rtr == null) radius = 5;
		else radius = center.distance(rtr.getHitPosition().toLocation(world));
		Location newLoc = MathShit.getCameraLoc(center, location.getYaw(), location.getPitch(), radius-1).add(0, -2, 0);
		cameraData.chairEntity.teleport(newLoc);
		addEffects(player);
	}

	public static void lockCamera(Player player, Location center) {
		PacketArmorStand chairEntity = new PacketArmorStand(center);
		chairEntity.stand.setSmall(true);
		int task = Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, () -> {
			lockCameraEventFunc(player, player.getLocation());
		}, 0, 2);
		cameraDataMap.put(player, new CameraData(center, chairEntity, task));
		chairEntity.addPassenger(player);
		Hider.hide(player);
	}

	public static void unlockCamera(Player player) {
		CameraData cameraData = cameraDataMap.get(player);
		cameraData.stopTask();
		cameraData.chairEntity.remove();
		cameraDataMap.remove(player);

		Hider.show(player);

		Bukkit.getScheduler().runTask(plugin, () -> {
			Location backLocation = cameraData.centerLocation.clone();
			backLocation.setYaw(player.getLocation().getYaw());
			backLocation.setPitch(player.getLocation().getPitch());
			player.teleport(backLocation);
		});
	}
}
