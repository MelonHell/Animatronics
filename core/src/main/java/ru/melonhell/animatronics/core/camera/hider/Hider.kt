package ru.melonhell.animatronics.core.camera.hider

import ru.melonhell.animatronics.core.craft.wrappers.PlayerWrapper

interface Hider {
    fun hide(player: PlayerWrapper)
    fun show(player: PlayerWrapper)
}
