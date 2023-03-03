package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator

import org.apache.commons.geometry.euclidean.threed.Vector3D

class MineImatorKeyframe(
    var pos: Vector3D,
    var rot: Vector3D,
    var bend: Double,
    var transition: MineImatorEase.Transition
)