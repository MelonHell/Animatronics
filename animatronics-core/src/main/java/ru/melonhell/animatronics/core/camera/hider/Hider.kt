package ru.melonhell.animatronics.core.camera.hider

import ru.melonhell.survival.api.SPlayer

interface Hider {
    fun hide(player: SPlayer)
    fun show(player: SPlayer)
}
