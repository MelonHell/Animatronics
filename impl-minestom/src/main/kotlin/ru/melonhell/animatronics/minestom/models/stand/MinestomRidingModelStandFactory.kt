package ru.melonhell.animatronics.minestom.models.stand

import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.models.stand.ModelStandFactory
import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper

@Component
class MinestomRidingModelStandFactory: ModelStandFactory {
    override fun create(world: WorldWrapper, location: EntityLocation) = MinestomRidingModelStand(world, location)

    override val name: String = "MinestomRidingModelStand"
}