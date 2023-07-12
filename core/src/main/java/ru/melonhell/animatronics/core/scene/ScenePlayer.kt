package ru.melonhell.animatronics.core.scene

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.models.char.CharModel
import ru.melonhell.animatronics.core.scene.animation.player.AnimationPlayer
import ru.melonhell.animatronics.core.scene.animation.reader.AnimationReaderFactory
import ru.melonhell.animatronics.core.scene.sound.SoundPlayer
import ru.melonhell.animatronics.core.scene.sound.SoundPlayerFactory
import ru.melonhell.animatronics.core.utils.data.Transform
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
import java.util.function.Consumer
import kotlin.math.min

class ScenePlayer(
    private val animationData: AnimationConf,
    models: List<CharModel>,
    val world: WorldWrapper,
    val location: Transform,
    animationReaderFactory: AnimationReaderFactory,
    soundPlayerFactory: SoundPlayerFactory
) {
    private val animationPlayers: MutableList<AnimationPlayer> = ArrayList()
    private val soundPlayers: MutableList<SoundPlayer> = ArrayList()
    var customDuration: Int? = null

    var callback = Runnable {}
    private var isPlaying = false

    init {
        for (i in 0 until min(animationData.animations.size, models.size)) {
            val animationReader =
                animationReaderFactory.newAnimationReader(animationData.animations[i], animationData.directory)
            animationPlayers.add(AnimationPlayer(models[i], location, animationReader))
        }
        for (sound in animationData.sounds) {
            try {
                soundPlayers.add(soundPlayerFactory.newSoundPlayer(sound, animationData.directory))
            } catch (ex: IllegalArgumentException) {
                ex.printStackTrace()
            }
        }
    }

    fun play() {
        val duration = customDuration ?: animationData.duration
        isPlaying = true
        animationPlayers.forEach { it.play() }
        soundPlayers.forEach { it.play(world, location.position, duration) }
        CoroutineScope(Dispatchers.IO).launch {
            delay(duration.toLong() * 50)
            stop()
        }
    }

    fun stop() {
        if (!isPlaying) return
        isPlaying = false
        soundPlayers.forEach(Consumer { it.stop() })
        callback.run()
    }
}