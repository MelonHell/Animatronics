package ru.melonhell.animatronics2.core.scene.animation.player

import kotlinx.coroutines.*
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.models.legacy.MemberModel
import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReader
import java.lang.Runnable

class AnimationPlayer(
    private val model: MemberModel,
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
        val frames = if (animationReader.isCycle) frames else duration

        task = CoroutineScope(Dispatchers.IO).launch {
            for (i in 0 until duration) {
                loadFrame(i % frames)
                delay(50)
            }
            callback.run()
            stop()
        }
    }

    private fun loadFrame(frame: Int) {
        val pose = animationReader.getPose(frame)
        model.loadPose(pose, location)
    }

    private val frames: Int
        get() = animationReader.frames * 20 / animationReader.tempo
}