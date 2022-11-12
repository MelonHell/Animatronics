package ru.melonhell.animatronics2.core.config.data.parts

import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.texture.uv.UvConverterData


class SkullConf(
    var offset: PosRot = PosRot(),
    var uv: UvConverterData = UvConverterData(actions = listOf())
)