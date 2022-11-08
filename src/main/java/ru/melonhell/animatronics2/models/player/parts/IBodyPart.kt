package ru.melonhell.animatronics2.models.player.parts

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector

interface IBodyPart {
    var location: Location
    var center: Vector
    var offset: Vector
    var rotation: QuaternionRotation
    fun remove()
    fun update()
}