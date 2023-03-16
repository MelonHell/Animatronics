package ru.melonhell.animatronics.bukkit.camera

import io.papermc.paper.entity.TeleportFlag
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.*
import org.bukkit.event.entity.CreatureSpawnEvent
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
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
import ru.melonhell.nmsentitylib.NmsEntityLib
import ru.melonhell.nmsentitylib.entity.base.NelEntityBukkit
import java.util.*
import kotlin.math.cos
import kotlin.math.sin

class BukkitCamera(
    private val player: Player,
    private val focus: CameraFocus,
    nmsEntityLib: NmsEntityLib,
    private val cameraService: CameraService,
    private val hider: Hider,
    private val javaPlugin: JavaPlugin,
    inventoryHook: Boolean
) : Camera {
    var zoomEnable: Boolean = true
    private val chairEntity: Entity

    private val inputListeners = Collections.synchronizedList(arrayListOf<CameraInputListener>())
    private val disconnectListeners = Collections.synchronizedList(arrayListOf<CameraDisconnectListener>())
    private val openInventoryListeners = Collections.synchronizedList(arrayListOf<CameraOpenInventoryListener>())
    override var removed = false
        private set

    var radius = 5.0

    init {
        if (inventoryHook) {
            chairEntity = nmsEntityLib.spawnEntity(
                focus.position.bukkitLocation(player.world),
                EntityType.HORSE,
                CreatureSpawnEvent.SpawnReason.CUSTOM,
                {
                    val horse = it as Horse
                    horse.isInvisible = true
                    horse.isInvulnerable = true
                    horse.age = -1
                    horse.ageLock = true
                    horse.isSilent = true
                    horse.maxHealth = 1.0
                    horse.addPassenger(player)
                },
                javaPlugin
            )
        } else {
            chairEntity = nmsEntityLib.spawnEntity(
                focus.position.bukkitLocation(player.world),
                EntityType.ARMOR_STAND,
                CreatureSpawnEvent.SpawnReason.CUSTOM,
                {
                    val stand = it as ArmorStand
                    stand.isInvisible = true
                    stand.isInvulnerable = true
                    stand.isMarker = true
                    stand.isSilent = true
                    stand.maxHealth = 1.0
                    stand.addPassenger(player)
                },
                javaPlugin
            )
        }
        hider.hide(player.wrap())
    }

    fun remount(teleport: Boolean = false) {
        if (teleport) player.teleport(chairEntity)
        chairEntity.addPassenger(player)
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
        if (rayTraceResult != null) newRadius = rayTraceResult.hitPosition.distance(focusLoc.bukkit()) - 1
        val standLocation =
            getStandLocation(
                focusLoc.bukkitLocation(player.world),
                playerLocation.yaw.toDouble(),
                playerLocation.pitch.toDouble(),
                newRadius
            )

        @Suppress("UnstableApiUsage")
        chairEntity.teleport(standLocation, TeleportFlag.EntityState.RETAIN_VEHICLE, TeleportFlag.EntityState.RETAIN_PASSENGERS)

        Bukkit.getScheduler().runTask(javaPlugin, Runnable { if (!removed) addEffects() })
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

    override fun remove(exitLocation: EntityLocation?) {
        if (removed) return
        removed = true
        Bukkit.getScheduler().runTask(javaPlugin, Runnable {
            chairEntity.remove()
            if (exitLocation != null) player.teleport(exitLocation.bukkit(player.world))
        })
        cameraService.remove(player.wrap())
        hider.show(player.wrap())
        inputListeners.clear()
    }

    private fun getStandLocation(center: Location, yaw: Double, pitch: Double, radius: Double): Location {
        return center.clone().add(getStandOffset(yaw, pitch, radius)).subtract(
            0.0,
            (chairEntity as NelEntityBukkit).passengersPlayerEyesOffset,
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