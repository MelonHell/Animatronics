package ru.melonhell.animatronics2.core.scene

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.models.legacy.MemberModel
import ru.melonhell.animatronics2.core.scene.animation.player.AnimationPlayer
import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReaderFactory
import ru.melonhell.animatronics2.core.scene.sound.SoundPlayer
import ru.melonhell.animatronics2.core.scene.sound.SoundPlayerFactory
import java.util.function.Consumer
import kotlin.math.min

class ScenePlayer(
    private val animationData: AnimationConf,
    models: List<MemberModel>,
    val location: AbsolutePosRot,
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
            soundPlayers.add(soundPlayerFactory.newSoundPlayer(sound, animationData.directory))
        }
    }

    fun play() {
        val duration = customDuration ?: animationData.duration
        isPlaying = true
        animationPlayers.forEach { it.play(duration) }
        soundPlayers.forEach { it.play(location.world, location.position, duration) }
        CoroutineScope(Dispatchers.IO).launch {
            delay(duration.toLong() * 50)
            stop()
        }
    }

    fun stop() {
        if (!isPlaying) return
        isPlaying = false
        animationPlayers.forEach(Consumer { it.stop() })
        soundPlayers.forEach(Consumer { it.stop() })
        callback.run()
    }
}