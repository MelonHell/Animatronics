package ru.melonhell.animatronics2.core.config.data.models

import ru.melonhell.animatronics2.core.skinLib.uv.UvConverterData

data class HeadSkullConf(
    var uv: UvConverterData? = null,
    var small: Boolean = false
) : ModelConf()