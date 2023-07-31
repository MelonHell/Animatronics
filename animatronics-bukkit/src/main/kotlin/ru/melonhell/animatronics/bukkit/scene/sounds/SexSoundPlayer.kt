package ru.melonhell.animatronics.bukkit.scene.sounds

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.Location
import org.bukkit.Sound
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.scheduler.BukkitRunnable
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitWorld.Companion.unwrap
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.animatronics.core.scene.sound.SoundPlayer

class SexSoundPlayer(
    private val inTick: Int,
    private val outTick: Int,
    private val ticks: Int,
    private val javaPlugin: JavaPlugin,
) : SoundPlayer {

    override var isPlaying = false
        private set

    override fun play(world: WorldWrapper, position: Vector3D, maxDuration: Int) {
        val location = Location(world.unwrap(), position.x, position.y, position.z)
        isPlaying = true
        val i = intArrayOf(0)
        object : BukkitRunnable() {
            override fun run() {
                if (i[0] == maxDuration) {
                    isPlaying = false
                    cancel()
                }
                if (i[0] % ticks == inTick) world.unwrap().playSound(location, Sound.ENTITY_SALMON_HURT, 0.2f, 0.8f)
                if (i[0] % ticks == outTick) world.unwrap()
                    .playSound(location, Sound.ENTITY_SLIME_HURT_SMALL, 0.2f, 0.8f)
                i[0]++
                if (!isPlaying) cancel()
            }
        }.runTaskTimer(javaPlugin, 0, 1)
    }

    override fun stop() {
        isPlaying = false
    }
}