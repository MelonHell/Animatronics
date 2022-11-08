package ru.melonhell.animatronics2.models.stand.factory

import org.bukkit.Location
import ru.melonhell.animatronics2.models.stand.ModelStand

interface ModelStandFactory {
    fun create(location: Location): ModelStand
}