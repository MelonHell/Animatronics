package ru.melonhell.animatronics.core.models.types.skull

import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.data.models.SkullModelConf
import ru.melonhell.animatronics.core.craft.entity.ItemDisplayWrapperFactory
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackFactory
import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.ModelService
import ru.melonhell.animatronics.core.models.factory.AbstractModelFactory
import ru.melonhell.skinlib.SkinService
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

@Component
class SkullFactory(
    private val itemDisplayWrapperFactory: ItemDisplayWrapperFactory,
    private val skinService: SkinService,
    private val itemStackFactory: ItemStackFactory
) : AbstractModelFactory<SkullModelConf>() {
    override fun create(
        modelService: ModelService,
        conf: SkullModelConf,
        world: UmaWorld,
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