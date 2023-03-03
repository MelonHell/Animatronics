package ru.melonhell.animatronics2.core.models.factory

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.core.config.data.models.ModelConf
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.minecraft.data.Transform
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.ModelService

interface ModelFactory<CONF : ModelConf> {
    val type: Class<CONF>

    fun create(modelService: ModelService, conf: CONF, location: AbsolutePosRot, offset: Transform? = null, center: Vector3D? = null): Model
}