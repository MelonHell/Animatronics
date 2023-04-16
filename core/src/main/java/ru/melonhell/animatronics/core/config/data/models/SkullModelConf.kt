package ru.melonhell.animatronics.core.config.data.models

import ru.melonhell.animatronics.core.skinLib.uv.UvConverterData
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D

data class SkullModelConf(
    var uv: UvConverterData? = null,
    var scale: Vector3D = Vector3D(1.0, 1.0, 1.0)
) : ModelConf()