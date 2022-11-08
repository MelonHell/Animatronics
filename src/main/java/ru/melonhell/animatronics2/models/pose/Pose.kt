package ru.melonhell.animatronics2.models.pose

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.util.Vector

open class Pose {
    var charPos: Vector = Vector()
    var charRot: QuaternionRotation = QuaternionRotation.identity()
}