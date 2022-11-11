package ru.melonhell.animatronics2.bukkit.models.simple

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location

interface ISkullModel {
    fun teleport(location: Location, eulerAngle: QuaternionRotation)
    var texture: String?
    fun remove()
    val size: Double
}