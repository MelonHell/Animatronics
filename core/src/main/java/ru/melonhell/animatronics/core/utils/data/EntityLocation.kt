package ru.melonhell.animatronics.core.utils.data

import org.apache.commons.geometry.euclidean.threed.Vector3D

data class EntityLocation(
    val position: Vector3D,
    val look: Look
) {
    fun transform() = Transform(position, look.rotation)
    fun transformWithNoPitch() = Transform(position, Look(look.yaw, 0f).rotation)
}