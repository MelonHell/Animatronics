package ru.melonhell.animatronics2.bukkit.models.stand.factory

import org.bukkit.Location
import ru.melonhell.animatronics2.bukkit.models.stand.ModelStand

interface ModelStandFactory {
    fun create(location: Location): ModelStand
}