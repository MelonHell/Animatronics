package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.util.Vector

class Keyframe(
    var pos: Vector,
    var rot: QuaternionRotation,
    var bend: Double,
    var transition: Ease.Transition
)