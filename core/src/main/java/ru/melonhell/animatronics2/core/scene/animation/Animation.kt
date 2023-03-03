package ru.melonhell.animatronics2.core.scene.animation

import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReader
import java.lang.System.currentTimeMillis

class Animation(
    private val animationReader: AnimationReader
) : Iterable<Pose> {
    override fun iterator(): Iterator<Pose> = iterator {
        val startedAt = currentTimeMillis()
        if (animationReader.isCycle) {
            while (true) {
                val frameMillis = currentTimeMillis() - startedAt
                yield(animationReader.getPoseAt(frameMillis % animationReader.duration))
            }
        } else {
            while (true) {
                val frameMillis = currentTimeMillis() - startedAt
                if (frameMillis > animationReader.duration) break
                yield(animationReader.getPoseAt(frameMillis))
            }
        }
    }
}