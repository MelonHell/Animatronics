package ru.melonhell.animatronics2.minestom.scene.sounds

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.scene.sound.SoundPlayer

object FakeSoundPlayer : SoundPlayer {
    override fun play(world: WorldWrapper, position: Vector3D, maxDuration: Int) = Unit
    override fun stop() = Unit

    override val isPlaying: Boolean = false
}