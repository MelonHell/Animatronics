package ru.melonhell.animatronics2.bukkit.models.types.headSkull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.bukkit.models.types.rpSkull.RpSkull
import ru.melonhell.animatronics2.core.config.data.models.HeadSkullConf
import ru.melonhell.animatronics2.core.config.mainConfig.MainConfig
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.ModelService
import ru.melonhell.animatronics2.core.models.factory.AbstractModelFactory

@Component
class HeadSkullFactory(
    private val modelStandFactory: ModelStandFactory,
    private val mainConfig: MainConfig
) : AbstractModelFactory<HeadSkullConf>() {
    override fun create(
        modelService: ModelService,
        conf: HeadSkullConf,
        location: AbsolutePosRot,
        offset: PosRot?,
        center: Vector3D?
    ): Model {
        return if (mainConfig.data.resourcePack.enabled) RpSkull(
            modelStandFactory,
            location,
            center ?: conf.center ?: Vector3D.ZERO,
            offset ?: conf.offset ?: PosRot(),
            conf.uv,
            mainConfig.data.resourcePack.customModelData.headSkull
        ) else HeadSkull(
            modelStandFactory,
            location,
            center ?: conf.center ?: Vector3D.ZERO,
            offset ?: conf.offset ?: PosRot(),
            conf.uv
        )
    }
}