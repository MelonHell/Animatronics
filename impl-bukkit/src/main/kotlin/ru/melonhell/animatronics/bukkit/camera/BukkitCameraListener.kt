package ru.melonhell.animatronics.bukkit.camera

import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.*
import org.spigotmc.event.entity.EntityDismountEvent
import ru.melonhell.animatronics.bukkit.internal.events.inventory.PlayerOpenVehicleInventoryEvent
import ru.melonhell.animatronics.bukkit.internal.events.steer.PlayerSteerVehicleEvent
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitPlayer.Companion.wrap
import ru.melonhell.animatronics.core.camera.CameraService
import ru.melonhell.animatronics.core.camera.listeners.CameraInputListener
import ru.spliterash.springspigot.listener.SpigotListener

@SpigotListener
class BukkitCameraListener(
    private val cameraService: CameraService,
) : Listener {
    private fun get(player: Player): BukkitCamera? = cameraService[player.wrap()] as BukkitCamera?
    private fun contains(player: Player): Boolean = cameraService.contains(player.wrap())

    @EventHandler
    fun onPlayerQuit(event: PlayerQuitEvent) {
        val camera = get(event.player) ?: return
        camera.disconnect()
        camera.remove()
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    fun onPlayerInteract(event: PlayerInteractEvent) {
        if (contains(event.player)) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    fun onPlayerDropItem(event: PlayerDropItemEvent) {
        if (contains(event.player)) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    fun onPlayerDismount(event: EntityDismountEvent) {
        val entity = event.entity
        if (entity !is Player) return
        if (contains(entity)) event.isCancelled = true
    }

    @EventHandler
    fun onChangeWorld(event: PlayerChangedWorldEvent) {
        get(event.player)?.remount(true)
    }

//    @EventHandler(ignoreCancelled = true)
//    fun onPlayerMove(event: PlayerMoveEvent) {
//        get(event.player)?.let {
//            event.isCancelled = true
//            it.remount(true)
//        }
//    }

    @EventHandler
    fun onInput(event: PlayerSteerVehicleEvent) {
        val input = event.input
        get(event.player)?.input(
            CameraInputListener.Input(
                input.isForward,
                input.isBackward,
                input.isLeft,
                input.isRight,
                input.isJump,
                input.isSneak
            )
        )
    }

    @EventHandler
    fun onScroll(event: PlayerItemHeldEvent) {
        val camera = get(event.player) ?: return
        if (!camera.zoomEnable)
            return
        val oldSlot = event.previousSlot
        val newSlot = event.newSlot
        var addSlot = newSlot - oldSlot
        if (addSlot > 4) addSlot -= 9 else if (addSlot < -4) addSlot += 9
        camera.radius = (camera.radius + addSlot).coerceIn(2.0, 16.0)
    }

    @EventHandler
    fun onOpenVehicleInventory(event: PlayerOpenVehicleInventoryEvent) {
        val camera = get(event.player) ?: return
        camera.openInventory()
    }
}