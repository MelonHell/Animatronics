package ru.melonhell.animatronics.core.scene.member

import ru.melonhell.animatronics.core.utils.data.Transform
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

interface SceneMember {
    fun canStart() = true

    fun onStart(world: UmaWorld, location: Transform) = Unit
    fun onStop() = Unit
    val name: String
}