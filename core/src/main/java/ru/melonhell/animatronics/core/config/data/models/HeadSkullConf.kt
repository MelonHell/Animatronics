package ru.melonhell.animatronics.core.config.data.models

import ru.melonhell.animatronics.core.skinLib.uv.UvConverterData

data class HeadSkullConf(
    var uv: UvConverterData? = null,
    var small: Boolean = false
) : ModelConf()