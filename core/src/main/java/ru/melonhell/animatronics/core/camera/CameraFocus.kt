package ru.melonhell.animatronics.core.camera

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper

interface CameraFocus {
    val world: WorldWrapper
    val position: Vector3D
}