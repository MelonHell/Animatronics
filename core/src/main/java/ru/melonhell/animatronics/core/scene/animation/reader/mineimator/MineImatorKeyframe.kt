package ru.melonhell.animatronics.core.scene.animation.reader.mineimator

import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D


class MineImatorKeyframe(
    var pos: Vector3D,
    var rot: Vector3D,
    var bend: Double,
    var transition: MineImatorEase.Transition,
)