package ru.melonhell.animatronics2.core.models.stand

import ru.melonhell.animatronics2.core.utils.data.EntityLocation
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper

interface ModelStandFactory {
    fun create(world: WorldWrapper, location: EntityLocation): ModelStand
    val name: String
}