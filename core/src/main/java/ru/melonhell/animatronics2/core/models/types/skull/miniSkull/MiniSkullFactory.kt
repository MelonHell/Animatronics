package ru.melonhell.animatronics2.core.models.types.skull.miniSkull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.models.MiniSkullConf
import ru.melonhell.animatronics2.core.config.someShit.MainConfigService
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.minecraft.data.ItemStackFactory
import ru.melonhell.animatronics2.core.minecraft.data.PosRot
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.ModelService
import ru.melonhell.animatronics2.core.models.factory.AbstractModelFactory
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory
import ru.melonhell.animatronics2.core.models.stand.ModelStandService
import ru.melonhell.animatronics2.core.models.types.skull.rpSkull.RpSkull
import ru.melonhell.animatronics2.core.texture.skin.SkinService

@Component
class MiniSkullFactory(
    private val modelStandService: ModelStandService,
    private val skinService: SkinService,
    private val itemStackFactory: ItemStackFactory,
    private val mainConfigService: MainConfigService
) : AbstractModelFactory<MiniSkullConf>() {
    override fun create(
        modelService: ModelService,
        conf: MiniSkullConf,
        location: AbsolutePosRot,
        offset: PosRot?,
        center: Vector3D?
    ): Model {
        val customModelData =
            if (conf.small) mainConfigService.data.resourcePack.customModelData.smallHeadSkull
            else mainConfigService.data.resourcePack.customModelData.miniSkull

        return if (mainConfigService.data.resourcePack.enabled && customModelData != null) {
            RpSkull(
                modelStandService.getFactory(),
                skinService,
                itemStackFactory,
                location,
                center ?: conf.center ?: Vector3D.ZERO,
                offset ?: conf.offset ?: PosRot(),
                conf.uv,
                customModelData
            )
        } else MiniSkull(
            modelStandService.getFactory(),
            skinService,
            itemStackFactory,
            location,
            center ?: conf.center ?: Vector3D.ZERO,
            offset ?: conf.offset ?: PosRot(),
            conf.uv,
            conf.small
        )
    }
}