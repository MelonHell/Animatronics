package ru.melonhell.animatronics.camera;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.*;
import org.bukkit.plugin.Plugin;
import ru.spliterash.splib.packetStand.domain.PacketEntityService;
import ru.spliterash.splib.packetStand.domain.input.PacketStandInputEvent;
import ru.spliterash.splib.packetStand.domain.whoSee.AllWhoSee;
import ru.spliterash.springspigot.listener.SpigotListener;

import java.util.HashMap;
import java.util.Map;

@RequiredArgsConstructor
@SpigotListener
public class CameraManager implements Listener {

    private final Plugin plugin;
    private final Hider hider;
    private final PacketEntityService packetEntityService;
    Map<Player, Camera> playerCameraMap = new HashMap<>();

    public boolean isLocked(Player player) {
        return playerCameraMap.containsKey(player);
    }

    public Camera lock(Player player, Location center) {
        if (playerCameraMap.containsKey(player)) {
            playerCameraMap.get(player).stop();
            playerCameraMap.remove(player);
        }
        Camera camera = new Camera(player, center, player.getLocation(), plugin, hider, packetEntityService.createGroup(player.getLocation(), new AllWhoSee()));
        playerCameraMap.put(player, camera);
        camera.run();
        return camera;
    }

    public void unlock(Player player) {
        if (playerCameraMap.containsKey(player)) {
            playerCameraMap.get(player).stop();
            playerCameraMap.remove(player);
        }
    }

//	@EventHandler
//	public void onPlayerMove(PlayerMoveEvent event) {
//		LegacyCamera.CameraData cameraData = cameraDataMap.get(event.getPlayer());
//		if (cameraData == null) return;
//		if (cameraData.stopOnShift) return;
//		cameraData.chairEntity.setPassengers(new Player[]{event.getPlayer()});
//	}

	@EventHandler
	public void onInput(PacketStandInputEvent event) {
		if (isLocked(event.getPlayer())) {
			if (event.getMovementInput().isSneak()) {
				Camera camera = playerCameraMap.get(event.getPlayer());
				camera.getRunOnShift().run();
			}
		}
	}

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        if (isLocked(event.getPlayer())) {
            playerCameraMap.get(event.getPlayer()).getRunOnQuit().run();
            unlock(event.getPlayer());
        };
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (isLocked(event.getPlayer())) unlock(event.getPlayer());
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (isLocked(event.getPlayer())) event.setCancelled(true);
    }

    @EventHandler
    public void onPlayerDropItem(PlayerDropItemEvent event) {
        if (isLocked(event.getPlayer())) event.setCancelled(true);
    }

    @EventHandler
    public void onScroll(PlayerItemHeldEvent event) {
        if (!isLocked(event.getPlayer())) return;
        int oldSlot = event.getPreviousSlot();
        int newSlot = event.getNewSlot();
        int addSlot = newSlot - oldSlot;
        if (addSlot > 4) addSlot -= 9;
        else if (addSlot < -4) addSlot += 9;
        Camera camera = playerCameraMap.get(event.getPlayer());
        camera.setMaxRadius(Math.min(16, Math.max(2, camera.getMaxRadius() + addSlot)));
    }
}
