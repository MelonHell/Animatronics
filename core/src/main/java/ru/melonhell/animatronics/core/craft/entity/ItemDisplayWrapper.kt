package ru.melonhell.animatronics.core.craft.entity

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackWrapper
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper

interface ItemDisplayWrapper {
    var world: WorldWrapper
    var location: Vector3D

    var item: ItemStackWrapper?
    var transformation: Transformation
    var itemDisplayTransform: ItemDisplayTransform

    fun update()
    fun remove()

    data class Transformation(
        val translation: Vector3D = Vector3D.ZERO,
        val leftRotation: QuaternionRotation = QuaternionRotation.identity(),
        val scale: Vector3D = Vector3D.of(1.0, 1.0, 1.0),
        val rightRotation: QuaternionRotation = QuaternionRotation.identity(),
    )

    enum class ItemDisplayTransform {
        NONE,
        THIRDPERSON_LEFTHAND,
        THIRDPERSON_RIGHTHAND,
        FIRSTPERSON_LEFTHAND,
        FIRSTPERSON_RIGHTHAND,
        HEAD,
        GUI,
        GROUND,
        FIXED
    }

    var interpolationDelay: Int
    var interpolationDuration: Int
}