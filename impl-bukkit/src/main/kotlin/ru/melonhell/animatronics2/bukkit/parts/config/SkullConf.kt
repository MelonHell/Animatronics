package ru.melonhell.animatronics2.bukkit.parts.config

import org.bukkit.util.Vector
import ru.melonhell.animatronics2.bukkit.texture.uv.UvConverterData


class SkullConf(
    var offset: Vector = Vector(),
    var uv: UvConverterData = UvConverterData(actions = listOf())
)