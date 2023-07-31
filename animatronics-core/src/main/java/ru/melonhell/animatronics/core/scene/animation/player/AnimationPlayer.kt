package ru.melonhell.animatronics.core.scene.animation.player

import ru.melonhell.animatronics.core.models.char.CharModel
import ru.melonhell.animatronics.core.scene.animation.controller.SimpleAnimation
import ru.melonhell.animatronics.core.scene.animation.reader.AnimationReader
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform

@Deprecated("уже ненужон, щас чисто как затычка")
class AnimationPlayer(
    private val model: CharModel,
    private val location: Transform,
    private val animationReader: AnimationReader,
) {
    fun play() {
        model.location = location
        model.animation = SimpleAnimation(animationReader)
    }
}