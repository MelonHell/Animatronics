package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation

class MineImatorFrame(
    var pos: Vector3D,
    var rot: QuaternionRotation,
    var bend: Double
)