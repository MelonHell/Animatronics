package ru.melonhell.animatronics.core.scene.sound

import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

interface SoundPlayer {
    fun play(world: UmaWorld, position: Vector3D, maxDuration: Int)
    fun stop()
    val isPlaying: Boolean
}