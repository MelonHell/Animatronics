package ru.melonhell.animatronics2.core.models.stand

import ru.melonhell.animatronics2.core.minecraft.data.EntityLocation

interface ModelStandFactory {
    fun create(location: EntityLocation): ModelStand
    val name: String
}