package ru.melonhell.animatronics.core.models.types.multi

import jakarta.inject.Singleton
import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.config.data.models.MultiModelConf
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.animatronics.core.models.Model
import ru.melonhell.animatronics.core.models.ModelService
import ru.melonhell.animatronics.core.models.factory.ModelFactory
import ru.melonhell.animatronics.core.utils.data.Transform

@Singleton
class MultiModelFactory : ModelFactory<MultiModelConf> {
    override fun create(
        modelService: ModelService,
        conf: MultiModelConf,
        world: WorldWrapper,
        location: Transform,
        offset: Transform?,
        center: Vector3D?
    ): Model {
        return MultiModel(
            world,
            location,
            center ?: conf.center ?: Vector3D.ZERO,
            offset ?: conf.offset ?: Transform(),
            conf.parts.map { modelService.createPart(it, world, location) }
        )
    }

    override val type: Class<MultiModelConf> get() = MultiModelConf::class.java
}