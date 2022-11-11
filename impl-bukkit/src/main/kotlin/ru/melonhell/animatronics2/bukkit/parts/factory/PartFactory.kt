package ru.melonhell.animatronics2.bukkit.parts.factory

import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.bukkit.parts.Part
import ru.melonhell.animatronics2.bukkit.parts.config.BaseBodyPartConf

interface PartFactory<CONF : BaseBodyPartConf> {
    val type: Class<CONF>

    fun create(conf: CONF, location: Location, offset: Vector? = null, center: Vector? = null): Part
}