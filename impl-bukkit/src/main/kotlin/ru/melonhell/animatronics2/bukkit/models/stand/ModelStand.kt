package ru.melonhell.animatronics2.bukkit.models.stand

import org.bukkit.Location
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper
import ru.melonhell.meloncore.core.data.metadata.ArmorStandMetadataWrapper

interface ModelStand {
    var equipment: EntityEquipmentWrapper
    var metadata: ArmorStandMetadataWrapper
    fun remove()
    fun teleport(location: Location)
    val location: Location
}