package ru.melonhell.animatronics.core.craft.data

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation

data class Transform(
    val position: Vector3D = Vector3D.ZERO,
    val rotation: QuaternionRotation = QuaternionRotation.identity()
) {
    companion object {
        val ZERO = Transform()
    }
}