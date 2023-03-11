package ru.melonhell.animatronics2.bukkit.scene.sounds

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.Sound
import org.bukkit.World
import ru.melonhell.animatronics2.bukkit.utils.stat.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.scene.sound.SoundPlayer
import ru.spliterash.springspigot.schedule.ScheduleService
import ru.spliterash.springspigot.schedule.func.CancelRunnable

class SexSoundPlayer(
    private val inTick: Int,
    private val outTick: Int,
    private val ticks: Int,
    private val scheduleService: ScheduleService
) : SoundPlayer {

    override var isPlaying = false
        private set

    override fun play(world: WorldWrapper, position: Vector3D, maxDuration: Int) {
        val location = position.bukkit().toLocation(world.handle as World)
        isPlaying = true
        val world = location.world
        val i = intArrayOf(0)
        scheduleService.runTaskTimer(CancelRunnable {
            if (i[0] == maxDuration) {
                isPlaying = false
                return@CancelRunnable false
            }
            if (i[0] % ticks == inTick) world!!.playSound(location, Sound.ENTITY_SALMON_HURT, 0.2f, 0.8f)
            if (i[0] % ticks == outTick) world!!.playSound(location, Sound.ENTITY_SLIME_HURT_SMALL, 0.2f, 0.8f)
            i[0]++
            isPlaying
        }, 0, 1)
    }

    override fun stop() {
        isPlaying = false
    }
}