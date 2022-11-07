package ru.melonhell.animatronics2.legacy.models.stand.factory

import org.bukkit.Location
import ru.melonhell.animatronics2.legacy.models.stand.ModelStand

interface ModelStandFactory {
    fun create(location: Location): ModelStand
}