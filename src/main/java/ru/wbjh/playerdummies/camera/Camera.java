package ru.wbjh.playerdummies.camera;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.*;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.spigotmc.event.entity.EntityDismountEvent;
import ru.wbjh.packetarmorstandapi.armorstands.SingleArmorStand;
import ru.wbjh.packetarmorstandapi.data.ArmorStandMetadata;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.funcs.MathShit;
import ru.wbjh.playerdummies.funcs.RayTrace;

import java.util.HashMap;
import java.util.Map;

public class Camera implements Listener {

	@RequiredArgsConstructor
	public static class CameraData {
		final Location centerLocation;
		final Location backLocation;
		final SingleArmorStand chairEntity;
		final int task;
		@Setter
		@Getter
		boolean stopOnShift = false;
		@Setter
		@Getter
		Runnable runOnShift = () -> {
		};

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


//	@EventHandler
//	public void EntityDismountEvent(EntityDismountEvent event) {
//		if (!(event.getEntity() instanceof Player)) return;
//		Player player = (Player) event.getEntity();
//		Bukkit.getLogger().info("EntityDismountEvent " + player.getName());
//	}
//
//	@EventHandler
//	public void PlayerToggleSneakEvent(PlayerToggleSneakEvent event) {
//		Player player = event.getPlayer();
//		Bukkit.getLogger().info("PlayerToggleSneakEvent " + player.getName());
//	}

//	@EventHandler
//	public void EntityDismountEvent(EntityDismountEvent event) {
//		Bukkit.getLogger().info("EntityDismountEvent");
//		if (!(event.getEntity() instanceof Player)) return;
//		Player player = (Player) event.getEntity();
//		CameraData cameraData = cameraDataMap.get(player);
//		if (cameraData == null) return;
//		if (cameraData.stopOnShift) unlockCamera(player);
//		cameraData.runOnShift.run();
//	}

//	@EventHandler
//	public void PlayerToggleSneakEvent(PlayerToggleSneakEvent event) {
//		if (!event.isSneaking()) return;
//		CameraData cameraData = cameraDataMap.get(event.getPlayer());
//		if (cameraData == null) return;
//		if (cameraData.stopOnShift) unlockCamera(event.getPlayer());
//		cameraData.runOnShift.run();
//	}

	@EventHandler
	public void playerMoveEvent(PlayerMoveEvent e) {
		CameraData cameraData = cameraDataMap.get(e.getPlayer());
		if (cameraData == null) return;
		if (cameraData.stopOnShift) return;
		cameraData.chairEntity.setPassengers(new Player[]{e.getPlayer()});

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
		player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 20, 0, false, false));
		player.addPotionEffect(new PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, 20, 10, false, false));
		player.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 20, 10, false, false));
		player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_DIGGING, 20, 10, false, false));
	}

	public static void lockCameraEventFunc(Player player, Location location) {
		CameraData cameraData = cameraDataMap.get(player);
		if (cameraData == null) return;
		Location center = cameraData.centerLocation.clone();
		Double radius;
		radius = RayTrace.worldRayTraceBlocks(center, player.getLocation().getDirection().multiply(-1), 5);
		if (radius == null) radius = 5.0;
		Location newLoc = MathShit.getCameraLoc(center, location.getYaw(), location.getPitch(), radius - 1).add(0, -2, 0);
		cameraData.chairEntity.teleport(newLoc);
		addEffects(player);
	}

	public static CameraData lockCamera(Player player, Location center) {
		ArmorStandMetadata meta = new ArmorStandMetadata();
		meta.setSmall(true);
		meta.setInvisible(true);
		SingleArmorStand chairEntity = new SingleArmorStand(center, meta);
		int task = Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, () -> {
			lockCameraEventFunc(player, player.getLocation());
		}, 0, 2);
		CameraData cameraData = new CameraData(center, player.getLocation().clone(), chairEntity, task);
		cameraDataMap.put(player, cameraData);
		chairEntity.setPassengers(new Player[]{player});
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
