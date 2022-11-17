package ru.melonhell.animatronics2.bukkit.legacy.animation

import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics2.bukkit.legacy.events.AnimationPlayEvent
import ru.melonhell.animatronics2.bukkit.legacy.events.AnimationStopEvent
import ru.melonhell.animatronics2.bukkit.legacy.sounds.ISoundPlayer
import ru.melonhell.animatronics2.bukkit.legacy.sounds.SoundPlayerFactory
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.models.legacy.PlayerModel
import java.util.function.Consumer
import kotlin.math.min

class AnimationPlayer(
    private val animationData: AnimationConf,
    models: List<PlayerModel>,
    val location: AbsolutePosRot,
    private val javaPlugin: JavaPlugin,
    animReaderFactory: AnimReaderFactory,
    soundPlayerFactory: SoundPlayerFactory
) {
    private val animPlayers: MutableList<AnimPlayer> = ArrayList()
    private val soundPlayers: MutableList<ISoundPlayer?> = ArrayList()
    var isCallEvents = true
    var customDuration: Int? = null


    var callback = Runnable {}
    private var isPlaying = false

    init {
        for (i in 0 until min(animationData.animations.size, models.size)) {
            val animationReader =
                animReaderFactory.newAnimationReader(animationData.animations[i], animationData.directory)
            animPlayers.add(
                AnimPlayer(
                    models[i],
                    location,
                    animationReader,
                    javaPlugin
                )
            )
        }
        for (sound in animationData.sounds) {
            soundPlayers.add(soundPlayerFactory.newSoundPlayer(sound, animationData.directory))
        }
    }

    fun play() {
        val duration = customDuration ?: animationData.duration
        isPlaying = true
        animPlayers.forEach { animPlayer: AnimPlayer ->
            animPlayer.play(
                duration
            )
        }
        soundPlayers.forEach { soundPlayer: ISoundPlayer? ->
            soundPlayer!!.play(location.bukkitLocation(), duration)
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
}