package ru.melonhell.animatronics.core.scene.sound

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.survival.api.SWorld

interface SoundPlayer {
    fun play(world: SWorld, position: Vector3D, maxDuration: Int)
    fun stop()
    val isPlaying: Boolean
}