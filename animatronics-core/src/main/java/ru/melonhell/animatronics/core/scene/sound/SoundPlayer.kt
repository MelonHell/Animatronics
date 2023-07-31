package ru.melonhell.animatronics.core.scene.sound

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper

interface SoundPlayer {
    fun play(world: WorldWrapper, position: Vector3D, maxDuration: Int)
    fun stop()
    val isPlaying: Boolean
}