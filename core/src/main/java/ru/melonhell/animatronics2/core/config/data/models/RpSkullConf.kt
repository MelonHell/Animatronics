package ru.melonhell.animatronics2.core.config.data.models

import ru.melonhell.animatronics2.core.skin.uv.UvConverterData

data class RpSkullConf(
    var uv: UvConverterData? = null,
    var customModelData: Int
) : ModelConf()