package ru.melonhell.animatronics.core.scene.animation.reader.mineimator

import ru.melonhell.uma.common.internal.core.utilts.data.math.QuaternionRotation
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D


class MineImatorFrame(
    var pos: Vector3D,
    var rot: QuaternionRotation,
    var bend: Double
)