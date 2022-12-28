package ru.melonhell.animatronics2.core.models.types.skull.rpSkull

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.models.RpSkullConf
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.minecraft.data.ItemStackFactory
import ru.melonhell.animatronics2.core.minecraft.data.PosRot
import ru.melonhell.animatronics2.core.models.Model
import ru.melonhell.animatronics2.core.models.ModelService
import ru.melonhell.animatronics2.core.models.factory.AbstractModelFactory
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory
import ru.melonhell.animatronics2.core.models.stand.ModelStandService
import ru.melonhell.animatronics2.core.texture.skin.SkinService

@Component
class RpSkullFactory(
    private val modelStandService: ModelStandService,
    private val skinService: SkinService,
    private val itemStackFactory: ItemStackFactory
) : AbstractModelFactory<RpSkullConf>() {
    override fun create(
        modelService: ModelService,
        conf: RpSkullConf,
        location: AbsolutePosRot,
        offset: PosRot?,
        center: Vector3D?
    ): Model {
        return RpSkull(
            modelStandService.getFactory(),
            skinService,
            itemStackFactory,
            location,
            center ?: conf.center ?: Vector3D.ZERO,
            offset ?: conf.offset ?: PosRot(),
            conf.uv,
            conf.customModelData
        )
    }
}