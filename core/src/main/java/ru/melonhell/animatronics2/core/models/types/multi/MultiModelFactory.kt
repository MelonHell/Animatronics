package ru.melonhell.animatronics2.core.models.types.multi

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.models.MultiModelConf
import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.ModelService
import ru.melonhell.animatronics2.core.models.factory.AbstractModelFactory

@Component
class MultiModelFactory : AbstractModelFactory<MultiModelConf>() {
    override fun create(
        modelService: ModelService,
        conf: MultiModelConf,
        world: WorldWrapper,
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