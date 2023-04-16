package ru.melonhell.animatronics.core.scene.member

import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

interface SceneMember {
    fun canStart() = true

    fun onStart(world: UmaWorld, location: Transform) = Unit
    fun onStop() = Unit
    val name: String
}