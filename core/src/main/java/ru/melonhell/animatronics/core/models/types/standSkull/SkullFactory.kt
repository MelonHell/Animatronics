package ru.melonhell.animatronics.core.models.types.standSkull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.data.models.SkullModelConf
import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.ModelService
import ru.melonhell.animatronics.core.models.entity.ModelItemDisplayFactory
import ru.melonhell.animatronics.core.models.factory.AbstractModelFactory
import ru.melonhell.animatronics.core.utils.data.Transform
import ru.melonhell.animatronics.core.utils.tools.ItemStackFactory
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
import ru.melonhell.skinlib.SkinService

@Component
class SkullFactory(
    private val modelItemDisplayFactory: ModelItemDisplayFactory,
    private val skinService: SkinService,
    private val itemStackFactory: ItemStackFactory
) : AbstractModelFactory<SkullModelConf>() {
    override fun create(
        modelService: ModelService,
        conf: SkullModelConf,
        world: WorldWrapper,
        location: Transform,
        offset: Transform?,
        center: Vector3D?
    ): Model {
        return Skull(
            modelItemDisplayFactory,
            skinService,
            itemStackFactory,
            world,
            location,
            center ?: conf.center ?: Vector3D.ZERO,
            offset ?: conf.offset ?: Transform(),
            conf.scale,
            conf.uv
        )
    }
}