package ru.melonhell.animatronics2.core.scene.animation

import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReader

class Animation(
    private val animationReader: AnimationReader,
    private val frameTime: Int = 50
) : Iterable<Pose> {
    override fun iterator(): Iterator<Pose> = iterator {
        do {
            repeat(animationReader.duration / frameTime) {
                yield(animationReader.getPoseAt(it * frameTime))
            }
        } while (animationReader.isCycle)
    }
}