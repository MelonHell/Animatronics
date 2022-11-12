package ru.melonhell.animatronics2.bukkit.models.simple

import ru.melonhell.animatronics2.core.data.AbsolutePosRot

interface ISkullModel {
    fun teleport(location: AbsolutePosRot)
    var texture: String?
    fun remove()
    val size: Double
}