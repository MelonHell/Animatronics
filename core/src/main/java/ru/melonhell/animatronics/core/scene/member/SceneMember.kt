package ru.melonhell.animatronics.core.scene.member

import ru.melonhell.animatronics.core.utils.data.Transform
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper

interface SceneMember {
    fun canStart() = true

    fun onStart(world: WorldWrapper, location: Transform) = Unit
    fun onStop() = Unit
    val name: String
}