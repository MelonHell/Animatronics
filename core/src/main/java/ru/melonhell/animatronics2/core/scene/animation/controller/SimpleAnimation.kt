package ru.melonhell.animatronics2.core.scene.animation.controller

import ru.melonhell.animatronics2.core.scene.animation.pose.Pose
import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReader
import java.lang.System.currentTimeMillis

class SimpleAnimation(
    private val animationReader: AnimationReader,
    var speed: Double = 1.0
) : Iterator<Pose>, Animation {
    private var lastFrame: Long = 0
    private var lastTime = currentTimeMillis()
    override fun next(): Pose {
        val currentTimeMillis = currentTimeMillis()
        lastFrame += ((currentTimeMillis - lastTime) * speed).toLong()
        lastTime = currentTimeMillis
        if (animationReader.isCycle) lastFrame %= animationReader.duration
        return animationReader.getPoseAt(lastFrame)
    }

    override fun hasNext() = true
}