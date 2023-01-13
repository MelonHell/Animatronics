package ru.melonhell.animatronics2.bukkit.camera

import org.bukkit.Location
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerDropItemEvent
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.event.player.PlayerItemHeldEvent
import org.bukkit.event.player.PlayerQuitEvent
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.scheduler.BukkitRunnable
import org.spigotmc.event.entity.EntityDismountEvent
import ru.melonhell.animatronics2.bukkit.camera.hider.Hider
import ru.melonhell.nmsentitylib.NmsEntityLib
import ru.melonhell.randomshitapi.events.inventory.PlayerOpenVehicleInventoryEvent
import ru.melonhell.randomshitapi.events.steer.PlayerSteerVehicleEvent
import ru.spliterash.springspigot.listener.SpigotListener

@SpigotListener
class CameraService(
    private val javaPlugin: JavaPlugin,
    private val nmsEntityLib: NmsEntityLib,
    private val hider: Hider
) : Listener {

    private val cameras: MutableMap<Player, Camera> = HashMap()
    fun createCamera(player: Player, focus: CameraFocus): Camera {
        val camera = createNoTickCamera(player, focus)
        object : BukkitRunnable() {
            override fun run() { if (!camera.removed) camera.tick() else cancel() }
        }.runTaskTimerAsynchronously(javaPlugin, 0, 0)
        return camera
    }

    fun createNoTickCamera(player: Player, focus: CameraFocus): Camera {
        if (cameras.containsKey(player)) throw RuntimeException("Игрок ${player.name} уже в какой-то камере")
        val camera = Camera(player, focus, nmsEntityLib, this, hider, javaPlugin, true)
        cameras[player] = camera
        return camera
    }

    fun contains(player: Player): Boolean {
        return cameras.containsKey(player)
    }
    fun remove(player: Player, exitLocation: Location? = null) {
        val camera = cameras[player] ?: return
        cameras.remove(player)
        if (!camera.removed) camera.remove(exitLocation)
    }

    @EventHandler
    fun onPlayerQuit(event: PlayerQuitEvent) {
        val camera = cameras[event.player] ?: return
        camera.quit()
        camera.remove()
    }

    @EventHandler(ignoreCancelled = true)
    fun onPlayerInteract(event: PlayerInteractEvent) {
        if (cameras.containsKey(event.player)) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true)
    fun onPlayerDropItem(event: PlayerDropItemEvent) {
        if (cameras.containsKey(event.player)) event.isCancelled = true
    }

    @EventHandler(ignoreCancelled = true)
    fun onPlayerDismount(event: EntityDismountEvent) {
        val entity = event.entity
        if (entity !is Player) return
        val camera = cameras[entity] ?: return
        event.isCancelled = true
    }

    @EventHandler
    fun onInput(event: PlayerSteerVehicleEvent) {
        cameras[event.player]?.input(event.input)
    }

    @EventHandler
    fun onScroll(event: PlayerItemHeldEvent) {
        val camera = cameras[event.player] ?: return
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
        val camera = cameras[event.player] ?: return
        camera.openInventory()
    }
}