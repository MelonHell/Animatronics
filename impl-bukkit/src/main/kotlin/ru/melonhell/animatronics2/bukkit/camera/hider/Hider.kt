package ru.melonhell.animatronics2.bukkit.camera.hider

import org.bukkit.entity.Player

interface Hider {
    fun hide(player: Player)
    fun show(player: Player)
}
