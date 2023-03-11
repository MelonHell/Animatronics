package ru.melonhell.animatronics2.core.models

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper

interface Model {
    val world: WorldWrapper
    val position: Transform
    var center: Vector3D
    var offset: Transform
    fun remove()
    fun teleport(pose: Transform, parent: Transform)
}