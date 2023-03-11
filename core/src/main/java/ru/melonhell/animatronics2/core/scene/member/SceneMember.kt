package ru.melonhell.animatronics2.core.scene.member

import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper

interface SceneMember {
    fun canStart() = true

    fun onStart(world: WorldWrapper, location: Transform) = Unit
    fun onStop() = Unit
    val name: String
}