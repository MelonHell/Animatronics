package ru.melonhell.animatronics.core.models

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.animatronics.core.utils.data.Transform

interface Model {
    val world: WorldWrapper
    val position: Transform
    var center: Vector3D
    var offset: Transform
    fun remove()
    fun teleport(pose: Transform, parent: Transform)
}