package ru.melonhell.animatronics.minestom.scene.sounds


import ru.melonhell.animatronics.core.scene.sound.SoundPlayer
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

object FakeSoundPlayer : SoundPlayer {
    override fun play(world: UmaWorld, position: Vector3D, maxDuration: Int) = Unit
    override fun stop() = Unit

    override val isPlaying: Boolean = false
}