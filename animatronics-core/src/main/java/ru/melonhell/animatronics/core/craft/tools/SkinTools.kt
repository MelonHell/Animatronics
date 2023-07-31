package ru.melonhell.animatronics.core.craft.tools

import ru.melonhell.animatronics.core.craft.wrappers.PlayerWrapper
import ru.melonhell.skinlib.SkinProperty

interface SkinTools {
    fun getSkinProperty(player: PlayerWrapper): SkinProperty?
}