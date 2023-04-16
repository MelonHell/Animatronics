package ru.melonhell.animatronics.core.craft.tools

import ru.melonhell.skinlib.SkinProperty
import ru.melonhell.uma.common.internal.core.wrappers.UmaPlayer

interface SkinTools {
    fun getSkinProperty(player: UmaPlayer): SkinProperty?
}