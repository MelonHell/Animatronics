package ru.melonhell.animatronics.core.models.factory

import jakarta.inject.Singleton
import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.config.data.models.AliasModelConf
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.ModelService
import ru.melonhell.animatronics.core.utils.data.Transform

@Singleton
class AliasModelFactory : ModelFactory<AliasModelConf> {
    override fun create(modelService: ModelService, conf: AliasModelConf, world: WorldWrapper, location: Transform, offset: Transform?, center: Vector3D?): Model {
        return modelService.createPart(
            conf.id,
            world,
            location,
            offset ?: conf.offset,
            center ?: conf.center,
        )
    }

    override val type: Class<AliasModelConf> get() = AliasModelConf::class.java
}