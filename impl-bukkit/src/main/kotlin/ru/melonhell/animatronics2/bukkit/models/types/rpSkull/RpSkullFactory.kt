package ru.melonhell.animatronics2.bukkit.models.types.rpSkull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.core.config.data.models.RpSkullConf
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.ModelService
import ru.melonhell.animatronics2.core.models.factory.AbstractModelFactory

@Component
class RpSkullFactory(
    private val modelStandFactory: ModelStandFactory
) : AbstractModelFactory<RpSkullConf>() {
    override fun create(
        modelService: ModelService,
        conf: RpSkullConf,
        location: AbsolutePosRot,
        offset: PosRot?,
        center: Vector3D?
    ): Model {
        return RpSkull(
            modelStandFactory,
            location,
            center ?: conf.center ?: Vector3D.ZERO,
            offset ?: conf.offset ?: PosRot(),
            conf.uv,
            conf.customModelData
        )
    }
}