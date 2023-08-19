package ru.melonhell.animatronics.core.models

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.craft.data.Transform
import ru.melonhell.survival.api.SWorld

interface Model {
    val world: SWorld
    val position: Transform
    var center: Vector3D
    var offset: Transform
    fun remove()
    fun teleport(pose: Transform, parent: Transform)
}