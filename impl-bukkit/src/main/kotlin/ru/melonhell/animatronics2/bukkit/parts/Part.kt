package ru.melonhell.animatronics2.bukkit.parts

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.Location
import org.bukkit.util.Vector

interface Part {
    var location: Location
    var center: Vector
    var offset: Vector
    var rotation: QuaternionRotation
    fun remove()
    fun update()
}