package ru.melonhell.animatronics2.parts.factory

import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.parts.IBodyPart
import ru.melonhell.animatronics2.parts.config.BaseBodyPartConf

interface IBodyPartFactory<CONF : BaseBodyPartConf> {
    val type: Class<CONF>

    fun create(conf: CONF, location: Location, offset: Vector? = null, center: Vector? = null): IBodyPart
}