package ru.melonhell.animatronics.core.scene.sound

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

interface SoundPlayer {
    fun play(world: UmaWorld, position: Vector3D, maxDuration: Int)
    fun stop()
    val isPlaying: Boolean
}