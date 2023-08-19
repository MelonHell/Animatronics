package ru.melonhell.animatronics.core.craft.data

import org.apache.commons.geometry.euclidean.threed.Vector3D

data class EntityLocation(
    val position: Vector3D,
    val look: Look,
) {
    val x get() = position.x
    val y get() = position.y
    val z get() = position.z
    val yaw get() = look.yaw
    val pitch get() = look.pitch
    fun transform() = Transform(position, look.rotation)
    fun transformWithNoPitch() = Transform(position, Look(look.yaw, 0f).rotation)
}