package ru.melonhell.animatronics2.bukkit.models.skull

import ru.melonhell.animatronics2.core.data.AbsolutePosRot

interface SkullModel {
    fun teleport(location: AbsolutePosRot)
    var texture: String?
    fun remove()
    val size: Double
}