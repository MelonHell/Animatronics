package ru.melonhell.animatronics.core.models.types.multi

import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.data.models.MultiModelConf
import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.ModelService
import ru.melonhell.animatronics.core.models.factory.AbstractModelFactory
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

@Component
class MultiModelFactory : AbstractModelFactory<MultiModelConf>() {
    override fun create(
        modelService: ModelService,
        conf: MultiModelConf,
        world: UmaWorld,
        location: Transform,
        offset: Transform?,
        center: Vector3D?
    ): Model {
        return MultiModel(
            world,
            location,
            center ?: conf.center ?: Vector3D.ZERO,
            offset ?: conf.offset ?: Transform(),
            conf.parts.map { modelService.createPart(it, world, location) }
        )
    }
}