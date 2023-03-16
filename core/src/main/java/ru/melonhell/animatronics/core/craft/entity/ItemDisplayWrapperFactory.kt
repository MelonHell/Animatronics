package ru.melonhell.animatronics.core.craft.entity

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper

interface ItemDisplayWrapperFactory {
    fun create(world: WorldWrapper, location: Vector3D): ItemDisplayWrapper
}