package ru.melonhell.animatronics2.animation

import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.scheduler.BukkitTask
import ru.melonhell.animatronics2.animation.reader.IAnimReader
import ru.melonhell.animatronics2.models.Model
import ru.melonhell.animatronics2.models.player.PlayerModel
import ru.melonhell.animatronics2.models.pose.PlayerModelPose

class AnimPlayer(
    private val model: Model,
    private val location: Location,
    private val animationReader: IAnimReader,
    private val javaPlugin: JavaPlugin
) {
    private var bukkitTask: BukkitTask? = null


    var callback = Runnable {}
    fun stop() {
        if (bukkitTask != null) {
            bukkitTask!!.cancel()
            bukkitTask = null
        }
    }

    fun play(duration: Int) {
        if (bukkitTask != null) throw RuntimeException("еблан, нах ты пытаешься запустить то, что уже запущено")
        val frames = if (animationReader.isCycle) frames else duration
        val period = 1
        val tick = intArrayOf(0)
        val runnable = Runnable {
            if (tick[0] == duration) {
                callback.run()
                stop()
            }
            val frame = tick[0] % frames
            loadFrame(frame)
            tick[0] += period
        }
        bukkitTask = Bukkit.getScheduler().runTaskTimerAsynchronously(javaPlugin, runnable, 0, 1)
    }

    private fun loadFrame(frame: Int) {
        val pose = animationReader.getPose(frame)
        if (pose is PlayerModelPose && model is PlayerModel) {
            model.loadPose(pose, location)
        } else {
            throw RuntimeException("Крч еблан не ту позу не той модели ты пропихнул")
        }
    }

    private val frames: Int
        get() = animationReader.frames * 20 / animationReader.tempo
}