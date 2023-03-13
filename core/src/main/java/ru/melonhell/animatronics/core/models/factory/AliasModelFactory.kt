package ru.melonhell.animatronics.core.models.factory

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.data.models.AliasModelConf
import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.ModelService
import ru.melonhell.animatronics.core.utils.data.Transform
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper

@Component
class AliasModelFactory : AbstractModelFactory<AliasModelConf>() {
    override fun create(modelService: ModelService, conf: AliasModelConf, world: WorldWrapper, location: Transform, offset: Transform?, center: Vector3D?): Model {
        return modelService.createPart(
            conf.id,
            world,
            location,
            offset ?: conf.offset,
            center ?: conf.center,
        )
    }
}