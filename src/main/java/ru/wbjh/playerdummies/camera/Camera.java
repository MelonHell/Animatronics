package ru.wbjh.playerdummies.camera;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.*;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.RayTraceResult;
import ru.wbjh.library.nms.PacketArmorStand;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.funcs.MathShit;

import java.util.HashMap;
import java.util.Map;

public class Camera implements Listener {

	@RequiredArgsConstructor
	public static class CameraData {
		final Location centerLocation;
		final Location backLocation;
		final PacketArmorStand chairEntity;
		final int task;
		@Setter
		@Getter
		boolean stopOnShift = false;
		@Setter
		@Getter
		Runnable runOnShift = () -> {};
 		public void stopTask() {
			Bukkit.getScheduler().cancelTask(task);
		}
	}
	static Map<Player, CameraData> cameraDataMap = new HashMap<>();

	static Main plugin = Main.getPlugin(Main.class);

	public static boolean isLocked(Player player) {
		CameraData cameraData = cameraDataMap.get(player);
		return cameraData != null;
	}

	@EventHandler
	public void playerToggleSneakEvent(PlayerToggleSneakEvent e) {
		if (!e.isSneaking()) return;
		CameraData cameraData = cameraDataMap.get(e.getPlayer());
		if (cameraData == null) return;
		if (cameraData.stopOnShift) unlockCamera(e.getPlayer());
		cameraData.runOnShift.run();
	}

	@EventHandler
	public void playerMoveEvent(PlayerMoveEvent e) {
		CameraData cameraData = cameraDataMap.get(e.getPlayer());
		if (cameraData == null) return;
		if (cameraData.stopOnShift) return;
		cameraData.chairEntity.addPassenger(e.getPlayer());

	}

	@EventHandler
	public void playerQuitEvent(PlayerQuitEvent e) {
		if (isLocked(e.getPlayer())) unlockCamera(e.getPlayer());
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

	public static CameraData lockCamera(Player player, Location center) {
		PacketArmorStand chairEntity = new PacketArmorStand(center);
		chairEntity.stand.setSmall(true);
		int task = Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, () -> {
			lockCameraEventFunc(player, player.getLocation());
		}, 0, 2);
		CameraData cameraData = new CameraData(center, player.getLocation().clone(), chairEntity, task);
		cameraDataMap.put(player, cameraData);
		chairEntity.addPassenger(player);
		Hider.hide(player);
		return cameraData;
	}

	public static void unlockCamera(Player player) {
		CameraData cameraData = cameraDataMap.get(player);
		if (cameraData == null) return;
		cameraData.stopTask();
		cameraData.chairEntity.remove();
		cameraDataMap.remove(player);

		Hider.show(player);

		Bukkit.getScheduler().runTask(plugin, () -> {
			player.teleport(cameraData.backLocation);
		});
	}
}
