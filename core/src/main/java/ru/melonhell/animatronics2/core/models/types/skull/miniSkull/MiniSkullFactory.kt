package ru.melonhell.animatronics2.core.models.types.skull.miniSkull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.models.MiniSkullConf
import ru.melonhell.animatronics2.core.config.mainConfig.MainConfig
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.minecraft.data.ItemStackFactory
import ru.melonhell.animatronics2.core.minecraft.data.PosRot
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.ModelService
import ru.melonhell.animatronics2.core.models.factory.AbstractModelFactory
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory
import ru.melonhell.animatronics2.core.models.types.skull.rpSkull.RpSkull
import ru.melonhell.animatronics2.core.texture.skin.SkinService

@Component
class MiniSkullFactory(
    private val modelStandFactory: ModelStandFactory,
    private val skinService: SkinService,
    private val itemStackFactory: ItemStackFactory,
    private val mainConfig: MainConfig
) : AbstractModelFactory<MiniSkullConf>() {
    override fun create(
        modelService: ModelService,
        conf: MiniSkullConf,
        location: AbsolutePosRot,
        offset: PosRot?,
        center: Vector3D?
    ): Model {
        val customModelData =
            if (conf.small) mainConfig.data.resourcePack.customModelData.smallHeadSkull
            else mainConfig.data.resourcePack.customModelData.miniSkull

        return if (mainConfig.data.resourcePack.enabled && customModelData != null) {
            RpSkull(
                modelStandFactory,
                skinService,
                itemStackFactory,
                location,
                center ?: conf.center ?: Vector3D.ZERO,
                offset ?: conf.offset ?: PosRot(),
                conf.uv,
                customModelData
            )
        } else MiniSkull(
            modelStandFactory,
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