package ru.melonhell.animatronics2.core.parts.factory

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.core.config.data.parts.BasePartConf
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.parts.Part

interface PartFactory<CONF : BasePartConf> {
    val type: Class<CONF>

    fun create(conf: CONF, location: AbsolutePosRot, offset: PosRot? = null, center: Vector3D? = null): Part
}