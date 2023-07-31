package ru.melonhell.animatronics.core.models.factory

import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.data.models.AliasModelConf
import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.ModelService
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

@Component
class AliasModelFactory : AbstractModelFactory<AliasModelConf>() {
    override fun create(modelService: ModelService, conf: AliasModelConf, world: UmaWorld, location: Transform, offset: Transform?, center: Vector3D?): Model {
        return modelService.createPart(
            conf.id,
            world,
            location,
            offset ?: conf.offset,
            center ?: conf.center,
        )
    }
}