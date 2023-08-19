package ru.melonhell.animatronics.core.camera

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.survival.api.SWorld

interface CameraFocus {
    val world: SWorld
    val position: Vector3D
}