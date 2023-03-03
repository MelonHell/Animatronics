package ru.melonhell.animatronics2.core.models

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.minecraft.data.Transform

interface Model {
    val absoluteLocation: AbsolutePosRot
    var center: Vector3D
    var offset: Transform
    fun remove()
    fun teleport(pose: Transform, parent: AbsolutePosRot)
}