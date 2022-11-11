package ru.melonhell.animatronics2.bukkit.utils.data

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.util.Vector

data class PosRot(
    val position: Vector = Vector(),
    var rotation: QuaternionRotation = QuaternionRotation.identity()
)
