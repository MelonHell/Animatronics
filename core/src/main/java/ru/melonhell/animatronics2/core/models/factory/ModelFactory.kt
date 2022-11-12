package ru.melonhell.animatronics2.core.models.factory

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.core.config.data.models.BasePartConf
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.ModelService

interface ModelFactory<CONF : BasePartConf> {
    val type: Class<CONF>

    fun create(modelService: ModelService, conf: CONF, location: AbsolutePosRot, offset: PosRot? = null, center: Vector3D? = null): Model
}