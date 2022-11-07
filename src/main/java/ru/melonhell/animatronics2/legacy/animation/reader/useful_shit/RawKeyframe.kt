package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit

import org.bukkit.util.Vector

class RawKeyframe(
    var pos: Vector,
    var rot: Vector,
    var bend: Double,
    var transition: Ease.Transition
)