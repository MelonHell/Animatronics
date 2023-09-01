package ru.melonhell.animatronics.bukkit.camera

import net.kyori.adventure.text.Component
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.EntityType
import org.bukkit.entity.Player
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import org.bukkit.scheduler.BukkitRunnable
import org.bukkit.util.Vector
import ru.melonhell.animatronics.bukkit.utils.stat.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics.bukkit.utils.stat.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitPlayer.Companion.wrap
import ru.melonhell.animatronics.core.camera.Camera
import ru.melonhell.animatronics.core.camera.CameraFocus
import ru.melonhell.animatronics.core.camera.CameraService
import ru.melonhell.animatronics.core.camera.hider.Hider
import ru.melonhell.animatronics.core.camera.listeners.CameraDisconnectListener
import ru.melonhell.animatronics.core.camera.listeners.CameraInputListener
import ru.melonhell.animatronics.core.camera.listeners.CameraOpenInventoryListener
import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.meloncore.entitylib.EntityFactory
import ru.melonhell.meloncore.entitylib.EntityLibService
import ru.melonhell.meloncore.entitylib.entity.ElbArmorStand
import java.util.*
import kotlin.math.cos
import kotlin.math.sin

class BukkitCamera(
    private val player: Player,
    private val focus: CameraFocus,
    private val entityFactory: EntityFactory,
    private val entityLibService: EntityLibService,
    private val cameraService: CameraService,
    private val hider: Hider,
    private val javaPlugin: JavaPlugin,
    inventoryHook: Boolean,
) : Camera {
    var zoomEnable: Boolean = true
    private val chairEntity: ElbArmorStand

    private val inputListeners = Collections.synchronizedList(arrayListOf<CameraInputListener>())
    private val disconnectListeners = Collections.synchronizedList(arrayListOf<CameraDisconnectListener>())
    private val openInventoryListeners = Collections.synchronizedList(arrayListOf<CameraOpenInventoryListener>())
    override var removed = false
        private set

    var radius = 5.0

    private val effectRunnable: BukkitRunnable

    init {
        chairEntity = entityFactory.spawnEntity(
            focus.position.bukkitLocation(player.world),
            EntityType.ARMOR_STAND
        ) as ElbArmorStand
        val metadata = chairEntity.metadata
        metadata.isNoGravity = true
        metadata.isSmall = true
        metadata.isInvisible = true
        metadata.isMarker = true
        metadata.isNoBasePlate = true
        chairEntity.metadata = metadata

        hider.hide(player.wrap())

        effectRunnable = object : BukkitRunnable() {
            override fun run() = addEffects()
        }
        effectRunnable.runTaskTimer(javaPlugin, 0, 15)
    }

    fun remount(teleport: Boolean = false) {
//        if (teleport) player.teleport(chairEntity.location)
//        chairEntity.addPassenger(entityLibService.wrap(player))
    }

    override fun tick() {
        val playerLocation = player.location
        val focusLoc = focus.position
        val rayTraceResult = player.world.rayTraceBlocks(
            focusLoc.bukkitLocation(player.world),
            playerLocation.direction.multiply(-1),
            radius
        )
        var newRadius = radius
        if (rayTraceResult != null) newRadius = rayTraceResult.hitPosition.distance(focusLoc.bukkit()) - 0.8
        val standLocation =
            getStandLocation(
                focusLoc.bukkitLocation(player.world),
                playerLocation.yaw.toDouble(),
                playerLocation.pitch.toDouble(),
                newRadius
            )

        chairEntity.addPassenger(entityLibService.wrap(player))
        player.sendActionBar(Component.empty())
        chairEntity.teleport(standLocation)
    }

    private fun addEffects() {
        player.addPotionEffect(PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, 20, 10, false, false))
        player.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 20, 10, false, false))
        player.addPotionEffect(PotionEffect(PotionEffectType.SLOW_DIGGING, 20, 10, false, false))
    }

    override fun addInputListener(listener: CameraInputListener) {
        inputListeners.add(listener)
    }

    override fun addQuitListener(listener: CameraDisconnectListener) {
        disconnectListeners.add(listener)
    }

    override fun addOpenInventoryListener(listener: CameraOpenInventoryListener) {
        openInventoryListeners.add(listener)
    }

    override fun remove(exitLocation: EntityLocation?, onPlayerTeleported: Runnable?) {
        if (removed) return
        effectRunnable.cancel()
        removed = true
        Bukkit.getScheduler().runTask(javaPlugin, Runnable {
            chairEntity.remove()
            if (exitLocation != null) {
                player.teleport(exitLocation.bukkit(player.world))
                onPlayerTeleported?.run()
            }
        })
        cameraService.remove(player.wrap(), onPlayerTeleported = onPlayerTeleported)
        hider.show(player.wrap())
        inputListeners.clear()
    }

    private fun getStandLocation(center: Location, yaw: Double, pitch: Double, radius: Double): Location {
        return center.clone().add(getStandOffset(yaw, pitch, radius)).subtract(
            0.0,
            -0.35 + 1.62,
            0.0
        )
    }

    private fun getStandOffset(yaw: Double, pitch: Double, radius: Double): Vector {
        val yawRadians = Math.toRadians(yaw)
        val yawSin = sin(yawRadians)
        val yawCos = cos(yawRadians)
        val pitchRadians = Math.toRadians(pitch)
        val pitchSin = sin(pitchRadians)
        val pitchCos = cos(pitchRadians)
        val x = yawSin * radius * pitchCos
        val z = yawCos * radius * pitchCos * -1
        val y = pitchSin * radius
        return Vector(x, y, z)
    }

    internal fun input(input: CameraInputListener.Input) {
        ArrayList(inputListeners).forEach { it.onInput(input) }
    }

    internal fun disconnect() {
        ArrayList(disconnectListeners).forEach { it.onDisconnect() }
    }

    internal fun openInventory() {
        ArrayList(openInventoryListeners).forEach { it.onOpenInventory() }
    }
}