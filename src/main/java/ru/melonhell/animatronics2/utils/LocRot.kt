package ru.melonhell.animatronics2.utils

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location

data class LocRot(
    val location: Location,
    var rotation: QuaternionRotation
)
