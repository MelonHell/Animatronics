package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation

class Keyframe(
    var pos: Vector3D,
    var rot: QuaternionRotation,
    var bend: Double
)