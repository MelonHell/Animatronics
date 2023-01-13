package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit

import org.apache.commons.geometry.euclidean.threed.Vector3D

class RawKeyframe(
    var pos: Vector3D,
    var rot: Vector3D,
    var bend: Double,
    var transition: Ease.Transition
)