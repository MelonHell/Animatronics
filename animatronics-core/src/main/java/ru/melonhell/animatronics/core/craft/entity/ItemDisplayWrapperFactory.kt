package ru.melonhell.animatronics.core.craft.entity

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

interface ItemDisplayWrapperFactory {
    fun create(world: UmaWorld, location: Vector3D): ItemDisplayWrapper
}