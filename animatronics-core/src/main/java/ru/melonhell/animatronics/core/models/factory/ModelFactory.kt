package ru.melonhell.animatronics.core.models.factory

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.config.data.models.ModelConf
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.ModelService
import ru.melonhell.animatronics.core.utils.data.Transform

interface ModelFactory<CONF : ModelConf> {
    val type: Class<CONF>

    fun create(
        modelService: ModelService,
        conf: CONF,
        world: WorldWrapper,
        location: Transform,
        offset: Transform? = null,
        center: Vector3D? = null
    ): Model
}