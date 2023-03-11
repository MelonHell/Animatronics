package ru.melonhell.animatronics2.core.models.types.skull.rpSkull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.models.RpSkullConf
import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.utils.tools.ItemStackFactory
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.ModelService
import ru.melonhell.animatronics2.core.models.factory.AbstractModelFactory
import ru.melonhell.animatronics2.core.models.stand.ModelStandService
import ru.melonhell.skinlib.SkinService

@Component
class RpSkullFactory(
    private val modelStandService: ModelStandService,
    private val skinService: SkinService,
    private val itemStackFactory: ItemStackFactory
) : AbstractModelFactory<RpSkullConf>() {
    override fun create(
        modelService: ModelService,
        conf: RpSkullConf,
        world: WorldWrapper,
        location: Transform,
        offset: Transform?,
        center: Vector3D?
    ): Model {
        return RpSkull(
            modelStandService.getFactory(),
            skinService,
            itemStackFactory,
            world,
            location,
            center ?: conf.center ?: Vector3D.ZERO,
            offset ?: conf.offset ?: Transform(),
            conf.uv,
            conf.customModelData
        )
    }
}