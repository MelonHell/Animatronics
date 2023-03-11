package ru.melonhell.animatronics2.minestom.models.stand

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.utils.data.EntityLocation
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.models.stand.ModelStandFactory

@Component
class MinestomRidingModelStandFactory: ModelStandFactory {
    override fun create(world: WorldWrapper, location: EntityLocation) = MinestomRidingModelStand(world, location)

    override val name: String = "MinestomRidingModelStand"
}