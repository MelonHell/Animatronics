package ru.melonhell.animatronics2.legacy.models.player.parts

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector

interface IBodyPart {
    var location: Location
    var rotation: QuaternionRotation
    var axis: Vector
    fun remove()
    fun update()
}