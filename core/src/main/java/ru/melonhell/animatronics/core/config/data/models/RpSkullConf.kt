package ru.melonhell.animatronics.core.config.data.models

import ru.melonhell.animatronics.core.skinLib.uv.UvConverterData

data class RpSkullConf(
    var uv: UvConverterData? = null,
    var customModelData: Int
) : ModelConf()