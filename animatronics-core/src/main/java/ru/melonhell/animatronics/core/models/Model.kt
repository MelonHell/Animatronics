package ru.melonhell.animatronics.core.models

import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

interface Model {
    val world: UmaWorld
    val position: Transform
    var center: Vector3D
    var offset: Transform
    fun remove()
    fun teleport(pose: Transform, parent: Transform)
}