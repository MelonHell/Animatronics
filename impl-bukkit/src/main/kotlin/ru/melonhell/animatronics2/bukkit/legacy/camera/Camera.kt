package ru.melonhell.animatronics2.bukkit.legacy.camera

import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.EntityType
import org.bukkit.entity.Horse
import org.bukkit.entity.Player
import org.bukkit.plugin.Plugin
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import org.bukkit.scheduler.BukkitTask
import ru.melonhell.animatronics2.bukkit.utils.RayTraceUtils
import ru.melonhell.nmsentitylib.NmsEntityLib
import ru.melonhell.nmsentitylib.entity.base.NelEntityBukkit
import kotlin.math.cos
import kotlin.math.sin

class Camera(
    private val player: Player,
    private val centerLocation: Location,
    private val backLocation: Location,
    private val plugin: Plugin,
    private val hider: Hider,
    private val nmsEntityLib: NmsEntityLib
) {
    var runOnShift = Runnable {}
    var runOnQuit = Runnable {}
    private var isActive = false
    private var chairEntity: Horse? = null
    private var task: BukkitTask? = null

    var maxRadius = 5.0
    private fun addEffects() {
        player.addPotionEffect(PotionEffect(PotionEffectType.INVISIBILITY, 20, 0, false, false))
        player.addPotionEffect(PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, 20, 10, false, false))
        player.addPotionEffect(PotionEffect(PotionEffectType.WEAKNESS, 20, 10, false, false))
        player.addPotionEffect(PotionEffect(PotionEffectType.SLOW_DIGGING, 20, 10, false, false))
    }

    private fun lockCameraEventFunc() {
        val center = centerLocation.clone()
        var radius: Double? =
            RayTraceUtils.worldRayTraceBlocks(center, player.location.direction.multiply(-1), maxRadius, 1.0)
        if (radius == null) radius = maxRadius
        val newLoc =
            getCameraLoc(center, player.location.yaw.toDouble(), player.location.pitch.toDouble(), radius - 1).subtract(
                0.0,
                (chairEntity as NelEntityBukkit).passengersPlayerEyesOffset,
                0.0
            )
        chairEntity!!.addPassenger(player)
        chairEntity!!.teleport(newLoc, true, false)
        addEffects()
    }

    fun run() {
        if (isActive) return
        isActive = true
        chairEntity = nmsEntityLib.spawnEntity(centerLocation, EntityType.HORSE, function = {
            val horse = it as Horse
            horse.isInvisible = true
            horse.isInvulnerable = true
            horse.age = -1
            horse.ageLock = true
            horse.isSilent = true
            horse.maxHealth = 1.0
        }) as Horse
        task = Bukkit.getScheduler().runTaskTimer(plugin, Runnable { lockCameraEventFunc() }, 0, 2)
        hider.hide(player)
    }

    fun stop() {
        if (!isActive) return
        isActive = false
        task?.cancel()
        chairEntity!!.remove()
        hider.show(player)
        Bukkit.getScheduler().runTask(plugin, Runnable { player.teleport(backLocation) })
        player.removePotionEffect(PotionEffectType.INVISIBILITY)
    }

    companion object {
        private fun getCameraLoc(location: Location, yaw: Double, pitch: Double, radius: Double): Location {
            val x = sin(Math.toRadians(yaw)) * radius * cos(Math.toRadians(pitch)) + location.x
            val z = cos(Math.toRadians(yaw)) * -radius * cos(Math.toRadians(pitch)) + location.z
            val y = sin(Math.toRadians(pitch)) * radius + location.y
            return Location(location.world, x, y, z)
        }
    }
}