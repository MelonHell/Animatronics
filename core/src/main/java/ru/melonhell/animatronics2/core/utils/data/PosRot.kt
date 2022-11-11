package ru.melonhell.animatronics2.core.utils.data

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation

data class PosRot(
    val position: Vector3D = Vector3D.ZERO,
    val rotation: QuaternionRotation = QuaternionRotation.identity()
)