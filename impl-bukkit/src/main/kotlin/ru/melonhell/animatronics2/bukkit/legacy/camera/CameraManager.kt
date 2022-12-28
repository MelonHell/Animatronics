package ru.melonhell.animatronics2.bukkit.legacy.camera

import org.bukkit.Location
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.*
import org.bukkit.event.vehicle.VehicleMoveEvent
import org.bukkit.plugin.Plugin
import ru.melonhell.meloncore.entitylib.EntityLibService
import ru.melonhell.meloncore.entitylib.impl.citizens.CitizensEntityFactory
import ru.melonhell.meloncore.entitylib.input.PlayerSteerVehicleEvent
import ru.melonhell.nmsentitylib.NmsEntityLib
import ru.spliterash.springspigot.listener.SpigotListener

@SpigotListener
class CameraManager(
    private val plugin: Plugin,
    private val hider: Hider,
    private val nmsEntityLib: NmsEntityLib
) : Listener {
    var playerCameraMap: MutableMap<Player, Camera> = HashMap()
    fun isLocked(player: Player): Boolean {
        return playerCameraMap.containsKey(player)
    }

    fun lock(player: Player, center: Location): Camera {
        if (playerCameraMap.containsKey(player)) {
            playerCameraMap[player]!!.stop()
            playerCameraMap.remove(player)
        }
        val camera = Camera(player, center, player.location, plugin, hider, nmsEntityLib)
        playerCameraMap[player] = camera
        camera.run()
        return camera
    }

    fun unlock(player: Player) {
        if (playerCameraMap.containsKey(player)) {
            playerCameraMap[player]!!.stop()
            playerCameraMap.remove(player)
        }
    }

    @EventHandler
    fun onInput(event: PlayerSteerVehicleEvent) {
        if (isLocked(event.player)) {
            if (event.movementInput.isSneak) {
                playerCameraMap[event.player]!!.runOnShift.run()
            }
        }
    }

    @EventHandler
    fun onPlayerQuit(event: PlayerQuitEvent) {
        if (isLocked(event.player)) {
            playerCameraMap[event.player]!!.runOnQuit.run()
            unlock(event.player)
        }
    }

    @EventHandler
    fun onPlayerJoin(event: PlayerJoinEvent) {
        if (isLocked(event.player)) unlock(event.player)
    }

    @EventHandler
    fun onPlayerInteract(event: PlayerInteractEvent) {
        if (isLocked(event.player)) event.isCancelled = true
    }

    @EventHandler
    fun onPlayerDropItem(event: PlayerDropItemEvent) {
        if (isLocked(event.player)) event.isCancelled = true
    }

    @EventHandler
    fun onScroll(event: PlayerItemHeldEvent) {
        if (!isLocked(event.player)) return
        val oldSlot = event.previousSlot
        val newSlot = event.newSlot
        var addSlot = newSlot - oldSlot
        if (addSlot > 4) addSlot -= 9 else if (addSlot < -4) addSlot += 9
        val camera = playerCameraMap[event.player]!!
        camera.maxRadius = (camera.maxRadius + addSlot).coerceIn(2.0, 16.0)
    }
}