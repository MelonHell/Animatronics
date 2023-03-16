package ru.melonhell.animatronics.core.models.entity

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import ru.melonhell.animatronics.core.utils.wrappers.ItemStackWrapper
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper

abstract class ModelItemDisplay {
    abstract var world: WorldWrapper
    abstract var location: Vector3D
    var item: ItemStackWrapper? = null
    var rotation: QuaternionRotation = QuaternionRotation.identity()
    var scale: Vector3D = Vector3D.of(1.0, 1.0, 1.0)

    abstract fun update()
    abstract fun remove()
}