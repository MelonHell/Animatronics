package ru.melonhell.animatronics2.bukkit.animation

import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics2.bukkit.animation.reader.AnimReaderFactory
import ru.melonhell.animatronics2.bukkit.events.AnimationPlayEvent
import ru.melonhell.animatronics2.bukkit.events.AnimationStopEvent
import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.IAnimationData
import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.types.AnimationData
import ru.melonhell.animatronics2.bukkit.models.Model
import ru.melonhell.animatronics2.bukkit.sounds.ISoundPlayer
import ru.melonhell.animatronics2.bukkit.sounds.SoundPlayerFactory
import java.util.function.Consumer
import kotlin.math.min

class AnimationPlayer(
    private val animationData: IAnimationData,
    models: List<Model>,
    val location: Location,
    private val javaPlugin: JavaPlugin,
    animReaderFactory: AnimReaderFactory,
    soundPlayerFactory: SoundPlayerFactory
) {
    private val animPlayers: MutableList<ru.melonhell.animatronics2.bukkit.animation.AnimPlayer> = ArrayList()
    private val soundPlayers: MutableList<ISoundPlayer?> = ArrayList()
    var isCallEvents = true
    var customDuration: Int? = null


    var callback = Runnable {}
    private var isPlaying = false

    init {
        val animationDataList: MutableList<AnimationData> = ArrayList()
        for ((_, value) in animationData.animations) {
            animationDataList.add(value)
        }
        for (i in 0 until min(animationDataList.size, models.size)) {
            val animationReader = animReaderFactory.newAnimationReader(animationDataList[i], animationData.directory)
            animPlayers.add(
                ru.melonhell.animatronics2.bukkit.animation.AnimPlayer(
                    models[i],
                    location,
                    animationReader,
                    javaPlugin
                )
            )
        }
        for ((_, value) in animationData.sounds) {
            soundPlayers.add(soundPlayerFactory.newSoundPlayer(value, animationData.directory))
        }
    }

    fun play() {
        val duration = customDuration ?: animationData.duration
        isPlaying = true
        animPlayers.forEach { animPlayer: ru.melonhell.animatronics2.bukkit.animation.AnimPlayer ->
            animPlayer.play(
                duration
            )
        }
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
        animPlayers.forEach(Consumer { obj: ru.melonhell.animatronics2.bukkit.animation.AnimPlayer -> obj.stop() })
        soundPlayers.forEach(Consumer { obj: ISoundPlayer? -> obj!!.stop() })
        Bukkit.getScheduler().runTaskLater(javaPlugin, callback, 1)
    }
}