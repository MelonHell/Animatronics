package ru.melonhell.animatronics2.core.models.stand

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.someShit.MainConfigService
import ru.melonhell.animatronics2.core.utils.data.EntityLocation
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import java.util.stream.Collectors

@Component
class ModelStandService(
    modelStandFactories: List<ModelStandFactory>,
    private val mainConfigService: MainConfigService
) {
    val map: Map<String, ModelStandFactory> =
        modelStandFactories.stream().collect(Collectors.toMap({ it.name.lowercase() }, { it }))

    fun getFactory(): ModelStandFactory {
        return getFactory(mainConfigService.data.test.standType)
    }
    fun getFactory(type: String): ModelStandFactory {
        return map[type.lowercase()] ?: throw RuntimeException("Фабрика для типа $type не найдена")
    }
    fun create(world: WorldWrapper, location: EntityLocation) = create(world, location, mainConfigService.data.test.standType)
    fun create(world: WorldWrapper, location: EntityLocation, type: String): ModelStand = getFactory(type).create(world, location)
}