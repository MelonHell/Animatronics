package ru.melonhell.animatronics.core.craft.wrappers

import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.skinlib.SkinProperty

interface PlayerWrapper : CommandSenderWrapper {
    val name: String
    val skinProperty: SkinProperty?
    val world: WorldWrapper?
    val location: EntityLocation
}