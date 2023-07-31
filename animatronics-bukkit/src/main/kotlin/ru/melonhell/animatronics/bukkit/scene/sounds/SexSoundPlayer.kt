package ru.melonhell.animatronics.bukkit.scene.sounds


import org.bukkit.Location
import org.bukkit.Sound
import ru.melonhell.animatronics.core.scene.sound.SoundPlayer
import ru.melonhell.uma.bukkit.internal.core.wrappers.BukkitWorld.Companion.unwrap
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld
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

    override fun play(world: UmaWorld, position: Vector3D, maxDuration: Int) {
        val location = Location(world.unwrap(), position.x, position.y, position.z)
        isPlaying = true
        val i = intArrayOf(0)
        scheduleService.runTaskTimer(CancelRunnable {
            if (i[0] == maxDuration) {
                isPlaying = false
                return@CancelRunnable false
            }
            if (i[0] % ticks == inTick) world.unwrap().playSound(location, Sound.ENTITY_SALMON_HURT, 0.2f, 0.8f)
            if (i[0] % ticks == outTick) world.unwrap().playSound(location, Sound.ENTITY_SLIME_HURT_SMALL, 0.2f, 0.8f)
            i[0]++
            isPlaying
        }, 0, 1)
    }

    override fun stop() {
        isPlaying = false
    }
}