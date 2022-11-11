package ru.melonhell.animatronics2.bukkit.parts.types.miniSkullsPart

import ru.melonhell.animatronics2.bukkit.parts.config.BaseBodyPartConf
import ru.melonhell.animatronics2.bukkit.parts.config.SkullConf

class MiniSkullsPartConf(
    var skulls: List<SkullConf> = listOf()
) : BaseBodyPartConf()