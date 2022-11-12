package ru.melonhell.animatronics2.core.models.factory

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.models.AliasModelConf
import ru.melonhell.animatronics2.core.config.data.models.MultiModelConf
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.ModelService
import ru.melonhell.animatronics2.core.models.factory.AbstractModelFactory

@Component
class AliasModelFactory : AbstractModelFactory<AliasModelConf>() {
    override fun create(modelService: ModelService, conf: AliasModelConf, location: AbsolutePosRot, offset: PosRot?, center: Vector3D?): Model {
        return modelService.createPart(
            conf.id!!,
            location,
            offset ?: conf.offset,
            center ?: conf.center,
        )
    }
}