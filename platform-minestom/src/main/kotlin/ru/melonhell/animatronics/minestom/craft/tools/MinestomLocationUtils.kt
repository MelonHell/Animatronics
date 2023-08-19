package ru.melonhell.animatronics.minestom.craft.tools

import jakarta.inject.Singleton
import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.craft.data.EntityLocation
import ru.melonhell.animatronics.core.craft.tools.LocationUtils
import ru.melonhell.animatronics.minestom.utils.MinestomConvertUtils.entityLocation
import ru.melonhell.animatronics.minestom.utils.unwrap
import ru.melonhell.survival.api.SPlayer
import ru.melonhell.survival.api.SWorld

@Singleton
class MinestomLocationUtils : LocationUtils {
    override fun getGroundLocation(world: SWorld, location: Vector3D): Vector3D {
        // TODO это затычка
        return location
    }

    override fun getPlayerLocation(player: SPlayer): EntityLocation {
        return player.unwrap().position.entityLocation()
    }
}