package ru.melonhell.animatronics2.legacy.animation

import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics2.legacy.animation.reader.AnimReaderFactory
import ru.melonhell.animatronics2.legacy.data.config.animation.IAnimationData
import ru.melonhell.animatronics2.legacy.data.config.animation.types.AnimationData
import ru.melonhell.animatronics2.legacy.events.AnimationPlayEvent
import ru.melonhell.animatronics2.legacy.events.AnimationStopEvent
import ru.melonhell.animatronics2.legacy.models.Model
import ru.melonhell.animatronics2.legacy.sounds.ISoundPlayer
import ru.melonhell.animatronics2.legacy.sounds.SoundPlayerFactory
import java.util.function.Consumer
import kotlin.math.min

class AnimationPlayer(
    val animationData: IAnimationData,
    models: List<Model>,
    val location: Location, //<editor-fold defaultstate="collapsed" desc="delombok">
    val javaPlugin: JavaPlugin,
    animReaderFactory: AnimReaderFactory,
    soundPlayerFactory: SoundPlayerFactory
) {
    private val animPlayers: MutableList<AnimPlayer> = ArrayList()
    private val soundPlayers: MutableList<ISoundPlayer?> = ArrayList()
    var isCallEvents = true
    var customDuration: Int? = null

    //</editor-fold>
    var callback = Runnable {}
    var isPlaying = false
        private set

    init {
        val animationDataList: MutableList<AnimationData> = ArrayList()
        for ((_, value) in animationData.animations) {
            animationDataList.add(value)
        }
        for (i in 0 until min(animationDataList.size, models.size)) {
            val animationReader = animReaderFactory.newAnimationReader(animationDataList[i], animationData.directory)
            animPlayers.add(AnimPlayer(models[i], location, animationReader, javaPlugin))
        }
        for ((_, value) in animationData.sounds) {
            soundPlayers.add(soundPlayerFactory.newSoundPlayer(value, animationData.directory))
        }
    }

    fun play() {
        val duration = customDuration ?: animationData.duration
        isPlaying = true
        animPlayers.forEach { animPlayer: AnimPlayer -> animPlayer.play(duration) }
        soundPlayers.forEach { soundPlayer: ISoundPlayer? ->
            soundPlayer!!.play(
                location, duration
            )
        }
        if (isCallEvents) Bukkit.getScheduler()
            .runTask(javaPlugin, Runnable { Bukkit.getPluginManager().callEvent(AnimationPlayEvent(this)) })
        Bukkit.getScheduler().runTaskLaterAsynchronously(javaPlugin, Runnable { stop() }, duration.toLong())
    }

    fun stop() {
        if (!isPlaying) return
        if (isCallEvents) Bukkit.getScheduler()
            .runTask(javaPlugin, Runnable { Bukkit.getPluginManager().callEvent(AnimationStopEvent(this)) })
        isPlaying = false
        animPlayers.forEach(Consumer { obj: AnimPlayer -> obj.stop() })
        soundPlayers.forEach(Consumer { obj: ISoundPlayer? -> obj!!.stop() })
        Bukkit.getScheduler().runTaskLater(javaPlugin, callback, 1)
    }

    fun getAnimPlayers(): List<AnimPlayer> {
        return animPlayers
    }

    fun getSoundPlayers(): List<ISoundPlayer?> {
        return soundPlayers
    }
}