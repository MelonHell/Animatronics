package ru.melonhell.animatronics2.core.minecraft.data

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation

data class AbsolutePosRot(
    val world: WorldWrapper,
    val position: Vector3D = Vector3D.ZERO,
    val rotation: QuaternionRotation = QuaternionRotation.identity()
)