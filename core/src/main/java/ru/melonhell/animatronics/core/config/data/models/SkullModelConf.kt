package ru.melonhell.animatronics.core.config.data.models

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.skinLib.uv.UvConverterData

data class SkullModelConf(
    var uv: UvConverterData? = null,
    var scale: Vector3D = Vector3D.of(1.0, 1.0, 1.0)
) : ModelConf()