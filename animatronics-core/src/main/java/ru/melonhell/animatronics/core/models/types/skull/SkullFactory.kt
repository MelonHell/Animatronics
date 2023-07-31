package ru.melonhell.animatronics.core.models.types.skull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.data.models.SkullModelConf
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapperFactory
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackFactory
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.ModelService
import ru.melonhell.animatronics.core.models.factory.AbstractModelFactory
import ru.melonhell.animatronics.core.utils.data.Transform
import ru.melonhell.skinlib.SkinService

@Component
class SkullFactory(
    private val itemDisplayWrapperFactory: ItemDisplayWrapperFactory,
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
            itemDisplayWrapperFactory,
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