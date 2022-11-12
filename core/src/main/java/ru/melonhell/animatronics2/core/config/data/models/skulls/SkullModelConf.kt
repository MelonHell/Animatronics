package ru.melonhell.animatronics2.core.config.data.models.skulls

import ru.melonhell.animatronics2.core.config.data.models.ModelConf
import ru.melonhell.animatronics2.core.texture.uv.UvConverterData

abstract class SkullModelConf : ModelConf() {
    var uvConverterData: UvConverterData? = null
}