package ru.melonhell.animatronics.core.models.factory

import ru.melonhell.animatronics.core.config.data.models.ModelConf
import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.ModelService
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

interface ModelFactory<CONF : ModelConf> {
    val type: Class<CONF>

    fun create(
        modelService: ModelService,
        conf: CONF,
        world: UmaWorld,
        location: Transform,
        offset: Transform? = null,
        center: Vector3D? = null
    ): Model
}