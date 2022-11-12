package ru.melonhell.animatronics2.bukkit.legacy.camera

import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.EntityType
import org.bukkit.entity.Player
import org.bukkit.plugin.Plugin
import org.bukkit.potion.PotionEffect
import org.bukkit.potion.PotionEffectType
import ru.melonhell.animatronics2.bukkit.utils.RayTraceUtils
import ru.melonhell.meloncore.entitylib.EntityFactory
import ru.melonhell.meloncore.entitylib.EntityLibService
import ru.melonhell.meloncore.entitylib.entity.ElbArmorStand
import kotlin.math.cos
import kotlin.math.sin

class Camera(
    private val player: Player,
    private val centerLocation: Location,
    private val backLocation: Location,
    private val plugin: Plugin,
    private val hider: Hider,
    private val entityFactory: EntityFactory,
    private val entityLibService: EntityLibService
) {
    var runOnShift = Runnable {}
    var runOnQuit = Runnable {}
    private var isActive = false
    private var chairEntity: ElbArmorStand? = null
    private var taskId = 0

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
            getCameraLoc(center, player.location.yaw.toDouble(), player.location.pitch.toDouble(), radius - 1).add(
                0.0,
                -1.5 - 1,
                0.0
            )
        chairEntity!!.addPassenger(entityLibService.wrap(player))
        chairEntity!!.teleport(newLoc)
        addEffects()
    }

    fun run() {
        if (isActive) return
        isActive = true
        chairEntity = entityFactory.spawnEntity(centerLocation, EntityType.ARMOR_STAND) as ElbArmorStand
        val metadata = chairEntity!!.metadata
        metadata.isNoGravity = true
        metadata.isSmall = true
        metadata.isInvisible = true
        metadata.isMarker = true
        metadata.isNoBasePlate = true
        chairEntity!!.metadata = metadata
        taskId = Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, { lockCameraEventFunc() }, 0, 2)
        hider.hide(player)
    }

    fun stop() {
        if (!isActive) return
        isActive = false
        Bukkit.getScheduler().cancelTask(taskId)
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