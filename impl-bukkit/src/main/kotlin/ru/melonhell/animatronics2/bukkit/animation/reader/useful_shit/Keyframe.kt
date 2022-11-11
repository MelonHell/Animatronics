package ru.melonhell.animatronics2.bukkit.animation.reader.useful_shit

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.util.Vector

class Keyframe(
    var pos: Vector3D,
    var rot: QuaternionRotation,
    var bend: Double,
    var transition: Ease.Transition
)