package ru.melonhell.animatronics.core.craft.entity

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.survival.api.SWorld

interface ItemDisplayWrapperFactory {
    fun create(world: SWorld, location: Vector3D): ItemDisplayWrapper
}