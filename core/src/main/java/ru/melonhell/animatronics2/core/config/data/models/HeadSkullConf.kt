package ru.melonhell.animatronics2.core.config.data.models

import ru.melonhell.animatronics2.core.texture.uv.UvConverterData

data class HeadSkullConf(
    var uv: UvConverterData? = null,
    var small: Boolean = false
) : ModelConf()