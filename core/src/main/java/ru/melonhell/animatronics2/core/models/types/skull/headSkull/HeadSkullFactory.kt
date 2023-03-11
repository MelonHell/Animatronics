package ru.melonhell.animatronics2.core.models.types.skull.headSkull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.models.HeadSkullConf
import ru.melonhell.animatronics2.core.config.someShit.MainConfigService
import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.utils.tools.ItemStackFactory
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.ModelService
import ru.melonhell.animatronics2.core.models.factory.AbstractModelFactory
import ru.melonhell.animatronics2.core.models.stand.ModelStandService
import ru.melonhell.animatronics2.core.models.types.skull.rpSkull.RpSkull
import ru.melonhell.skinlib.SkinService

@Component
class HeadSkullFactory(
    private val modelStandService: ModelStandService,
    private val skinService: SkinService,
    private val itemStackFactory: ItemStackFactory,
    private val mainConfigService: MainConfigService
) : AbstractModelFactory<HeadSkullConf>() {
    override fun create(
        modelService: ModelService,
        conf: HeadSkullConf,
        world: WorldWrapper,
        location: Transform,
        offset: Transform?,
        center: Vector3D?
    ): Model {
        val customModelData =
            if (conf.small) mainConfigService.data.resourcePack.customModelData.smallHeadSkull
            else mainConfigService.data.resourcePack.customModelData.headSkull

        return if (mainConfigService.data.resourcePack.enabled && customModelData != null) {
            RpSkull(
                modelStandService.getFactory(),
                skinService,
                itemStackFactory,
                world,
                location,
                center ?: conf.center ?: Vector3D.ZERO,
                offset ?: conf.offset ?: Transform(),
                conf.uv,
                customModelData
            )
        } else HeadSkull(
            modelStandService.getFactory(),
            skinService,
            itemStackFactory,
            world,
            location,
            center ?: conf.center ?: Vector3D.ZERO,
            offset ?: conf.offset ?: Transform(),
            conf.uv,
            conf.small
        )
    }
}