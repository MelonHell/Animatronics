package ru.melonhell.animatronics.core.models.entity

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper

interface ModelItemDisplayFactory {
    fun create(world: WorldWrapper, location: Vector3D): ModelItemDisplay
    val name: String
}