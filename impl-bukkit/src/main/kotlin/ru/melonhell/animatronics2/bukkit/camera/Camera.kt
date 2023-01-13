package ru.melonhell.animatronics2.bukkit.camera

import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.*
import org.bukkit.event.entity.CreatureSpawnEvent
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.bukkit.camera.hider.Hider
import ru.melonhell.animatronics2.bukkit.camera.listeners.CameraInputListener
import ru.melonhell.animatronics2.bukkit.camera.listeners.CameraOpenInventoryListener
import ru.melonhell.animatronics2.bukkit.camera.listeners.CameraQuitListener
import ru.melonhell.nmsentitylib.NmsEntityLib
import ru.melonhell.nmsentitylib.entity.base.NelEntityBukkit
import ru.melonhell.randomshitapi.events.steer.SteerVehicleInput
import java.util.*
import kotlin.math.cos
import kotlin.math.sin

class Camera(
    private val player: Player,
    private val focus: CameraFocus,
    nmsEntityLib: NmsEntityLib,
    private val cameraService: CameraService,
    private val hider: Hider,
    private val javaPlugin: JavaPlugin,
    val inventoryHook: Boolean
) {
    var zoomEnable: Boolean = true
    private val chairEntity: Entity

    private val inputListeners = Collections.synchronizedList(arrayListOf<CameraInputListener>())
    private val quitListeners = Collections.synchronizedList(arrayListOf<CameraQuitListener>())
    private val openInventoryListeners = Collections.synchronizedList(arrayListOf<CameraOpenInventoryListener>())
    var removed = false
        private set

    var radius = 5.0

    init {
        if (inventoryHook) {
            chairEntity = nmsEntityLib.spawnEntity(
                focus.getFocus(),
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
                focus.getFocus(),
                EntityType.ARMOR_STAND,
                CreatureSpawnEvent.SpawnReason.CUSTOM,
                {
                    val horse = it as ArmorStand
                    horse.isInvisible = true
                    horse.isInvulnerable = true
                    horse.isMarker = true
                    horse.isSilent = true
                    horse.maxHealth = 1.0
                    horse.addPassenger(player)
                },
                javaPlugin
            )
        }
        hider.hide(player)
    }

    fun tick() {
        val playerLocation = player.location
        val focusLoc = focus.getFocus()
        val rayTraceResult = focusLoc.world.rayTraceBlocks(focusLoc, playerLocation.direction.multiply(-1), radius)
        var newRadius = radius
        if (rayTraceResult != null) newRadius = rayTraceResult.hitPosition.distance(focusLoc.toVector()) - 1
        val standLocation =
            getStandLocation(focusLoc, playerLocation.yaw.toDouble(), playerLocation.pitch.toDouble(), newRadius)
        chairEntity.teleport(standLocation, true, false)

        Bukkit.getScheduler().runTask(javaPlugin, Runnable { if (!removed) addEffects() })
    }

    private fun addEffects() {
        player.addPotionEffect(PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, 20, 10, false, false))
        player.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 20, 10, false, false))
        player.addPotionEffect(PotionEffect(PotionEffectType.SLOW_DIGGING, 20, 10, false, false))
    }

    fun addInputListener(listener: CameraInputListener) {
        inputListeners.add(listener)
    }

    fun addQuitListener(listener: CameraQuitListener) {
        quitListeners.add(listener)
    }

    fun addOpenInventoryListener(listener: CameraOpenInventoryListener) {
        openInventoryListeners.add(listener)
    }

    fun remove(exitLocation: Location? = null) {
        if (removed) return
        removed = true
        Bukkit.getScheduler().runTask(javaPlugin, Runnable {
            chairEntity.remove()
            if (exitLocation != null) player.teleport(exitLocation)
        })
        cameraService.remove(player)
        hider.show(player)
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

    internal fun input(input: SteerVehicleInput) {
        ArrayList(inputListeners).forEach { it.onInput(input) }
    }

    internal fun quit() {
        ArrayList(quitListeners).forEach { it.onQuit() }
    }

    internal fun openInventory() {
        ArrayList(openInventoryListeners).forEach { it.onOpenInventory() }
    }
}