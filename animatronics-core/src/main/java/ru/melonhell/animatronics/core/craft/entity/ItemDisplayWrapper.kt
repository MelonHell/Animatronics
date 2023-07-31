package ru.melonhell.animatronics.core.craft.entity

import ru.melonhell.animatronics.core.craft.wrappers.ItemStackWrapper
import ru.melonhell.uma.common.internal.core.utilts.data.math.QuaternionRotation
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

interface ItemDisplayWrapper {
    var world: UmaWorld
    var location: Vector3D

    var item: ItemStackWrapper?
    var transformation: Transformation
    var itemDisplayTransform: ItemDisplayTransform

    fun update()
    fun remove()

    data class Transformation(
        val translation: Vector3D = Vector3D.ZERO,
        val leftRotation: QuaternionRotation = QuaternionRotation.IDENTITY,
        val scale: Vector3D = Vector3D(1.0, 1.0, 1.0),
        val rightRotation: QuaternionRotation = QuaternionRotation.IDENTITY,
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