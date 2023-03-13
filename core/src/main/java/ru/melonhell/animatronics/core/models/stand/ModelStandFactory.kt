package ru.melonhell.animatronics.core.models.stand

import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper

interface ModelStandFactory {
    fun create(world: WorldWrapper, location: EntityLocation): ModelStand
    val name: String
}