package ru.melonhell.animatronics2.core.scene.animation.player

import kotlinx.coroutines.*
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.models.char.CharModel
import ru.melonhell.animatronics2.core.scene.animation.Animation
import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReader
import java.lang.Runnable

class AnimationPlayer(
    private val model: CharModel,
    private val location: AbsolutePosRot,
    private val animationReader: AnimationReader,
) {
    private var task: Job? = null
    var callback = Runnable {}

    fun stop() {
        task?.cancel()
        task = null
    }

    fun play(duration: Int) {
        if (task != null) throw RuntimeException("еблан, нах ты пытаешься запустить то, что уже запущено")

        model.location = location
        model.setAnimation(Animation(animationReader))

        task = CoroutineScope(Dispatchers.IO).launch {
            repeat(duration) {
                model.tick()
                delay(50)
            }
            callback.run()
            stop()
        }
    }
}