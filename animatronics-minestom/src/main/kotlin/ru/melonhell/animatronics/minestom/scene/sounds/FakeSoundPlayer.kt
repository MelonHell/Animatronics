package ru.melonhell.animatronics.minestom.scene.sounds

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.scene.sound.SoundPlayer
import ru.melonhell.survival.api.SWorld

object FakeSoundPlayer : SoundPlayer {
    override fun play(world: SWorld, position: Vector3D, maxDuration: Int) = Unit
    override fun stop() = Unit

    override val isPlaying: Boolean = false
}