package ru.melonhell.animatronics2.core.models.stand

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.core.utils.data.EntityLocation
import ru.melonhell.animatronics2.core.utils.wrappers.ItemStackWrapper
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper

abstract class ModelStand {
    var headItem: ItemStackWrapper? = null
    var rightHandItem: ItemStackWrapper? = null
    var invisible: Boolean = true
    var marker: Boolean = true
    var noGravity: Boolean = true
    var noBasePlate: Boolean = true
    var small: Boolean = false
    var headPose: Vector3D = Vector3D.ZERO
    var rightArmPose: Vector3D = Vector3D.ZERO
    abstract var world: WorldWrapper
    abstract var location: EntityLocation
    abstract fun update()
    abstract fun remove()
}