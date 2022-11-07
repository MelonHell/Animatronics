package ru.melonhell.animatronics2.legacy.sounds

import org.bukkit.Location
import org.bukkit.Sound
import ru.spliterash.springspigot.schedule.ScheduleService
import ru.spliterash.springspigot.schedule.func.CancelRunnable

class SexSoundPlayer    //<editor-fold defaultstate="collapsed" desc="delombok">
    (
    private val inTick: Int,
    private val outTick: Int,
    private val ticks: Int,
    private val scheduleService: ScheduleService
) : ISoundPlayer {
    //</editor-fold>
    override var isPlaying = false
        private set

    override fun play(location: Location, maxDuration: Int) {
        isPlaying = true
        val world = location.world
        val i = intArrayOf(0)
        scheduleService.runTaskTimer(CancelRunnable {
            if (i[0] == maxDuration) {
                isPlaying = false
                return@CancelRunnable false
            }
            if (i[0] % ticks == inTick) world!!.playSound(location, Sound.valueOf("ENTITY_SALMON_HURT"), 0.2f, 0.8f)
            if (i[0] % ticks == outTick) world!!.playSound(
                location,
                Sound.valueOf("ENTITY_SLIME_HURT_SMALL"),
                0.2f,
                0.8f
            )
            i[0]++
            isPlaying
        }, 0, 1)
    }

    override fun stop() {
        isPlaying = false
    }
}