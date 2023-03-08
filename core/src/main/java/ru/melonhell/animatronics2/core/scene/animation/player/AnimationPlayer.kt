package ru.melonhell.animatronics2.core.scene.animation.player

import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.models.char.CharModel
import ru.melonhell.animatronics2.core.scene.animation.controller.SimpleAnimation
import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReader

@Deprecated("уже ненужон, щас чисто как затычка")
class AnimationPlayer(
    private val model: CharModel,
    private val location: AbsolutePosRot,
    private val animationReader: AnimationReader,
) {
    fun play() {
        model.location = location
        model.animation = SimpleAnimation(animationReader)
    }
}